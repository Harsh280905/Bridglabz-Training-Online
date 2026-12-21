import java.util.Scanner;

public class RoadTripFuelEstimator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Distance (km): ");
        double distance = scanner.nextDouble();

        System.out.print("Enter Mileage (km/L): ");
        double mileage = scanner.nextDouble();

        System.out.print("Enter Petrol Price (Rs/L): ");
        double pricePerLiter = scanner.nextDouble();

        System.out.print("Enter Number of Friends: ");
        int friends = scanner.nextInt();

        double fuelNeeded = distance / mileage;
        double totalFuelCost = fuelNeeded * pricePerLiter;
        double sharePerHead = totalFuelCost / friends;

        System.out.printf("Fuel Needed    : %.2f L%n", fuelNeeded);
        System.out.printf("Total Fuel Cost: Rs %.2f%n", totalFuelCost);
        System.out.printf("Share Per Head : Rs %.2f%n", sharePerHead);

        scanner.close();
    }
}