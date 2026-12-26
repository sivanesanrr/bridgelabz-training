class KmToMilesFixed {
   public static void main(String[] args) {
      // Note: lab problem #3 says 1 km = 1.6 miles, contradicting #8 (1 mile = 1.6 km); using real conversion km / 1.6
      double distanceKm = 10.8;
      double kmPerMile = 1.6;

      double distanceMiles = distanceKm / kmPerMile;

      System.out.println("The distance " + distanceKm + " km in miles is " + distanceMiles);
   }
}
