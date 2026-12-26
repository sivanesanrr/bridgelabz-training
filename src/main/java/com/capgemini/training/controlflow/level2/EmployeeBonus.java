import java.util.Scanner;

class EmployeeBonus {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double bonusRate = 0.05;
        int minYears = 5;
        double bonusAmount = 0.0;

        // Collect employee salary and service duration
        System.out.print("Enter employee salary: ");
        double salary = input.nextDouble();

        System.out.print("Enter years of service: ");
        int yearsOfService = input.nextInt();

        // Calculate bonus if eligible
        if (yearsOfService > minYears) {
            bonusAmount = salary * bonusRate;
            System.out.println("The bonus amount is: " + bonusAmount);
        } else {
            System.out.println("No bonus awarded. Bonus amount is: " + bonusAmount);
        }

        input.close();
    }
}
