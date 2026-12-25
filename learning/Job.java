public class Job {

    private int id;
    private String title;
    private String company;
    private double salary;
    private int vacancies;
    private boolean isActive;

    // Parameterized constructor
    public Job(int id, String title, String company,
               double salary, int vacancies,
               boolean isActive) {

        this.id = id;
        this.title = title;
        this.company = company;
        this.isActive = isActive;

        setSalary(salary);
        setVacancies(vacancies);
    }

    // Overloaded constructor
    public Job(int id, String title, String company) {

        this(id, title, company, 0, 0, false);
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getCompany() {
        return company;
    }

    public double getSalary() {
        return salary;
    }

    public int getVacancies() {
        return vacancies;
    }

    public boolean isActive() {
        return isActive;
    }

    // Setters with validation
    public void setSalary(double salary) {

        if (salary >= 0 && Double.isFinite(salary)) {
            this.salary = salary;
        } else {
            System.out.println("Invalid salary");
        }
    }

    public void setVacancies(int vacancies) {

        if (vacancies >= 0) {
            this.vacancies = vacancies;
        } else {
            System.out.println("Invalid vacancies");
        }
    }

    public void setActive(boolean active) {
        this.isActive = active;
    }

    // Business logic
    // Time Complexity: O(1)
    // Space Complexity: O(1)
    public boolean isAvailable() {

        return vacancies > 0 && isActive;
    }

    public void displayJobDetails() {

        System.out.println("Job ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Company: " + company);
        System.out.println("Salary: " + salary);
        System.out.println("Vacancies: " + vacancies);
        System.out.println("Active: " + isActive);
    }

    public static void main(String[] args) {

        Job job1 = new Job(
                1001,
                "Java Developer",
                "ABC Technologies",
                800000,
                5,
                true
        );

        job1.displayJobDetails();

        System.out.println("Available: " +
                job1.isAvailable());

        // Test invalid vacancies
        job1.setVacancies(-5);

        System.out.println("Current vacancies: " +
                job1.getVacancies());

        // Close the job
        job1.setActive(false);

        System.out.println("Available: " +
                job1.isAvailable());

        // Test overloaded constructor
        Job job2 = new Job(
                1002,
                "React Developer",
                "XYZ Technologies"
        );

        System.out.println("\n===== Job 2 =====");

        job2.displayJobDetails();
    }
}