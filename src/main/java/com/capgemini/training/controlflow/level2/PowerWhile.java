import java.util.Scanner;

class PowerWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input base and exponent values
        System.out.print("Enter a positive base number: ");
        int number = input.nextInt();

        System.out.print("Enter a positive power value: ");
        int power = input.nextInt();

        long result = 1;
        int counter = 0;

        // Compute power using a while loop
        if (number > 0 && power > 0) {
            while (counter < power) {
                result = result * number;
                counter++;
            }
            System.out.println(number + " raised to the power " + power + " is: " + result);
        } else {
            System.out.println("Please enter positive integers for both number and power.");
        }

        input.close();
    }
}
