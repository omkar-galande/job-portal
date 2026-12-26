public class SalaryCalculatorDemo {

    // Calculate annual salary
    public static double calculateSalary(
            double monthlySalary) {

        return monthlySalary * 12;
    }

    // Calculate annual salary with bonus
    public static double calculateSalary(
            double monthlySalary, double bonus) {

        return monthlySalary * 12 + bonus;
    }

    public static void main(String[] args) {

        System.out.println(calculateSalary(50000));

        System.out.println(calculateSalary(50000, 100000));
    }
}