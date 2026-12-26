import java.util.Scanner;

// Computes an employee bonus of 5% when years of service exceed 5
class EmployeeBonus {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Bonus policy values
        double bonusRate = 0.05;
        int minYears = 5;

        // Read employee salary and years of service
        System.out.print("Enter employee salary: ");
        double salary = input.nextDouble();
        System.out.print("Enter years of service: ");
        double yearsOfService = input.nextDouble();

        // Calculate bonus if eligible
        double bonusAmount = 0.0;
        if (yearsOfService > minYears) {
            bonusAmount = salary * bonusRate;
        }

        // Display the bonus amount
        System.out.println("The bonus amount is " + bonusAmount);

        input.close();
    }
}
