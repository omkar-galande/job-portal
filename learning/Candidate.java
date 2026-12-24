public class Candidate {

    // Instance variables
    int id;
    String name;
    String email;
    double cgpa;
    int experience;

    // Instance method
    void displayDetails() {

        System.out.println("Candidate ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("CGPA: " + cgpa);
        System.out.println("Experience: " + experience);
    }

    // Business logic
    boolean isEligible() {

        return cgpa >= 7.0 && experience >= 1;
    }

    public static void main(String[] args) {

        // Create first candidate object
        Candidate candidate1 = new Candidate();

        candidate1.id = 101;
        candidate1.name = "Rahul";
        candidate1.email = "rahul@example.com";
        candidate1.cgpa = 7.95;
        candidate1.experience = 1;

        // Create second candidate object
        Candidate candidate2 = new Candidate();

        candidate2.id = 102;
        candidate2.name = "Amit";
        candidate2.email = "amit@example.com";
        candidate2.cgpa = 6.50;
        candidate2.experience = 0;

        System.out.println("===== Candidate 1 =====");

        candidate1.displayDetails();

        System.out.println("Eligible: " +
                candidate1.isEligible());

        System.out.println("\n===== Candidate 2 =====");

        candidate2.displayDetails();

        System.out.println("Eligible: " +
                candidate2.isEligible());
    }
}