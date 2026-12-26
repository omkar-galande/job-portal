public class Candidate extends User {

    // Candidate-specific properties
    private double cgpa;
    private int experience;

    // Constructor
    public Candidate(int id, String name,
                     String email, double cgpa,
                     int experience) {

        // Call parent constructor
        super(id, name, email);

        setCgpa(cgpa);
        setExperience(experience);
    }

    // Getters
    public double getCgpa() {
        return cgpa;
    }

    public int getExperience() {
        return experience;
    }

    // Setters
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

    // Override parent method
    @Override
    public void displayDetails() {

        // Display common user information
        super.displayDetails();

        // Display candidate information
        System.out.println("CGPA: " + cgpa);
        System.out.println("Experience: " + experience);
    }

    @Override
    public String getRole() {

        return "CANDIDATE";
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

        System.out.println("Role: " +
                candidate1.getRole());

        System.out.println("Eligible: " +
                candidate1.isEligible());
    }
}