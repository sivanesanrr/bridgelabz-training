// Checks whether a given month and day fall within Spring Season (March 20 to June 20)
class SpringSeason {
    public static void main(String[] args) {
        // Parse month and day from command-line arguments
        int month = Integer.parseInt(args[0]);
        int day = Integer.parseInt(args[1]);

        // Month day bounds for spring season
        int marchStart = 20;
        int marchMax = 31;
        int aprilMax = 30;
        int mayMax = 31;
        int juneEnd = 20;

        // Check if the date lies between March 20 and June 20 inclusive
        boolean isMarchSpring = (month == 3 && day >= marchStart && day <= marchMax);
        boolean isAprilSpring = (month == 4 && day >= 1 && day <= aprilMax);
        boolean isMaySpring = (month == 5 && day >= 1 && day <= mayMax);
        boolean isJuneSpring = (month == 6 && day >= 1 && day <= juneEnd);

        boolean isSpring = isMarchSpring || isAprilSpring || isMaySpring || isJuneSpring;

        if (isSpring) {
            System.out.println("Its a Spring Season");
        } else {
            System.out.println("Not a Spring Season");
        }
    }
}
