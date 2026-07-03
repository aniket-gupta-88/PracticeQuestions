public class Main {
    public static void main(String[] args) {
        // 1. Assemble and build the chain pipeline using fluent structure layout configuration
        Approver workflowChain = new RelationshipManager();
        workflowChain.setNext(new BranchManager())
                .setNext(new RegionalManager())
                .setNext(new HeadOfficeManager());

        System.out.println("--- Case A: Low Tier Micro Loan ---");
        LoanApplication clientA = new LoanApplication("Aniket", 780, 150000, 45000, 0);
        workflowChain.processLoanApplication(clientA);

        System.out.println("\n--- Case B: Mid-Tier Commercial Loan Escalation ---");
        LoanApplication clientB = new LoanApplication("Rahul", 720, 850000, 120000, 15000);
        workflowChain.processLoanApplication(clientB);

        System.out.println("\n--- Case C: High Tier Corporate Loan Escalation ---");
        LoanApplication clientC = new LoanApplication("Global Corp", 810, 25000000, 5000000, 200000);
        workflowChain.processLoanApplication(clientC);

        System.out.println("\n--- Case D: Risk Evaluation Filter Early Auto-Rejection ---");
        LoanApplication clientD = new LoanApplication("Substandard Risk Candidate", 520, 50000, 20000, 5000);
        workflowChain.processLoanApplication(clientD);
    }
}