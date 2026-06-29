// MarkerType.java
public final class MarkerType {
    private final String category;
    private final String iconAssetPath; // High footprint graphic string path reference
    private final String markerColor;
    private final String displayShape;

    // Package-private or public constructor enforcing absolute immutability
    public MarkerType(String category, String iconAssetPath, String markerColor, String displayShape) {
        this.category = category;
        this.iconAssetPath = iconAssetPath;
        this.markerColor = markerColor;
        this.displayShape = displayShape;
    }

    public String getCategory() { return category; }
    public String getIconAssetPath() { return iconAssetPath; }
    public String getMarkerColor() { return markerColor; }
    public String getDisplayShape() { return displayShape; }


     // Common behavior method executed by passing extrinsic state from the outside context
    public void renderOnViewport(double lat, double lon, String bizName, double rating) {
        System.out.println(String.format(" -> [Canvas Paint] Rendered a %s [%s shape, color: %s] " +
                        "at (%f, %f) for '%s' [Rating: %.1f★]",
                category, displayShape, markerColor, lat, lon, bizName, rating));
    }
}