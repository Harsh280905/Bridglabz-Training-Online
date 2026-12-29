import java.util.Scanner;

public class WaterSupplyBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter water usage (kL): ");
        double usage = sc.nextDouble();

        double usageCharge = 0.0;
        if (usage <= 20) {
            usageCharge = usage * 15.0;
        } else if (usage <= 50) {
            usageCharge = (20 * 15.0) + ((usage - 20) * 28.0);
        } else {
            usageCharge = (20 * 15.0) + (30 * 28.0) + ((usage - 50) * 42.0);
        }

        double rebate = 0.0;
        double levy = 0.0;

        if (usage < 15) {
            rebate = 100.0;
        } else if (usage > 60) {
            levy = usageCharge * 0.12;
        }

        double total = Math.max(0.0, usageCharge - rebate + levy);

        if (rebate > 0) {
            System.out.printf("Usage Charge: Rs %.2f | Rebate: Rs %.2f | Total: Rs %.2f%n", usageCharge, rebate, total);
        } else if (levy > 0) {
            System.out.printf("Usage Charge: Rs %.2f | Levy (12%%): Rs %.2f | Total: Rs %.2f%n", usageCharge, levy, total);
        } else {
            System.out.printf("Usage Charge: Rs %.2f | Total: Rs %.2f%n", usageCharge, total);
        }

        sc.close();
    }
}
