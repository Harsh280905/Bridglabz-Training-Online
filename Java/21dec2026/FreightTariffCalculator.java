import java.util.Scanner;

public class FreightTariffCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Zone (N/S/E/W): ");
        char zone = Character.toUpperCase(scanner.next().trim().charAt(0));

        System.out.print("Enter Weight (kg): ");
        double weight = scanner.nextDouble();

        System.out.print("Hazardous (true/false): ");
        boolean isHazardous = scanner.nextBoolean();

        System.out.print("Priority Overnight (true/false): ");
        boolean isPriority = scanner.nextBoolean();

        double rate;
        switch (zone) {
            case 'N':
                rate = 12.0;
                break;
            case 'S':
                rate = 15.0;
                break;
            case 'E':
                rate = 18.0;
                break;
            case 'W':
                rate = 14.0;
                break;
            default:
                System.out.println("Invalid zone. Use N, S, E, or W.");
                scanner.close();
                return;
        }

        double baseCharge = weight * rate;
        double heavyFee = (weight > 50) ? baseCharge * 0.10 : 0.0;
        double hazardFee = isHazardous ? 500.0 : 0.0;

        double combinedTotal = baseCharge + heavyFee + hazardFee;
        double priorityTotal = isPriority ? combinedTotal * 1.25 : combinedTotal;

        System.out.printf("Zone Base Charge  : Rs %.2f%n", baseCharge);
        System.out.printf("Heavy Fee (10%%)   : Rs %.2f%n", heavyFee);
        System.out.printf("Hazard Escort Fee : Rs %.2f%n", hazardFee);
        System.out.printf("Priority Total    : Rs %.2f%n", priorityTotal);

        scanner.close();
    }
}