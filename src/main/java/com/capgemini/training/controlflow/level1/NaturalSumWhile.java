import java.util.Scanner;

// Compares the sum of natural numbers using a while loop and the formula
class NaturalSumWhile {
   public static void main(String[] args) {
      Scanner input = new Scanner(System.in);

      // Input the value of n
      System.out.print("Enter a natural number: ");
      int number = input.nextInt();

      if (number > 0) {
         // Calculate sum using a while loop
         long whileSum = 0;
         int counter = 1;
         while (counter <= number) {
            whileSum = whileSum + counter;
            counter++;
         }

         // Calculate sum using the closed-form formula
         long formulaSum = (long) number * (number + 1) / 2;
         boolean isMatch = (whileSum == formulaSum);

         // Print both results and comparison
         System.out.println("Sum using while loop: " + whileSum);
         System.out.println("Sum using formula: " + formulaSum);
         System.out.println("Do both results match? " + isMatch);
      } else {
         System.out.println("The number " + number + " is not a natural number");
      }

      input.close();
   }
}
