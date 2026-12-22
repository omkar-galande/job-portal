public class JobAvailability {
    public static void main(String[] args) {
        int vacancies = 5;
        boolean isJobActive = true;
        boolean hasAlreadyApplied = false;

        if (vacancies > 0 && isJobActive && !hasAlreadyApplied) {

            System.out.println("Application allowed");

        } else {

            System.out.println("Application not allowed");
        }
    }
}
