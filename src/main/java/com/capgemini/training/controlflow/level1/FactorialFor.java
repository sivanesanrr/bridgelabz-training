import java.util.Scanner;

// Calculates the factorial of a positive integer using a for loop
class FactorialFor {
   public static void main(String[] args) {
      Scanner input = new Scanner(System.in);

      // Prompt for the number
      System.out.print("Enter a positive number: ");
      int number = input.nextInt();

      if (number > 0) {
         // long prevents overflow for values up to 20
         long factorial = 1;

         for (int i = 1; i <= number; i++) {
            factorial *= i;
         }

         System.out.println("The factorial of " + number + " is " + factorial);
      } else {
         System.out.println("The number " + number + " is not a positive integer");
      }

      input.close();
   }
}
