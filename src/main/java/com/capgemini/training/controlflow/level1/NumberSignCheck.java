import java.util.Scanner;

// Identifies whether an entered number is positive, negative, or zero
class NumberSignCheck {
   public static void main(String[] args) {
      Scanner input = new Scanner(System.in);

      // Prompt user for an integer value
      System.out.print("Enter a number to check its sign: ");
      int number = input.nextInt();

      // Classify the number using if / else if / else
      if (number > 0) {
         System.out.println("positive");
      } else if (number < 0) {
         System.out.println("negative");
      } else {
         System.out.println("zero");
      }

      input.close();
   }
}
