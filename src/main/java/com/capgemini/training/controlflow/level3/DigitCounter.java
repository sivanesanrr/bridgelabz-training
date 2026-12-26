import java.util.Scanner;

class DigitCounter {
   public static void main(String[] args) {
      Scanner input = new Scanner(System.in);

      System.out.print("Enter an integer: ");
      int number = input.nextInt();
      int count = 0;

      // Zero has 1 digit, though the while loop below will not run for 0
      if (number == 0) {
         count = 1;
      } else {
         // Strip one digit at a time until number becomes 0
         while (number != 0) {
            number = number / 10;
            count++;
         }
      }

      System.out.println("Number of digits: " + count);

      input.close();
   }
}
