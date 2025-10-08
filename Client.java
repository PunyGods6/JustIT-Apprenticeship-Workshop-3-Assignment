public class Client {
    private String name;
    private String email;
    private String billingAddress;

    public Client(String name, String email, String billingAddress) {
        this.name = name;
        this.email = email;
        this.billingAddress = billingAddress;
    }

    public String getName() { 
        return name; 
    }
    public String getEmail() { 
        return email; 
    }
    public String getBillingAddress() { 
        return billingAddress; 
    }

    public void updateDetails(String name, String email, String billingAddress) {
        if (name != null) {
            this.name = name;
        }
        if (email != null) {
            this.email = email;
        }
        if (billingAddress != null) {
            this.billingAddress = billingAddress;
        }
    }
}
