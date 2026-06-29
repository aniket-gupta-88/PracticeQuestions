public class DocumentProxy implements Document {
    private final String fileName;
    private final User currentUser;

    // Lazy instance container acting as an internal cache
    private LargeDocument realDocument;

    public DocumentProxy(String fileName, User user) {
        this.fileName = fileName;
        this.currentUser = user;
    }

    // Security check mechanism
    private void validateAccess() {
        if (currentUser == null || !"ADMIN".equalsIgnoreCase(currentUser.role())) {
            throw new SecurityException("Access Denied: User '" +
                    (currentUser != null ? currentUser.username() : "ANONYMOUS") +
                    "' is unauthorized to access file: " + fileName);
        }
    }

    // Lazy initialization & caching optimization
    private void ensureDocumentLoaded() {
        if (realDocument == null) {
            System.out.println("[Proxy] Initializing lazy instantiation framework for: " + fileName);
            realDocument = new LargeDocument(fileName);
        } else {
            System.out.println("[Proxy] Retrieving active file reference from internal proxy memory cache.");
        }
    }

    @Override
    public void open() {
        validateAccess(); // Guard condition
        ensureDocumentLoaded(); // Lazy initialization
        realDocument.open();
    }

    @Override
    public void download() {
        validateAccess(); // Guard condition
        ensureDocumentLoaded(); // Lazy initialization
        realDocument.download();
    }

    @Override
    public String getMetadata() {
        // Expose metadata instantly without loading the full file into memory
        return "[Lightweight Metadata Preview] File: " + fileName + " (Full content un-loaded)";
    }
}