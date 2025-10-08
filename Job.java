import java.util.ArrayList;

public class Job {
    private String jobId;
    private String type;
    private String status; // "PLANNED", "IN_PROGRESS", "DONE"
    private int durationHours;

    private ArrayList<User> assignedWorkers;
    private Client client;

    private ArrayList<JobMaterial> materials;
    private Payment payment;

    public Job(String jobId, String type, String status, int durationHours, Client client) {
        this.jobId = jobId;
        this.type = type;
        this.status = status;
        this.durationHours = durationHours;
        this.client = client;
        this.assignedWorkers = new ArrayList<User>();
        this.materials = new ArrayList<JobMaterial>();
        this.payment = null;
    }

    public String getJobId() { 
        return jobId; 
    }
    public String getType() { 
        return type; 
    }
    public String getStatus() { 
        return status; 
    }
    public int getDurationHours() { 
        return durationHours; 
    }
    public Client getClient() { 
        return client; 
    }
    public ArrayList<User> getAssignedWorkers() { 
        return assignedWorkers; 
    }
    public ArrayList<JobMaterial> getMaterials() { 
        return materials; 
    }
    public Payment getPayment() { 
        return payment; 
    }

    public void addTime(int hours) {
        if (hours < 0) {
            return;
        }
        durationHours = durationHours + hours;
    }

    public void assignWorker(User user) {
        if (user == null) {
            return;
        }

        if (assignedWorkers.size() >= 2) {
            return;
        }
        assignedWorkers.add(user);
    }

    public void addMaterial(InventoryItem item, int requiredQty) {
        JobMaterial jm = new JobMaterial(item, requiredQty, 0);
        materials.add(jm);
    }

    public void addMaterial(InventoryItem item, int requiredQty, int consumedNow) {
        if (consumedNow < 0) {
            consumedNow = 0;
        }

        if (consumedNow > requiredQty) {
            consumedNow = requiredQty;
        }

        JobMaterial jm = new JobMaterial(item, requiredQty, consumedNow);
        materials.add(jm);
    }

    public void markCompleted() {
        if ("DONE".equals(status)) {
            return;
        }

        for (int i = 0; i < materials.size(); i++) {
            JobMaterial jm = materials.get(i);
            jm.consumeFromInventory();
        }

        status = "DONE";
        if (payment == null) {
            payment = new Payment(this, 0.0);
        }
    }

    public void createPayment(double amountDue) {
        payment = new Payment(this, amountDue);
    }
}
