public class App {
    public static void main(String[] args) {

        //Testing User class
        User brad = new User("Brad Pitt", "brad@forgeblade.co.uk", "FLOOR_MANAGER");
        System.out.println("Signed in as brad: " + brad.signIn("brad@forgeblade.co.uk", "123456"));

        User smith = new User("Ava Smith", "ava@forgeblade.co.uk", "STEELWORKER");

        //Testing Client class
        Client Steve = new Client("Steve Ltd", "ops@Steve.co.uk", "42 Foundry Way");

        //Testing InventoryItem class
        InventoryItem steel = new InventoryItem("STL-12", "Steel Bar 12mm", "Aisle 1", 100, 200, 20);
        InventoryItem rivets = new InventoryItem("RVT-10", "Rivet Pack", "Aisle 3", 500, 800, 100);

        //Testing Job class and related classes aka JobMaterial and Payment classes
        Job job = new Job("J-1001", "Gate Fabrication", "PLANNED", 9, Steve);
        job.assignWorker(smith);
        job.addMaterial(steel, 20, 10); 
        job.addMaterial(rivets, 100, 40);
        job.createPayment(750.00);

        // job.addTime(6); //call this is add extra hours worked
        job.markCompleted(); //call this when job is done to consume materials from inventory and set status to DONE

        if (job.getPayment() != null) {
            job.getPayment().recordPayment(750.00);
            System.out.println("Payment status: " + job.getPayment().getStatus()
                + " | remaining: " + job.getPayment().amountRemaining());
        }

        System.out.println("Steel qty: " + steel.itemQuantity());
        System.out.println("Rivets qty: " + rivets.itemQuantity());
        System.out.println("Job status: " + job.getStatus() + " | Assigned to: " + job.getAssignedWorkers().get(0).getName() + " | Hours: " + job.getDurationHours());
    }
}

