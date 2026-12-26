import java.util.Scanner;

class TravelComputationInput {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read traveler and city names first to avoid newline skipping issues
        System.out.print("Enter your name: ");
        String name = input.nextLine();
        System.out.print("Enter starting city: ");
        String fromCity = input.nextLine();
        System.out.print("Enter via city: ");
        String viaCity = input.nextLine();
        System.out.print("Enter destination city: ");
        String toCity = input.nextLine();

        // Read distances in miles
        System.out.print("Enter distance from " + fromCity + " to " + viaCity + " (in miles): ");
        double distanceFromToVia = input.nextDouble();
        System.out.print("Enter distance from " + viaCity + " to " + toCity + " (in miles): ");
        double distanceViaToFinalCity = input.nextDouble();

        // Read travel times in minutes
        System.out.print("Enter time from " + fromCity + " to " + viaCity + " (in minutes): ");
        int timeFromToVia = input.nextInt();
        System.out.print("Enter time from " + viaCity + " to " + toCity + " (in minutes): ");
        int timeViaToFinalCity = input.nextInt();

        // Calculate total distance and total time
        double totalDistance = distanceFromToVia + distanceViaToFinalCity;
        int totalTime = timeFromToVia + timeViaToFinalCity;

        System.out.println("The Total Distance travelled by " + name + " from " + fromCity + " to " + toCity
                + " via " + viaCity + " is " + totalDistance + " miles and the Total Time taken is "
                + totalTime + " minutes");

        input.close();
    }
}
