import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

public class Stock implements Subject {
    private final String stockSymbol;
    private double currentPrice;

    // Rule constraint: Prevent duplicate subscriptions and ensure thread safety
    private final Set<Observer> observers = new CopyOnWriteArraySet<>();

    public Stock(String stockSymbol, double initialPrice) {
        this.stockSymbol = stockSymbol.toUpperCase();
        this.currentPrice = initialPrice;
    }

    public String getStockSymbol() { return stockSymbol; }

    @Override
    public void subscribe(Observer observer) {
        if (observer == null) return;
        boolean added = observers.add(observer);
        if (added) {
            System.out.println(String.format("[Ticker Engine] '%s' subscribed to %s updates.",
                    observer.getName(), stockSymbol));
        }
    }

    @Override
    public void unsubscribe(Observer observer) {
        if (observer == null) return;
        boolean removed = observers.remove(observer);
        if (removed) {
            System.out.println(String.format("[Ticker Engine] '%s' unsubscribed from %s updates.",
                    observer.getName(), stockSymbol));
        }
    }

    public void updatePrice(double newPrice) {
        if (this.currentPrice == newPrice) return;

        double oldPrice = this.currentPrice;
        this.currentPrice = newPrice;

        System.out.println(String.format("\n📈 [Market Activity] %s shifted from ₹%.2f -> ₹%.2f",
                stockSymbol, oldPrice, newPrice));

        notifyObservers(oldPrice, newPrice);
    }

    @Override
    public void notifyObservers(double oldPrice, double newPrice) {
        for (Observer observer : observers) {
            try {
                // Defensive isolation loop execution
                observer.update(stockSymbol, oldPrice, newPrice);
            } catch (Exception e) {
                System.err.println(String.format("!!! [Error Isolation] Failed to notify observer '%s': %s",
                        observer.getName(), e.getMessage()));
            }
        }
    }
}