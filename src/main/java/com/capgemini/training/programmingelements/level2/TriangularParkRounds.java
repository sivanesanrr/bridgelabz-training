import java.util.Scanner;

class TriangularParkRounds {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Target run distance is 5 km (5000 meters)
        double distance = 5000.0;

        // Read the three sides of the triangular park in meters
        System.out.print("Enter side 1 of the park (meters): ");
        double side1 = input.nextDouble();
        System.out.print("Enter side 2 of the park (meters): ");
        double side2 = input.nextDouble();
        System.out.print("Enter side 3 of the park (meters): ");
        double side3 = input.nextDouble();

        // Compute perimeter and required rounds
        double perimeter = side1 + side2 + side3;
        double rounds = distance / perimeter;

        System.out.println("The total number of rounds the athlete will run is " + rounds
                + " to complete 5 km");

        input.close();
    }
}
