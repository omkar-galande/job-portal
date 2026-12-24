public class JobListings {

    public static void main(String[] args) {

        String[] jobs = {
                "Java Developer",
                "Python Developer",
                "React Developer",
                "Cloud Engineer",
                "Software Engineer"
        };

        System.out.println("===== Available Jobs =====");

        // Traverse the array
        for (int i = 0; i < jobs.length; i++) {

            System.out.println((i + 1) + ". " + jobs[i]);
        }
    }
}

// Time Complexity: O(n)
// Auxiliary Space Complexity: O(1)