import java.util.Scanner;

public class DepositBatchAudit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of deposit slips: ");
        int n = sc.nextInt();

        int[] deposits = new int[n];
        System.out.println("Enter deposit amounts (Rs):");
        for (int i = 0; i < n; i++) {
            deposits[i] = sc.nextInt();
        }

        int validTotal = 0;
        boolean frozen = false;

        for (int amount : deposits) {
            if (amount == 99999) {
                System.out.println("Emergency freeze triggered!");
                frozen = true;
                break;
            }
            if (amount == 0) {
                System.out.println("Skipped canceled slip");
                continue;
            }
            System.out.println("Counted slip: Rs " + amount);
            validTotal += amount;
        }

        if (!frozen) {
            System.out.println("Batch audit completed without freeze.");
        }
        System.out.println("Audited Valid Total: Rs " + validTotal);
        sc.close();
    }
}
