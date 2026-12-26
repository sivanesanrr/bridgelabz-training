import java.util.Scanner;

// Demonstrate operator precedence with floating-point numbers
class DoubleOpt {
   public static void main(String[] args) {
      Scanner input = new Scanner(System.in);

      // Read three double values
      System.out.print("Enter a: ");
      double a = input.nextDouble();
      System.out.print("Enter b: ");
      double b = input.nextDouble();
      System.out.print("Enter c: ");
      double c = input.nextDouble();

      // Calculate the four operations
      double op1 = a + b * c;
      double op2 = a * b + c;
      double op3 = c + a / b;
      double op4 = a % b + c;

      // Show results
      System.out.println("The results of Double Operations are:");
      System.out.println("a + b * c = " + op1);
      System.out.println("a * b + c = " + op2);
      System.out.println("c + a / b = " + op3);
      System.out.println("a % b + c = " + op4);

      input.close();
   }
}
