import java.util.Scanner;

class TriangleArea {
   public static void main(String[] args) {
      Scanner input = new Scanner(System.in);
      double cmPerInch = 2.54;
      double sqCmPerSqInch = cmPerInch * cmPerInch;

      // Assuming base and height are provided in centimeters
      System.out.print("Enter triangle base (in cm): ");
      double base = input.nextDouble();

      System.out.print("Enter triangle height (in cm): ");
      double height = input.nextDouble();

      // Compute area in sq cm and convert to sq inches
      double areaSqCm = 0.5 * base * height;
      double areaSqInches = areaSqCm / sqCmPerSqInch;

      System.out.println("The area of the triangle is " + areaSqCm + " square cm and " + areaSqInches + " square inches");
      input.close();
   }
}
