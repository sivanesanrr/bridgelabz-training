import java.util.Scanner;

// Compares the sum of natural numbers using a for loop and the formula
class NaturalSumFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read the input number
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        if (number > 0) {
            // Compute sum via for loop
            long forSum = 0;
            for (int i = 1; i <= number; i++) {
                forSum += i;
            }

            // Compute sum via formula
            long formulaSum = (long) number * (number + 1) / 2;
            boolean matches = (forSum == formulaSum);

            // Display results
            System.out.println("Sum using for loop: " + forSum);
            System.out.println("Sum using formula: " + formulaSum);
            System.out.println("Both calculations match: " + matches);
        } else {
            System.out.println("The number " + number + " is not a natural number");
        }

        input.close();
    }
}
