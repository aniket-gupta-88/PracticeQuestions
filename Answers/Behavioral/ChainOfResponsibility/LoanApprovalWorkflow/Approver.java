public abstract class Approver {
    protected Approver nextApprover;

    public Approver setNext(Approver nextApprover) {
        this.nextApprover = nextApprover;
        return nextApprover; // Returns the successor to allow clean method chaining
    }

    public final void processLoanApplication(LoanApplication application) {
        // Defensive Baseline Risk Guard Check: Poor credit scores result in an immediate hard rejection
        if (application.creditScore() < 600) {
            System.out.println(String.format("!!! [AUTO-REJECTION] Application for '%s' rejected by %s due to low credit score (%d).",
                    application.applicantName(), this.getClass().getSimpleName(), application.creditScore()));
            return;
        }

        evaluate(application);
    }

    protected abstract void evaluate(LoanApplication application);

    protected void escalate(LoanApplication application) {
        if (nextApprover != null) {
            System.out.println(String.format(" -> [Escalation] %s cannot process ₹%.2f. Passing request up the chain...",
                    this.getClass().getSimpleName(), application.loanAmount()));
            nextApprover.processLoanApplication(application);
        } else {
            System.out.println(String.format("!!! [FINAL DENIAL] Request for ₹%.2f exceeded all available corporate authorization bounds.",
                    application.loanAmount()));
        }
    }
}