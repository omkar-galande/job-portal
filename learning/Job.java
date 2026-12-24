public class Job {

    // Instance variables
    int id;
    String title;
    String company;
    double salary;
    int vacancies;
    boolean isActive;

    // Display job information
    void displayJobDetails() {

        System.out.println("Job ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Company: " + company);
        System.out.println("Salary: " + salary);
        System.out.println("Vacancies: " + vacancies);
        System.out.println("Active: " + isActive);
    }

    // Check job availability
    boolean isAvailable() {

        return vacancies > 0 && isActive;
    }

    public static void main(String[] args) {

        Job job1 = new Job();

        job1.id = 1001;
        job1.title = "Java Developer";
        job1.company = "ABC Technologies";
        job1.salary = 800000;
        job1.vacancies = 5;
        job1.isActive = true;

        job1.displayJobDetails();

        System.out.println("Available: " +
                job1.isAvailable());
    }
}