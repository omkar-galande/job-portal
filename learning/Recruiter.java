public class Recruiter {

    int id;
    String name;
    String company;
    String email;
    boolean isVerified;
    int activeJobs;

    void displayDetails() {
        System.out.println("Recruiter ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Company: " + company);
        System.out.println("Email: " + email);
        System.out.println("Is Verified: " + isVerified);
        System.out.println("Active Jobs: " + activeJobs);
    }

    boolean canPostJob() {

        return activeJobs < 10 && isVerified;

    }

    public static void main(String[] args) {

        Recruiter recruiter1 = new Recruiter();
        recruiter1.id = 1;
        recruiter1.name = "XYZ";
        recruiter1.company = "LALA Company";
        recruiter1.email = "om@gmail.com";
        recruiter1.isVerified = true;
        recruiter1.activeJobs = 7;

        recruiter1.displayDetails();

        System.out.println("Can post job: "
                + recruiter1.canPostJob());
        // Assign values

        // Call displayDetails()

        // Call canPostJob()

    }
}