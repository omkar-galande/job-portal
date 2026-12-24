public class JobApplicationService {

    public static void main(String[] args) {

        int vacancies = 5;
        boolean isJobActive = true;
        boolean hasAlreadyApplied = false;

        // Call the canApply() method
        boolean result =  canApply(vacancies, isJobActive, hasAlreadyApplied);

        if (result) {
            System.out.println("Application allowed");
        } else {
            System.out.println("Application not allowed");
        }

    }

    public static boolean canApply(
            int vacancies,
            boolean isJobActive,
            boolean hasAlreadyApplied) {

        // Write your return statement here
        return vacancies > 0 && isJobActive && !hasAlreadyApplied;

    }
}