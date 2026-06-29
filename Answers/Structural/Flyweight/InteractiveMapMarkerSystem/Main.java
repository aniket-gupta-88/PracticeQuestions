import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<MapMarker> screenViewportMarkers = new ArrayList<>();

        System.out.println("--- Simulating Mass Coordinate Ingestion Processing Loop ---");

        // Plotting multiple distinct geographical records sharing structural configurations
        screenViewportMarkers.add(new MapMarker(19.076, 72.877, "Dominos Pizza Mumbai", 4.2, true, "Restaurant"));
        screenViewportMarkers.add(new MapMarker(18.922, 72.834, "Taj Fine Dining", 4.9, true, "Restaurant"));
        screenViewportMarkers.add(new MapMarker(19.115, 72.895, "Seven Hills Medical Hub", 4.5, true, "Hospital"));
        screenViewportMarkers.add(new MapMarker(19.018, 72.843, "HDFC Central ATM", 3.9, false, "ATM"));
        screenViewportMarkers.add(new MapMarker(18.932, 72.821, "Pizza Hut Fort", 4.0, true, "Restaurant"));

        System.out.println("\n--- Triggering Active UI Viewport Rendering Cycle ---");
        for (MapMarker pin : screenViewportMarkers) {
            pin.render();
        }

        System.out.println("\n--- Operational Runtime Metric Inspections ---");
        System.out.println("Total coordinates rendered on device screen: " + screenViewportMarkers.size());
        System.out.println("Total heavy Flyweight asset objects retained in RAM: " + MarkerFactory.getCachedCount());

        System.out.println("\n--- Testing Extrinsic Interaction Events ---");
        screenViewportMarkers.get(0).click(); // Interact with Dominos
        screenViewportMarkers.get(3).click(); // Interact with ATM
    }
}