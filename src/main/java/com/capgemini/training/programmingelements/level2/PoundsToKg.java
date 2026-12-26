import java.util.Scanner;

class PoundsToKg {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Lab sheet states "1 pound = 2.2 kg", which is reversed; 1 kg = 2.2 pounds, so divide by 2.2
        double poundsPerKg = 2.2;

        System.out.print("Enter weight in pounds: ");
        double weight = input.nextDouble();

        // Convert pounds to kilograms
        double weightInKg = weight / poundsPerKg;

        System.out.println("The weight of the person in pound is " + weight + " and in kg is " + weightInKg);

        input.close();
    }
}
