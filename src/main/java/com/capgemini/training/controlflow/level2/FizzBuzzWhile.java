import java.util.Scanner;

class FizzBuzzWhile {
   public static void main(String[] args) {
      Scanner input = new Scanner(System.in);

      int fizzValue = 3;
      int buzzValue = 5;

      // Read input number
      System.out.print("Enter a positive number: ");
      int number = input.nextInt();

      // Check positivity before looping
      if (number > 0) {
         int counter = 1;
         while (counter <= number) {
            if (counter % fizzValue == 0 && counter % buzzValue == 0) {
               System.out.println("FizzBuzz");
            } else if (counter % fizzValue == 0) {
               System.out.println("Fizz");
            } else if (counter % buzzValue == 0) {
               System.out.println("Buzz");
            } else {
               System.out.println(counter);
            }
            counter++;
         }
      } else {
         System.out.println("Invalid input. The number must be positive.");
      }

      input.close();
   }
}
