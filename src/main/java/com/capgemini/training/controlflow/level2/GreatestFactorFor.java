import java.util.Scanner;

class GreatestFactorFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int greatestFactor = 1;

        // Read input integer
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Search downward from number - 1 for the largest factor
        if (number > 0) {
            for (int i = number - 1; i >= 1; i--) {
                if (number % i == 0) {
                    greatestFactor = i;
                    break;
                }
            }
            System.out.println("Greatest factor of " + number + " besides itself is: " + greatestFactor);
        } else {
            System.out.println("Enter a positive integer greater than 0.");
        }

        input.close();
    }
}
