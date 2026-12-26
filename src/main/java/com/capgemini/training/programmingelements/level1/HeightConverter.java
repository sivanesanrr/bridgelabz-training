import java.util.Scanner;

class HeightConverter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Conversion constants
        double cmPerInch = 2.54;
        int inchesPerFoot = 12;

        System.out.print("Enter your height in cm: ");
        double heightCm = input.nextDouble();

        // Convert cm to total inches, then split into feet and remaining inches
        double totalInches = heightCm / cmPerInch;
        int feet = (int) (totalInches / inchesPerFoot);
        double remainingInches = totalInches % inchesPerFoot;

        System.out.println("Your Height in cm is " + heightCm + " while in feet is " + feet + " and inches is " + remainingInches);
        input.close();
    }
}
