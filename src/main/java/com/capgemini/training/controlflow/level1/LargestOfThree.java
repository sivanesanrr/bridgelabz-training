import java.util.Scanner;

// Checks which of the three entered numbers is the largest
class LargestOfThree {
   public static void main(String[] args) {
      Scanner input = new Scanner(System.in);

      // Gather the three integers from the user
      System.out.print("Enter the first number: ");
      int firstNumber = input.nextInt();
      System.out.print("Enter the second number: ");
      int secondNumber = input.nextInt();
      System.out.print("Enter the third number: ");
      int thirdNumber = input.nextInt();

      // Evaluate each number as the largest
      boolean isFirstLargest = (firstNumber >= secondNumber) && (firstNumber >= thirdNumber);
      boolean isSecondLargest = (secondNumber >= firstNumber) && (secondNumber >= thirdNumber);
      boolean isThirdLargest = (thirdNumber >= firstNumber) && (thirdNumber >= secondNumber);

      // Output all three comparisons
      System.out.println("Is the first number the largest? " + isFirstLargest);
      System.out.println("Is the second number the largest? " + isSecondLargest);
      System.out.println("Is the third number the largest? " + isThirdLargest);

      input.close();
   }
}
