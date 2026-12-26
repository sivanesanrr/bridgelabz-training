import java.util.Scanner;

// Calculates the factorial of a positive integer using a while loop
class FactorialWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Ask for a positive integer
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        if (number > 0) {
            // Use long to avoid early overflow (accurate up to 20!)
            long factorial = 1;
            int counter = 1;

            while (counter <= number) {
                factorial = factorial * counter;
                counter++;
            }

            System.out.println("Factorial of " + number + " is " + factorial);
        } else {
            System.out.println("The number " + number + " is not a positive integer");
        }

        input.close();
    }
}
