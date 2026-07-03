import java.io.IOException;
import java.util.Collections;
import java.util.List;

public abstract class DataImporter {
    public final ImportReport importData(String filePath){
        long startTime = System.currentTimeMillis();
        int processedCount = 0;
        String status = "SUCCESS";

        try {
            beforeImport();
            openFile(filePath);

            if(!validateFile(filePath)){
                throw new SecurityException("Data Integrity Violation: Structural verification failed for " + filePath);
            }

            List<String> rawPayloads = parseData();
            processedCount = rawPayloads.size();

            for(String record : rawPayloads){
                String normalized = transformData(record);
                persistData(normalized);
            }
        } catch (Exception e) {
            status = "FAILED: " + e.getMessage();
            System.err.println(String.format("🚨 [Engine Error Log] Ingestion crash on file '%s': %s", filePath, e.getMessage()));
            throw new RuntimeException("Import Pipeline Aborted", e);
        } finally {
            // Guarantee 1: Resource cleanup always happens, even on failure
            closeResources();
            afterImport(); // Optional Lifecycle Hook call
        }

        long duration = System.currentTimeMillis()  - startTime;
        return new ImportReport(filePath, processedCount, duration, status);
    }

    private void openFile(String path){
        System.out.println("📂 [FileSystem] Allocated system file pointer stream to: " + path);
    }

    private String transformData(String record){
        return record.trim().toUpperCase();
    }

    private void persistData(String data){
        System.out.println("   💾 [Database] Saved data block row: \"" + data + "\"");
    }

    private void closeResources(){
        System.out.println("🔒 [IO Stream] Resource handles safely deallocated and flushed.");
    }

    protected abstract boolean validateFile(String filePath);
    protected  abstract List<String> parseData();

    protected void beforeImport() {}
    protected void afterImport() {}
}