import java.util.Scanner;

class FactorsFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt user for a positive integer
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Find and print all factors strictly less than number
        if (number > 0) {
            System.out.println("Factors of " + number + " are:");
            for (int i = 1; i < number; i++) {
                if (number % i == 0) {
                    System.out.println(i);
                }
            }
        } else {
            System.out.println("The number must be a positive integer.");
        }

        input.close();
    }
}
