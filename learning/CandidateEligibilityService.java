public class CandidateEligibilityService {

    public static void main(String[] args) {

        double cgpa = 7.95;
        int experience = 1;
        boolean knowsJava = true;

        boolean result = isEligible(
                cgpa, experience, knowsJava
        );

        if (result) {
            System.out.println("Candidate is eligible");
        } else {
            System.out.println("Candidate is not eligible");
        }
    }

    // Reusable eligibility method
    public static boolean isEligible(
            double cgpa,
            int experience,
            boolean knowsJava) {

        return cgpa >= 7.0
                && experience >= 1
                && knowsJava;
    }
}

// Time Complexity: O(1)
// Auxiliary Space Complexity: O(1)