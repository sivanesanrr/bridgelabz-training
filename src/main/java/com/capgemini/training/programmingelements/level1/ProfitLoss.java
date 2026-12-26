class ProfitLoss {
    public static void main(String[] args) {
        // Store cost and selling price in INR
        double costPrice = 129;
        double sellingPrice = 191;

        // Calculate profit and profit percentage
        double profit = sellingPrice - costPrice;
        double profitPercent = (profit / costPrice) * 100.0;

        System.out.println(
            "The Cost Price is INR " + costPrice + " and Selling Price is INR " + sellingPrice
            + "\nThe Profit is INR " + profit + " and the Profit Percentage is " + profitPercent
        );
    }
}
