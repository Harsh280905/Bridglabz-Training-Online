import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ExactChangeBreakdown {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter amount paid (Rs): ");
        int paid = sc.nextInt();
        System.out.print("Enter ticket fare (Rs): ");
        int fare = sc.nextInt();

        if (paid < fare) {
            System.out.println("Insufficient amount paid. Short by Rs " + (fare - paid));
            sc.close();
            return;
        }

        int change = paid - fare;
        System.out.println("Change Owed: Rs " + change);

        if (change == 0) {
            System.out.println("No change required.");
            sc.close();
            return;
        }

        int[] denominations = {500, 200, 100, 50, 20, 10, 5, 2, 1};
        List<String> breakdown = new ArrayList<>();
        int remaining = change;

        for (int denom : denominations) {
            int count = remaining / denom;
            if (count > 0) {
                breakdown.add(denom + "x" + count);
                remaining %= denom;
            }
        }

        System.out.println(String.join(" | ", breakdown));
        sc.close();
    }
}
