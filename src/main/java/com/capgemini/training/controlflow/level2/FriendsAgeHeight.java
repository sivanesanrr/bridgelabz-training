import java.util.Scanner;

class FriendsAgeHeight {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String firstFriend = "Amar";
        String secondFriend = "Akbar";
        String thirdFriend = "Anthony";

        // Input age and height for each friend
        System.out.print("Enter age of " + firstFriend + ": ");
        int amarAge = input.nextInt();
        System.out.print("Enter height of " + firstFriend + ": ");
        double amarHeight = input.nextDouble();

        System.out.print("Enter age of " + secondFriend + ": ");
        int akbarAge = input.nextInt();
        System.out.print("Enter height of " + secondFriend + ": ");
        double akbarHeight = input.nextDouble();

        System.out.print("Enter age of " + thirdFriend + ": ");
        int anthonyAge = input.nextInt();
        System.out.print("Enter height of " + thirdFriend + ": ");
        double anthonyHeight = input.nextDouble();

        // Find the youngest friend
        int youngestAge = amarAge;
        String youngestFriend = firstFriend;

        if (akbarAge < youngestAge) {
            youngestAge = akbarAge;
            youngestFriend = secondFriend;
        }
        if (anthonyAge < youngestAge) {
            youngestAge = anthonyAge;
            youngestFriend = thirdFriend;
        }

        // Find the tallest friend
        double tallestHeight = amarHeight;
        String tallestFriend = firstFriend;

        if (akbarHeight > tallestHeight) {
            tallestHeight = akbarHeight;
            tallestFriend = secondFriend;
        }
        if (anthonyHeight > tallestHeight) {
            tallestHeight = anthonyHeight;
            tallestFriend = thirdFriend;
        }

        // Display the results
        System.out.println("The youngest friend is " + youngestFriend + " (age " + youngestAge + ").");
        System.out.println("The tallest friend is " + tallestFriend + " (height " + tallestHeight + ").");

        input.close();
    }
}
