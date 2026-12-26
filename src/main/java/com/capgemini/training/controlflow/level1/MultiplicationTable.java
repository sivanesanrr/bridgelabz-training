import java.util.Scanner;

// Displays the multiplication table of a number from 6 to 9
class MultiplicationTable {
   public static void main(String[] args) {
      Scanner input = new Scanner(System.in);

      // Range of multipliers
      int startMultiplier = 6;
      int endMultiplier = 9;

      // Read the base number
      System.out.print("Enter a number for the multiplication table: ");
      int number = input.nextInt();

      // Print table entries from 6 to 9
      for (int i = startMultiplier; i <= endMultiplier; i++) {
         int product = number * i;
         System.out.println(number + " * " + i + " = " + product);
      }

      input.close();
   }
}
