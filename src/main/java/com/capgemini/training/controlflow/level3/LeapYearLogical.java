import java.util.Scanner;

class LeapYearLogical {
   public static void main(String[] args) {
      Scanner input = new Scanner(System.in);

      System.out.print("Enter a year (1582 or later): ");
      int year = input.nextInt();
      int startYear = 1582;

      // Single condition combining Gregorian start and leap year rules
      if (year >= startYear && ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0)) {
         System.out.println(year + " is a Leap Year.");
      } else {
         System.out.println(year + " is not a Leap Year.");
      }

      input.close();
   }
}
