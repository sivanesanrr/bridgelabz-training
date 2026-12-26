import java.util.Scanner;

// Computes the sum of the first n natural numbers using the formula
class NaturalNumberSum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Ask the user for a number
        System.out.print("Enter an integer: ");
        int number = input.nextInt();

        // Check if it is a natural number (positive integer)
        if (number > 0) {
            long sum = (long) number * (number + 1) / 2;
            System.out.println("The sum of " + number + " natural numbers is " + sum);
        } else {
            System.out.println("The number " + number + " is not a natural number");
        }

        input.close();
    }
}
