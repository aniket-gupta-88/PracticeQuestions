public class MapMarker {
    // Extrinsic State Variables (Unique per coordinate plot)
    private final double latitude;
    private final double longitude;
    private final String businessName;
    private final double rating;
    private boolean isOpen;

    // Flyweight pointer hook link reference
    private final MarkerType markerType;

    public MapMarker(double latitude, double longitude, String businessName, double rating, boolean isOpen, String category) {
        this.latitude = latitude;
        this.longitude = longitude;
        this.businessName = businessName;
        this.rating = rating;
        this.isOpen = isOpen;
        // Resolve shared metadata assignment via flyweight manager hook pointer lookup
        this.markerType = MarkerFactory.getMarkerType(category);
    }

    public void render() {
        // Delegate rendering computations while feeding extrinsic parameters into the Flyweight logic shell
        markerType.renderOnViewport(latitude, longitude, businessName, rating);
    }

    public void click() {
        System.out.println(String.format("[Interaction] Opened detail card for '%s' (%s). Currently Open: %b",
                businessName, markerType.getCategory(), isOpen));
    }
}