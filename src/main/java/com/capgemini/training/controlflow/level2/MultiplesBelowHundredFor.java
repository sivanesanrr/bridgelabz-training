import java.util.Scanner;

class MultiplesBelowHundredFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int upperLimit = 100;
        int lowerLimit = 1;

        // Read a positive number below 100
        System.out.print("Enter a positive integer less than 100: ");
        int number = input.nextInt();

        // Fixed sheet typo: print each matching multiple i instead of printing number
        if (number > 0 && number < upperLimit) {
            System.out.println("Multiples of " + number + " below 100 are:");
            for (int i = upperLimit; i >= lowerLimit; i--) {
                if (i % number != 0) {
                    continue;
                }
                System.out.println(i);
            }
        } else {
            System.out.println("Input must be a positive integer less than 100.");
        }

        input.close();
    }
}
