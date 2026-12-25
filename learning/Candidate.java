public class Candidate {

    // Private instance variables
    private int id;
    private String name;
    private String email;
    private double cgpa;
    private int experience;

    // Parameterized constructor
    public Candidate(int id, String name,
                     String email, double cgpa,
                     int experience) {

        this.id = id;
        this.name = name;
        this.email = email;

        setCgpa(cgpa);
        setExperience(experience);
    }

    // Getter methods
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public double getCgpa() {
        return cgpa;
    }

    public int getExperience() {
        return experience;
    }

    // Setter methods
    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setCgpa(double cgpa) {

        if (cgpa >= 0 && cgpa <= 10) {
            this.cgpa = cgpa;
        } else {
            System.out.println("Invalid CGPA");
        }
    }

    public void setExperience(int experience) {

        if (experience >= 0) {
            this.experience = experience;
        } else {
            System.out.println("Invalid experience");
        }
    }

    // Display candidate information
    public void displayDetails() {

        System.out.println("Candidate ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("CGPA: " + cgpa);
        System.out.println("Experience: " + experience);
    }

    // Business logic
    // Time Complexity: O(1)
    // Space Complexity: O(1)
    public boolean isEligible() {

        return cgpa >= 7.0 && experience >= 1;
    }

    public static void main(String[] args) {

        Candidate candidate1 = new Candidate(
                101,
                "Rahul",
                "rahul@example.com",
                7.95,
                1
        );

        candidate1.displayDetails();

        System.out.println("Eligible: " +
                candidate1.isEligible());

        // Update CGPA
        candidate1.setCgpa(8.50);

        System.out.println("Updated CGPA: " +
                candidate1.getCgpa());

        // Test invalid CGPA
        candidate1.setCgpa(15);

        System.out.println("Current CGPA: " +
                candidate1.getCgpa());
    }
}