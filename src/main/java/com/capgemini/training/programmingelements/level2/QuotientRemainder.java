import java.util.Scanner;

// Program to find the quotient and remainder of two integers
class QuotientRemainder {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read the two numbers from the user
        System.out.print("Enter the first number: ");
        int number1 = input.nextInt();
        System.out.print("Enter the second number: ");
        int number2 = input.nextInt();

        // Compute quotient and remainder using division and modulus
        int quotient = number1 / number2;
        int remainder = number1 % number2;

        // Display the result
        System.out.println("The Quotient is " + quotient + " and Reminder is " + remainder
                + " of two number " + number1 + " and " + number2);

        input.close();
    }
}
