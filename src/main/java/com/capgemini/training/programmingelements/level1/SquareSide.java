import java.util.Scanner;

class SquareSide {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double numberOfSides = 4.0;

        System.out.print("Enter the perimeter of the square: ");
        double perimeter = input.nextDouble();

        // All four sides of a square are equal
        double side = perimeter / numberOfSides;

        System.out.println("The length of the side is " + side + " whose perimeter is " + perimeter);
        input.close();
    }
}
