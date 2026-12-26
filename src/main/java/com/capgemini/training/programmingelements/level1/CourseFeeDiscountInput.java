import java.util.Scanner;

class CourseFeeDiscountInput {
   public static void main(String[] args) {
      Scanner input = new Scanner(System.in);

      // Read course fee and discount percentage from user
      System.out.print("Enter the course fee (INR): ");
      double fee = input.nextDouble();

      System.out.print("Enter the discount percentage: ");
      double discountPercent = input.nextDouble();

      // Calculate final amount after discount
      double discount = (fee * discountPercent) / 100.0;
      double finalFee = fee - discount;

      System.out.println("The discount amount is INR " + discount + " and final discounted fee is INR " + finalFee);

      input.close();
   }
}
