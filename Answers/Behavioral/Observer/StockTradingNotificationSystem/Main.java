public class Main {
    public static void main(String[] args) {
        // 1. Instantiate Concrete Subject Tickers
        Stock apple = new Stock("AAPL", 175.00);
        Stock tesla = new Stock("TSLA", 240.00);

        // 2. Instantiate Concrete Observers
        Observer john = new Investor("John");
        Observer alice = new Investor("Alice");
        Observer systemWatcher = new Investor("FRAGILE_CLIENT");

        System.out.println("--- Subscription Configuration Stage ---");
        apple.subscribe(john);
        apple.subscribe(alice);
        apple.subscribe(john); // Testing identity protection: Duplicate should be ignored silently

        tesla.subscribe(alice);
        tesla.subscribe(systemWatcher); // Attaching fragile listener

        // 3. Trigger Price Transitions
        apple.updatePrice(182.50);
        tesla.updatePrice(235.00);

        // 4. Test Unsubscribe Lifecycle Routing
        System.out.println("\n--- Modifications to Listener Topology Matrix ---");
        apple.unsubscribe(john);

        // Triggering price shift after John unsubscribed
        apple.updatePrice(189.00);
    }
}