import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class DistributedConfigService {

    private static volatile DistributedConfigService instance;

    private Map<String, String> configMap;

    private final ReentrantReadWriteLock rwLock = new ReentrantReadWriteLock();
    private final Lock readLock = rwLock.readLock();
    private final Lock writeLock = rwLock.writeLock();

    private DistributedConfigService(){
        configMap = new HashMap<>();
        loadInitialConfig();
    }

    public static DistributedConfigService getInstance(){
        if(instance == null){
            synchronized (DistributedConfigService.class){
                if(instance == null){
                    instance = new DistributedConfigService();
                }
            }
        }
        return instance;
    }

    private void loadInitialConfig(){
        configMap.put("DB_URL", "jdbc:mysql://localhost:3306/prod_db");
        configMap.put("JWT_SECRET" , "super-secret-123");
        configMap.put("MAX_THREADS", "200");
        configMap.put("CACHE_SIZE", "5000");
        configMap.put("PAYMENT_TIMEOUT", "500ms");
        configMap.put("LOG_LEVEL", "INFO");
        System.out.println("[Config Engine] Initial configuration mapped successfully.");
    }

    public String get(String key){
        readLock.lock();
        try{
            return configMap.get(key);
        }finally {
            readLock.unlock();
        }
    }

    public void put(String key, String value){
        writeLock.lock();
        try {
            configMap.put(key,value);
            System.out.println("[Config Engine] key " + key + " updated atomically to: " + value);
        } finally {
            writeLock.unlock();
        }
    }

    public void reload(){
        writeLock.lock();
        try {
            System.out.println("[Config Engine] Initiating full configuration hot-reload...");

            // Simulating a fresh load from an external source into a temporary structure
            Map<String, String> dynamicBackup = new HashMap<>();
            dynamicBackup.put("DB_URL", "jdbc:mysql://live-cluster:3306/prod_db");
            dynamicBackup.put("JWT_SECRET", "rotated-secret-key-999");
            dynamicBackup.put("MAX_THREADS", "400"); // Scaled up
            dynamicBackup.put("CACHE_SIZE", "8000");  // Expanded
            dynamicBackup.put("PAYMENT_TIMEOUT", "3000ms"); // Optimized
            dynamicBackup.put("LOG_LEVEL", "DEBUG"); // Verbose troubleshooting

            // Atomic Reference Swap
            this.configMap = dynamicBackup;
            System.out.println("[Config Engine] System configuration hot-reload complete.");
        } finally {
            writeLock.unlock();
        }
    }

    // Thread-safe printing
    public void printAll() {
        readLock.lock();
        try {
            System.out.println("--- Current System Configurations ---");
            configMap.forEach((k, v) -> System.out.println(k + " = " + v));
            System.out.println("-------------------------------------");
        } finally {
            readLock.unlock();
        }
    }

}