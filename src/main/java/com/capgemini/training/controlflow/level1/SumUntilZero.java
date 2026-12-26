import java.util.Scanner;

// Adds decimal numbers entered by the user until 0 is entered
class SumUntilZero {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double total = 0.0;

        // Read the first number before entering the loop
        System.out.print("Enter a number (0 to stop): ");
        double value = input.nextDouble();

        // Keep adding until the user enters 0
        while (value != 0.0) {
            total = total + value;
            System.out.print("Enter a number (0 to stop): ");
            value = input.nextDouble();
        }

        // Display the accumulated sum
        System.out.println("The total sum is " + total);

        input.close();
    }
}
