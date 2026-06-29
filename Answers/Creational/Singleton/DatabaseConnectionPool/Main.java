import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args) {
        ConnectionPool pool = ConnectionPool.getInstance();

        // Creating a thread pool of 8 threads trying to grab 5 connections
        ExecutorService executor = Executors.newFixedThreadPool(8);

        for (int i = 0; i < 8; i++) {
            executor.submit(() -> {
                try {
                    System.out.println(Thread.currentThread().getName() + " is requesting a connection...");
                    Connection conn = pool.getConnection();

                    // Simulate work
                    conn.executeQuery("SELECT * FROM users");
                    Thread.sleep(1500);

                    System.out.println(Thread.currentThread().getName() + " is releasing Connection ID: " + conn.getId());
                    pool.releaseConnection(conn);

                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }

        executor.shutdown();
    }
}