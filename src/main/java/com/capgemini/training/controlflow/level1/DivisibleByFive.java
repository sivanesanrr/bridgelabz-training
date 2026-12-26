import java.util.Scanner;

// Program to check whether a given integer is divisible by 5
class DivisibleByFive {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read the number from the user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Check divisibility using the modulus operator
        int divisor = 5;
        boolean isDivisible = (number % divisor == 0);

        // Show the result
        System.out.println("Is the number " + number + " divisible by 5? " + isDivisible);

        input.close();
    }
}
