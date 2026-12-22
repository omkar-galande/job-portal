public class CandidateEligibility {

    public static void main(String[] args) {

        // Candidate details
        double cgpa = 7.95;
        int experience = 1;
        boolean knowsJava = true;
        boolean availableForWork = true;

        // Job requirements
        double minimumCgpa = 7.0;
        int minimumExperience = 1;

        // Check candidate eligibility
        if (cgpa >= minimumCgpa
                && experience >= minimumExperience
                && knowsJava
                && availableForWork) {

            System.out.println("Candidate is eligible to apply.");

        } else {

            System.out.println("Candidate is not eligible to apply.");
        }
    }
}