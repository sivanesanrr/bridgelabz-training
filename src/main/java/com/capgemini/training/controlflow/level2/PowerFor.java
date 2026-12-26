import java.util.Scanner;

class PowerFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read base number and exponent
        System.out.print("Enter the base (positive integer): ");
        int number = input.nextInt();

        System.out.print("Enter the power (positive integer): ");
        int power = input.nextInt();

        long result = 1;

        // Multiply number by itself power times
        if (number > 0 && power > 0) {
            for (int i = 1; i <= power; i++) {
                result = result * number;
            }
            System.out.println(number + " raised to the power " + power + " is: " + result);
        } else {
            System.out.println("Both number and power must be positive integers.");
        }

        input.close();
    }
}
