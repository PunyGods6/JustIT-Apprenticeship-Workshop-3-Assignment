public class Payment {

    private Job job;
    private double amountDue;
    private double amountPaid;
    private String status; // "PENDING", "PART_PAID", "PAID"

    public Payment(Job job, double amountDue) {
        this.job = job;
        this.amountDue = amountDue;
        this.amountPaid = 0.0;
        this.status = "PENDING";
    }

    public void recordPayment(double amount) {
        if (amount <= 0) {
            return;
        }
        
        amountPaid = amountPaid + amount;
        if (amountPaid < amountDue) {
            status = "PART_PAID";
        } else {
            status = "PAID";
        }
    }

    public double getAmountDue() { 
        return amountDue; 
    }
    public double getAmountPaid() { 
        return amountPaid; 
    }
    public String getStatus() { 
        return status; 
    }

    public double amountRemaining() {
        double rem = amountDue - amountPaid;
        if (rem < 0) {
            rem = 0;
        }
        return rem;
    }
}
