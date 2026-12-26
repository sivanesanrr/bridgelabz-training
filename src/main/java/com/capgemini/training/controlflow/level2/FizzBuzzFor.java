import java.util.Scanner;

class FizzBuzzFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int fizzDivisor = 3;
        int buzzDivisor = 5;

        // Take a positive integer from the user
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Run FizzBuzz sequence using a for loop
        if (number > 0) {
            for (int i = 1; i <= number; i++) {
                if (i % fizzDivisor == 0 && i % buzzDivisor == 0) {
                    System.out.println("FizzBuzz");
                } else if (i % fizzDivisor == 0) {
                    System.out.println("Fizz");
                } else if (i % buzzDivisor == 0) {
                    System.out.println("Buzz");
                } else {
                    System.out.println(i);
                }
            }
        } else {
            System.out.println("Please enter a positive integer.");
        }

        input.close();
    }
}
