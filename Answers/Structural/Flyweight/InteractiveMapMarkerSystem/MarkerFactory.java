import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class MarkerFactory {

    private static final Map<String, MarkerType> cache= new ConcurrentHashMap<>();

    public static MarkerType getMarkerType(String category){
        if(category == null || category.strip().isEmpty()){
            throw new IllegalArgumentException("Registry Error: Category identifier cannot be empty.");
        }

        String key = category.toUpperCase();

        return cache.computeIfAbsent(key, cat -> {
            System.out.println("[Cache Miss] Allocating high-footprint graphic flyweight for category: " + cat);
            return switch (cat) {
                case "RESTAURANT" -> new MarkerType("Restaurant", "/assets/icons/fork.png", "Red", "Pin-Drop");
                case "HOSPITAL" -> new MarkerType("Hospital", "/assets/icons/cross.png", "White", "Square-Emboss");
                case "ATM" -> new MarkerType("ATM", "/assets/icons/dollar.png", "Green", "Circular-Badge");
                default -> new MarkerType("General", "/assets/icons/dot.png", "Blue", "Standard-Dot");
            };
        });
    }

    public static int getCachedCount() {
        return cache.size();
    }
}