public class SalaryCalculator {

    public static void main(String[] args) {

        double monthlySalary = 50000;

        double annualSalary =
                calculateAnnualSalary(monthlySalary);

        System.out.println("Annual salary: " + annualSalary);
    }

    public static double calculateAnnualSalary(
            double monthlySalary) {

        return monthlySalary * 12;
    }
}

// Time Complexity: O(1)
// Auxiliary Space Complexity: O(1)