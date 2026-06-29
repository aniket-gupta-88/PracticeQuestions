import java.io.Serializable;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class ConnectionPool implements Serializable, Cloneable {

    private static final long serialVersionUID = 1L;
    private static final int POOL_SIZE = 5;
    private final BlockingQueue<Connection> pool;

    // Private constructor
    private ConnectionPool() {
        // Guard against Reflection API instantiation
        if (Holder.INSTANCE != null) {
            throw new IllegalStateException("Instance already exists!");
        }

        pool = new LinkedBlockingQueue<>(POOL_SIZE);
        for (int i = 1; i <= POOL_SIZE; i++) {
            pool.add(new Connection(i));
        }
    }

    // Bill Pugh Singleton Holder - Lazy and Thread-safe
    private static class Holder {
        private static final ConnectionPool INSTANCE = new ConnectionPool();
    }

    public static ConnectionPool getInstance() {
        return Holder.INSTANCE;
    }

    // Acquire a connection (Waits if none available)
    public Connection getConnection() throws InterruptedException {
        return pool.take();
    }

    // Release connection back to pool
    public void releaseConnection(Connection connection) {
        if (connection != null) {
            pool.offer(connection);
        }
    }

    // Prevent Cloning
    @Override
    protected Object clone() throws CloneNotSupportedException {
        throw new CloneNotSupportedException("Cloning of this class is not allowed");
    }

    // Prevent Serialization creating new objects
    protected Object readResolve() {
        return getInstance();
    }
}