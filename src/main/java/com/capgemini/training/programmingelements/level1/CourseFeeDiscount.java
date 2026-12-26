class CourseFeeDiscount {
   public static void main(String[] args) {
      // Fee details before discount
      double fee = 125000;
      double discountPercent = 10;

      // Find discount amount and payable fee
      double discount = (fee * discountPercent) / 100.0;
      double finalFee = fee - discount;

      System.out.println("The discount amount is INR " + discount + " and final discounted fee is INR " + finalFee);
   }
}
