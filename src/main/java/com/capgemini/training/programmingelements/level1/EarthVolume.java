class EarthVolume {
    public static void main(String[] args) {
        double radiusKm = 6378;
        double kmPerMile = 1.6;
        double volumeFactor = 4.0 / 3.0;

        // Convert radius to miles first
        double radiusMiles = radiusKm / kmPerMile;

        // Volume of a sphere: (4/3) * pi * r^3
        double volumeKm3 = volumeFactor * Math.PI * radiusKm * radiusKm * radiusKm;
        double volumeMiles3 = volumeFactor * Math.PI * radiusMiles * radiusMiles * radiusMiles;

        System.out.println("The volume of earth in cubic kilometers is " + volumeKm3 + " and cubic miles is " + volumeMiles3);
    }
}
