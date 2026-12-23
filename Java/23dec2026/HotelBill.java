import java.util.Scanner;

public class HotelBill {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter room type (S/D/U): ");
        char roomType = Character.toUpperCase(scanner.next().charAt(0));

        System.out.print("Enter number of nights: ");
        int nights = scanner.nextInt();

        System.out.print("Peak season? (Y/N): ");
        boolean isPeak = Character.toUpperCase(scanner.next().charAt(0)) == 'Y';

        System.out.print("Weekend? (Y/N): ");
        boolean isWeekend = Character.toUpperCase(scanner.next().charAt(0)) == 'Y';

        System.out.print("Breakfast? (Y/N): ");
        boolean hasBreakfast = Character.toUpperCase(scanner.next().charAt(0)) == 'Y';

        double baseRate;
        switch (roomType) {
            case 'S':
                baseRate = 2500.0;
                break;
            case 'D':
                baseRate = 4000.0;
                break;
            case 'U':
                baseRate = 7000.0;
                break;
            default:
                System.out.println("Invalid room type. Use S, D, or U.");
                scanner.close();
                return;
        }

        double nightlyRate = baseRate;
        if (isPeak) {
            nightlyRate += baseRate * 0.25;
        }
        if (isWeekend) {
            nightlyRate += 500.0;
        }
        if (hasBreakfast) {
            nightlyRate += 350.0;
        }

        double totalBill = nightlyRate * nights;

        System.out.printf("Nightly Rate : Rs %.2f%n", nightlyRate);
        System.out.printf("%d-Night Total: Rs %.2f%n", nights, totalBill);

        scanner.close();
    }
}