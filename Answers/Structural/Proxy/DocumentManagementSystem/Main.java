public class Main {
    public static void main(String[] args) {
        User auditor = new User("Aniket", "ADMIN");
        User contractor = new User("Rahul", "GUEST");

        System.out.println("--- Scenario 1: Authorized Access & Lazy Loading Lifecycle ---");
        Document secureDoc = new DocumentProxy("executive_payroll.pdf", auditor);

        // 1. Fetch metadata (Should not trigger heavy loading operations)
        System.out.println(secureDoc.getMetadata());

        // 2. Open document for the first time (Triggers disk read and decryption)
        System.out.println("\n[Action] Requesting to open document...");
        secureDoc.open();

        // 3. Open document a second time (Should hit the proxy cache instantly)
        System.out.println("\n[Action] Requesting to open document again...");
        secureDoc.open();

        System.out.println("\n--- Scenario 2: Unauthorized Security Rejection ---");
        Document restrictedDoc = new DocumentProxy("executive_payroll.pdf", contractor);

        try {
            System.out.println(restrictedDoc.getMetadata()); // Metadata preview remains open
            System.out.println("\n[Action] Guest user attempting to force file download...");
            restrictedDoc.download(); // Should fail security validation checks immediately
        } catch (SecurityException e) {
            System.err.println("[Intercepted Security Rejection] " + e.getMessage());
        }
    }
}