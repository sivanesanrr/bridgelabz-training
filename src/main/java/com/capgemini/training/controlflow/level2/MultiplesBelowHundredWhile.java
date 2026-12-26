import java.util.Scanner;

class MultiplesBelowHundredWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int maxLimit = 100;

        // Read a positive integer less than 100
        System.out.print("Enter a positive integer below 100: ");
        int number = input.nextInt();

        // Fixed sheet typo: start counter at 99 (not number - 1) and decrement before continue
        if (number > 0 && number < maxLimit) {
            System.out.println("Multiples of " + number + " below 100 are:");
            int counter = 99;
            while (counter >= 1) {
                int currentValue = counter;
                counter--;
                if (currentValue % number != 0) {
                    continue;
                }
                System.out.println(currentValue);
            }
        } else {
            System.out.println("Please enter a positive integer less than 100.");
        }

        input.close();
    }
}
