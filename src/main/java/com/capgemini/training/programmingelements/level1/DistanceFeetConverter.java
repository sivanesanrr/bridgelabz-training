import java.util.Scanner;

class DistanceFeetConverter {
   public static void main(String[] args) {
      Scanner input = new Scanner(System.in);
      double feetPerYard = 3.0;
      double yardsPerMile = 1760.0;

      // Read distance in feet
      System.out.print("Enter distance in feet: ");
      double distanceInFeet = input.nextDouble();

      // Convert feet to yards and miles
      double distanceInYards = distanceInFeet / feetPerYard;
      double distanceInMiles = distanceInYards / yardsPerMile;

      System.out.println("The distance " + distanceInFeet + " feet is " + distanceInYards + " yards and " + distanceInMiles + " miles");
      input.close();
   }
}
