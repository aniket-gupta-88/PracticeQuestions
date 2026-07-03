public class Main {
    public static void main(String[] args) {
        System.out.println("--- Starting CSV Import Flow ---");
        DataImporter csvEngine = new CSVImporter();
        ImportReport csvReport = csvEngine.importData("transactions_v2.csv");
        System.out.println("Execution Feedback Summary: " + csvReport);

        System.out.println("\n--- Starting JSON Import Flow ---");
        DataImporter jsonEngine = new JSONImporter();
        ImportReport jsonReport = jsonEngine.importData("metadata_payload.json");
        System.out.println("Execution Feedback Summary: " + jsonReport);

        System.out.println("\n--- Starting Malformed Failure Resiliency Verification ---");
        try {
            // Passing an invalid extension file string to trigger a predictable validation failure
            csvEngine.importData("corrupted_attack_vector.exe");
        } catch (Exception e) {
            System.out.println("ℹ️ Exception safely caught by driver runner shell execution tier.");
        }
    }
}