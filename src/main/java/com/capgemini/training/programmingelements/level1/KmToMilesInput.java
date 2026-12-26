import java.util.Scanner;

class KmToMilesInput {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double kmPerMile = 1.6;

        // Using nextDouble() so decimal distances work (lab hint mentioned nextInt())
        System.out.print("Enter distance in km: ");
        double km = input.nextDouble();

        double miles = km / kmPerMile;

        System.out.println("The total miles is " + miles + " mile for the given " + km + " km");
        input.close();
    }
}
