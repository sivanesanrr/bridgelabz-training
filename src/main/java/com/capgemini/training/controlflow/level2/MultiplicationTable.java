import java.util.Scanner;

class MultiplicationTable {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int startMultiplier = 6;
        int endMultiplier = 9;

        // Get the number to generate the table for
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Print multiplication table from 6 to 9
        for (int i = startMultiplier; i <= endMultiplier; i++) {
            int product = number * i;
            System.out.println(number + " * " + i + " = " + product);
        }

        input.close();
    }
}
