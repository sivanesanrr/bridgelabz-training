import java.util.Scanner;

// Rocket launch countdown using a for loop
class RocketCountdownFor {
   public static void main(String[] args) {
      Scanner input = new Scanner(System.in);

      // Get the initial number for the countdown
      System.out.print("Start countdown from: ");
      int startValue = input.nextInt();

      // Print each number down to 1
      for (int i = startValue; i >= 1; i--) {
         System.out.println(i);
      }

      input.close();
   }
}
