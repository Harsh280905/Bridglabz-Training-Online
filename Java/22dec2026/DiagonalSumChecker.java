import java.util.Scanner;

public class DiagonalSumChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter grid size n (for n x n): ");
        int n = sc.nextInt();
        int[][] grid = new int[n][n];

        System.out.println("Enter the " + n + "x" + n + " grid elements:");
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                grid[r][c] = sc.nextInt();
            }
        }

        int primarySum = 0;
        int secondarySum = 0;

        for (int i = 0; i < n; i++) {
            primarySum += grid[i][i];
            secondarySum += grid[i][n - 1 - i];
        }

        System.out.println("Primary Diagonal  : " + primarySum);
        System.out.println("Secondary Diagonal: " + secondarySum);
        sc.close();
    }
}
