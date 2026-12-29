import java.util.Scanner;

public class BestStockTrade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of trading days: ");
        int n = sc.nextInt();

        if (n < 2) {
            System.out.println("Need at least 2 days to buy and sell.");
            sc.close();
            return;
        }

        int[] prices = new int[n];
        System.out.println("Enter the daily prices (Rs):");
        for (int i = 0; i < n; i++) {
            prices[i] = sc.nextInt();
        }

        int minPrice = prices[0];
        int maxProfit = 0;
        int buyPrice = prices[0];
        int sellPrice = prices[0];

        for (int i = 1; i < n; i++) {
            // Check potential profit if selling today after buying at lowest price seen so far
            int potentialProfit = prices[i] - minPrice;
            if (potentialProfit > maxProfit) {
                maxProfit = potentialProfit;
                buyPrice = minPrice;
                sellPrice = prices[i];
            }

            // Update minimum price seen strictly up to today
            if (prices[i] < minPrice) {
                minPrice = prices[i];
            }
        }

        if (maxProfit > 0) {
            System.out.println("Best Trade Profit: Rs " + maxProfit + " (Buy @ Rs " + buyPrice + ", Sell @ Rs " + sellPrice + ")");
        } else {
            System.out.println("Best Trade Profit: Rs 0 (No profitable trade possible)");
        }

        sc.close();
    }
}
