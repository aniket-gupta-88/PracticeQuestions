public class Investor implements Observer {
    private final String name;

    public Investor(String name){
        this.name = name;
    }

    @Override
    public String getName() { return name; }

    @Override
    public void update(String stockSymbol, double oldPrice, double newPrice){
        double deltaPercentage = ((newPrice - oldPrice) / oldPrice) * 100;

        if("FRAGILE_CLIENT".equalsIgnoreCase(name)){
            throw new RuntimeException("Simulated Socket Drop Exception.");
        }

        System.out.println(String.format("   🔔 Alert to [%s] -> %s changed: %.2f%% (₹%.2f -> ₹%.2f)",
                name, stockSymbol, deltaPercentage, oldPrice, newPrice));
    }
}