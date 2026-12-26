import java.util.Scanner;

class SimpleInterest {
   public static void main(String[] args) {
      Scanner input = new Scanner(System.in);

      // Read principal, rate of interest, and time period
      System.out.print("Enter Principal: ");
      double principal = input.nextDouble();
      System.out.print("Enter Rate of Interest: ");
      double rate = input.nextDouble();
      System.out.print("Enter Time: ");
      double time = input.nextDouble();

      // Calculate simple interest
      double simpleInterest = (principal * rate * time) / 100.0;

      System.out.println("The Simple Interest is " + simpleInterest + " for Principal " + principal
            + ", Rate of Interest " + rate + " and Time " + time);

      input.close();
   }
}
