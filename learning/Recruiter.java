public class Recruiter extends User {

    // Recruiter-specific private variables
    private String company;
    private boolean isVerified;
    private int activeJobs;

    // Parameterized constructor
    public Recruiter(int id, String name,
                     String company, String email,
                     boolean isVerified, int activeJobs) {

        // Initialize parent class properties
        super(id, name, email);

        // Initialize child class properties
        this.company = company;
        this.isVerified = isVerified;
        setActiveJobs(activeJobs);
    }

    // Overloaded constructor
    public Recruiter(int id, String name,
                     String company, String email) {

        this(id, name, company, email, false, 0);
    }

    // Getter methods
    public String getCompany() {
        return company;
    }

    public boolean isVerified() {
        return isVerified;
    }

    public int getActiveJobs() {
        return activeJobs;
    }

    // Setter methods
    public void setCompany(String company) {
        this.company = company;
    }

    public void setVerified(boolean verified) {
        this.isVerified = verified;
    }

    // Setter with validation
    public void setActiveJobs(int activeJobs) {

        if (activeJobs >= 0) {
            this.activeJobs = activeJobs;
        } else {
            System.out.println("Invalid active jobs");
        }
    }

    // Business logic
    // Time Complexity: O(1)
    // Space Complexity: O(1)
    public boolean canPostJob() {

        return isVerified && activeJobs < 10;
    }

    // Method overriding
    @Override
    public void displayDetails() {

        // Call parent class method
        super.displayDetails();

        // Display recruiter-specific information
        System.out.println("Company: " + company);
        System.out.println("Verified: " + isVerified);
        System.out.println("Active Jobs: " + activeJobs);
    }

    // Override parent class role
    @Override
    public String getRole() {
        return "RECRUITER";
    }

    public static void main(String[] args) {

        // Create recruiter object
        Recruiter recruiter1 = new Recruiter(
                201,
                "Priya",
                "XYZ Technologies",
                "priya@example.com",
                true,
                3
        );

        // Display recruiter details
        recruiter1.displayDetails();

        System.out.println("Role: " +
                recruiter1.getRole());

        System.out.println("Can post job: " +
                recruiter1.canPostJob());

        // Test invalid active jobs
        recruiter1.setActiveJobs(-5);

        System.out.println("Current active jobs: " +
                recruiter1.getActiveJobs());

        // Test job posting limit
        recruiter1.setActiveJobs(10);

        System.out.println("Can post job: " +
                recruiter1.canPostJob());

        // Test overloaded constructor
        Recruiter recruiter2 = new Recruiter(
                202,
                "Rahul",
                "ABC Technologies",
                "rahul@example.com"
        );

        System.out.println("\n===== Recruiter 2 =====");

        recruiter2.displayDetails();

        System.out.println("Role: " +
                recruiter2.getRole());

        System.out.println("Can post job: " +
                recruiter2.canPostJob());
    }
}