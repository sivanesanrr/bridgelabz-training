import java.util.Scanner;

class TotalIncome {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input salary and bonus amounts
        System.out.print("Enter your salary (INR): ");
        double salary = input.nextDouble();
        System.out.print("Enter your bonus (INR): ");
        double bonus = input.nextDouble();

        // Add salary and bonus to get total income
        double totalIncome = salary + bonus;

        System.out.println("The salary is INR " + salary + " and bonus is INR " + bonus
                + ". Hence Total Income is INR " + totalIncome);

        input.close();
    }
}
