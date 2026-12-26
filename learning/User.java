public class User {

    // Common properties
    private final int id;
    private String name;
    private String email;

    // Parent class constructor
    public User(int id, String name, String email) {

        this.id = id;
        this.name = name;
        this.email = email;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // Common method
    public void displayDetails() {

        System.out.println("User ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
    }

    public String getRole() {
        return "USER";
    }
}