public class Recruiter {

    private int id;
    private String name;
    private String company;
    private String email;
    private boolean isVerified;
    private int activeJobs;

    public Recruiter(int id, String name, String company, String email, boolean isVerified, int activeJobs) {
        this.id = id;
        this.name = name;
        this.company = company;
        this.email = email;
        this.isVerified = isVerified;
        this.activeJobs = activeJobs;

        setActiveJobs(activeJobs);
    }

    public Recruiter(int id, String name,
                     String company, String email) {

        this(id, name, company, email, false, 0);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean isVerified() {
        return isVerified;
    }

    public void setVerified(boolean verified) {
        isVerified = verified;
    }

    public int getActiveJobs() {
        return activeJobs;
    }

    public void setActiveJobs(int activeJobs) {

        if (activeJobs >= 0) {
            this.activeJobs = activeJobs;
        } else {
            System.out.println("Invalid active jobs");
        }
    }

    public boolean canPostJob() {

        return isVerified && activeJobs < 10;
    }

    public void displayDetails() {

        System.out.println("Recruiter ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Company: " + company);
        System.out.println("Email: " + email);
        System.out.println("Verified: " + isVerified);
        System.out.println("Active Jobs: " + activeJobs);
    }

    public static void main(String[] args) {

            Recruiter recruiter1 = new Recruiter(
                    1,
                    "XYZ",
                    "LALA Company",
                    "om@gmail.com",
                    true,
                    7
            );

            recruiter1.displayDetails();

            System.out.println("Can post job: "
                    + recruiter1.canPostJob());

            // Test invalid active jobs
            recruiter1.setActiveJobs(-5);

            System.out.println("Current active jobs: "
                    + recruiter1.getActiveJobs());

            // Remove verification
            recruiter1.setVerified(false);

            System.out.println("Can post job: "
                    + recruiter1.canPostJob());

            // Test overloaded constructor
            Recruiter recruiter2 = new Recruiter(
                    2,
                    "Rahul",
                    "ABC Company",
                    "rahul@gmail.com"
            );

            System.out.println("\n===== Recruiter 2 =====");

            recruiter2.displayDetails();

            System.out.println("Can post job: "
                    + recruiter2.canPostJob());

    }
}