import java.util.Scanner;

class LeapYearIfElse {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read the year to check
        System.out.print("Enter a year: ");
        int year = input.nextInt();

        int gregorianStart = 1582;

        // Gregorian calendar rules apply from 1582 onwards
        if (year < gregorianStart) {
            System.out.println("Year must be 1582 or later (Gregorian calendar).");
        } else {
            if (year % 400 == 0) {
                System.out.println(year + " is a Leap Year.");
            } else if (year % 100 == 0) {
                System.out.println(year + " is not a Leap Year.");
            } else if (year % 4 == 0) {
                System.out.println(year + " is a Leap Year.");
            } else {
                System.out.println(year + " is not a Leap Year.");
            }
        }

        input.close();
    }
}
