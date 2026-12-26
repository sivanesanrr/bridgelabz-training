import java.util.Scanner;

// Checks if the first of three numbers is the smallest
class SmallestOfThree {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Take three numbers as input
        System.out.print("Enter first number: ");
        int number1 = input.nextInt();
        System.out.print("Enter second number: ");
        int number2 = input.nextInt();
        System.out.print("Enter third number: ");
        int number3 = input.nextInt();

        // Compare first number against the other two
        boolean isFirstSmallest = (number1 <= number2) && (number1 <= number3);

        // Print the boolean outcome
        System.out.println("Is the first number the smallest? " + isFirstSmallest);

        input.close();
    }
}
