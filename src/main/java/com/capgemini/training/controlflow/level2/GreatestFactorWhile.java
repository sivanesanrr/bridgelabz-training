import java.util.Scanner;

class GreatestFactorWhile {
   public static void main(String[] args) {
      Scanner input = new Scanner(System.in);

      int greatestFactor = 1;

      // Get the integer from the user
      System.out.print("Enter a positive integer: ");
      int number = input.nextInt();

      // Check downward using a while loop until the first divisor is found
      if (number > 0) {
         int counter = number - 1;
         while (counter >= 1) {
            if (number % counter == 0) {
               greatestFactor = counter;
               break;
            }
            counter--;
         }
         System.out.println("The greatest factor of " + number + " (excluding itself) is: " + greatestFactor);
      } else {
         System.out.println("Please enter a positive integer.");
      }

      input.close();
   }
}
