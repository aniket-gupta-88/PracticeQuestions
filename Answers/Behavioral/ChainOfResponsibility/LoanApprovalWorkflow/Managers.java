public class Managers {}

//pubic
class RelationshipManager extends Approver {
    @Override
    protected void evaluate(LoanApplication application){
        if(application.loanAmount() <= 200000){
            System.out.println(String.format(" [APPROVED] Relationship Manager signed off on %s's request of ₹%.2f",
                    application.applicantName(), application.loanAmount()));
        }
        else {
            escalate(application);
        }
    }
}

// BranchManager.java
//public
class BranchManager extends Approver {
    @Override
    protected void evaluate(LoanApplication application) {
        if (application.loanAmount() <= 1000000) { // Limit: <= 10 Lakhs
            System.out.println(String.format(" [APPROVED] Branch Manager signed off on %s's request of ₹%.2f",
                    application.applicantName(), application.loanAmount()));
        } else {
            escalate(application);
        }
    }
}

// RegionalManager.java
//public
class RegionalManager extends Approver {
    @Override
    protected void evaluate(LoanApplication application) {
        if (application.loanAmount() <= 5000000) { // Limit: <= 50 Lakhs
            System.out.println(String.format(" [APPROVED] Regional Manager signed off on %s's request of ₹%.2f",
                    application.applicantName(), application.loanAmount()));
        } else {
            escalate(application);
        }
    }
}

// HeadOfficeManager.java
//public
class HeadOfficeManager extends Approver {
    @Override
    protected void evaluate(LoanApplication application) {
        if (application.loanAmount() > 5000000) {
            System.out.println(String.format(" [APPROVED] Head Office Executive Committee signed off on %s's major capital request of ₹%.2f",
                    application.applicantName(), application.loanAmount()));
        } else {
            escalate(application);
        }
    }
}