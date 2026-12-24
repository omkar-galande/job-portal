public class JobSalaryFilter {

    public static void main(String[] args) {

        String[] jobs = {
                "Java Developer",
                "Python Developer",
                "React Developer",
                "Cloud Engineer",
                "Software Engineer"
        };

        int[] salaries = {
                800000, 600000, 500000, 1000000, 1200000
        };

        int minimumSalary = 700000;

        System.out.println("===== Matching Jobs =====");

        for (int i = 0; i < jobs.length; i++) {

            if (salaries[i] >= minimumSalary) {

                System.out.println(jobs[i] + " - " + salaries[i]);

            }
        }
    }
}