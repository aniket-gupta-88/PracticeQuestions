public class LargeDocument implements Document {
    private final Metadata metadata;
    private final byte[] memoryBuffer; // Simulates holding raw file bytes in RAM

    public LargeDocument(String fileName) {
        this.metadata = new Metadata(fileName, "PDF", 1024 * 1024 * 500); // Mocking 500MB
        this.memoryBuffer = loadFileFromStorage();
    }

    private byte[] loadFileFromStorage() {
        System.out.println(" -> [Disk Engine] Reading raw blocks from storage volume...");
        System.out.println(" -> [Crypto Core] Executing AES decryption keys...");
        System.out.println(" -> [Parser Service] Parsing layout schema structure into RAM...");
        return new byte[10000]; // Mock buffer footprint allocation
    }

    @Override
    public void open() {
        System.out.println(" => Rendering document visualization graphics layer for: " + metadata.fileName());
    }

    @Override
    public void download() {
        System.out.println(" => Dispatched byte stream transport pipeline for download: " + metadata.fileName());
    }

    @Override
    public String getMetadata() {
        return metadata.toString();
    }
}