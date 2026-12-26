import java.util.Scanner;

class OddEvenNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read the upper limit from the user
        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        int start = 1;

        // Check whether the input is a natural number
        if (number > 0) {
            for (int i = start; i <= number; i++) {
                if (i % 2 == 0) {
                    System.out.println(i + " is an even number");
                } else {
                    System.out.println(i + " is an odd number");
                }
            }
        } else {
            System.out.println("The number " + number + " is not a natural number.");
        }

        input.close();
    }
}
