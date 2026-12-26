import java.util.Scanner;

// Sums positive numbers until the user enters 0 or a negative value
class SumUntilNonPositive {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double total = 0.0;

        // Loop indefinitely until a non-positive number is given
        while (true) {
            System.out.print("Enter a number (0 or negative to stop): ");
            double value = input.nextDouble();

            if (value <= 0.0) {
                break;
            }

            total += value;
        }

        // Show final total
        System.out.println("Total sum: " + total);

        input.close();
    }
}
