public class User {
    private String name;
    private String email;
    private String role;

    public User(String name, String email, String role) {
        this.name = name;
        this.email = email;
        this.role = role;
    }

    public String getName() { 
        return name; 
    }
    public String getEmail() { 
        return email; 
    }
    public String getRole() { 
        return role; 
    }

    public boolean signIn(String email, String password) {
        return this.email.equalsIgnoreCase(email) && password != null && password.length() > 0;
    }
}
