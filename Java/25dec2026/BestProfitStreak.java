import java.util.Scanner;

public class BestProfitStreak {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of days: ");
        int n = sc.nextInt();

        int[] profits = new int[n];
        System.out.println("Enter the daily profit/loss values:");
        for (int i = 0; i < n; i++) {
            profits[i] = sc.nextInt();
        }

        int currentStreak = profits[0];
        int bestStreak = profits[0];

        for (int i = 1; i < profits.length; i++) {
            // Extend or restart streak
            currentStreak = Math.max(profits[i], currentStreak + profits[i]);
            // Update peak total seen so far
            bestStreak = Math.max(bestStreak, currentStreak);
        }

        System.out.println("Best Unbroken Streak Total: " + bestStreak);
        sc.close();
    }
}
