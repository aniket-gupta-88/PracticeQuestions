import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args) throws InterruptedException {

        DistributedConfigService configManager = DistributedConfigService.getInstance();

        // 1. Initial State Check
        configManager.printAll();

        // 2. Simulating a high throughput environment
        ExecutorService clientSimulators = Executors.newFixedThreadPool(4);

        Runnable readingTask = () -> {
            for( int i = 0; i < 3; i++){
                System.out.println(Thread.currentThread().getName() + " -> DB_URL: " + configManager.get("DB_URL"));
                try {
                    Thread.sleep(300);
                } catch (InterruptedException ignored){ }
            }
        };

        clientSimulators.submit(readingTask);
        clientSimulators.submit(readingTask);

        Thread.sleep(400);

        Thread writerThread = new Thread(() -> {
            configManager.put("LOG_LEVEL", "WARN"); // Individual modification
            configManager.reload();                 // Structural hot-swap
        }, "Config-Modifier-Thread");

        writerThread.start();
        writerThread.join();

        clientSimulators.submit(readingTask);

        clientSimulators.shutdown();
        Thread.sleep(1000);

        configManager.printAll();
    }
}