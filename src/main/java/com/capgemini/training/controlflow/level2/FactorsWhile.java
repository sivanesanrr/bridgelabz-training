import java.util.Scanner;

class FactorsWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read the target integer
        System.out.print("Enter a positive number to find its factors: ");
        int number = input.nextInt();

        // Loop through candidates using a while loop
        if (number > 0) {
            int counter = 1;
            System.out.println("Factors of " + number + " (less than " + number + ") are:");
            while (counter < number) {
                if (number % counter == 0) {
                    System.out.println(counter);
                }
                counter++;
            }
        } else {
            System.out.println("Please provide a positive integer.");
        }

        input.close();
    }
}
