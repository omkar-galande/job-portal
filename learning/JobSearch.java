public class JobSearch {

    public static void main(String[] args) {

        String[] jobs = {
                "Java Developer",
                "Python Developer",
                "React Developer",
                "Cloud Engineer",
                "Software Engineer"
        };

        String search = "Java Developer";
        boolean found = false;

        for (String job : jobs) {

            if (job.equalsIgnoreCase(search)) {

                System.out.println("Job found: " + job);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Job not found");
        }
    }
}

// Time Complexity: O(n) in worst case
// Auxiliary Space Complexity: O(1)
// Assuming bounded-length job titles