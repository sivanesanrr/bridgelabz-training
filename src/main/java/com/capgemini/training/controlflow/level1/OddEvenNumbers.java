import java.util.Scanner;

// Prints whether each number from 1 up to the given natural number is odd or even
class OddEvenNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read the upper limit
        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        // Check for a natural number before looping
        if (number > 0) {
            for (int i = 1; i <= number; i++) {
                if (i % 2 == 0) {
                    System.out.println(i + " is even");
                } else {
                    System.out.println(i + " is odd");
                }
            }
        } else {
            System.out.println("The number " + number + " is not a natural number");
        }

        input.close();
    }
}
