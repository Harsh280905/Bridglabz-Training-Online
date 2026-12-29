import java.util.Scanner;

public class MagicSquareChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter grid size n (for n x n grid): ");
        int n = sc.nextInt();

        int[][] grid = new int[n][n];
        System.out.println("Enter grid elements row by row:");
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                grid[r][c] = sc.nextInt();
            }
        }

        // Target sum from Row 1
        int targetSum = 0;
        for (int c = 0; c < n; c++) {
            targetSum += grid[0][c];
        }

        boolean isMagic = true;

        // Check all rows
        for (int r = 1; r < n; r++) {
            int rowSum = 0;
            for (int c = 0; c < n; c++) {
                rowSum += grid[r][c];
            }
            if (rowSum != targetSum) {
                isMagic = false;
                break;
            }
        }

        // Check all columns
        if (isMagic) {
            for (int c = 0; c < n; c++) {
                int colSum = 0;
                for (int r = 0; r < n; r++) {
                    colSum += grid[r][c];
                }
                if (colSum != targetSum) {
                    isMagic = false;
                    break;
                }
            }
        }

        // Check main and anti diagonals
        if (isMagic) {
            int mainDiag = 0;
            int antiDiag = 0;
            for (int i = 0; i < n; i++) {
                mainDiag += grid[i][i];
                antiDiag += grid[i][n - 1 - i];
            }
            if (mainDiag != targetSum || antiDiag != targetSum) {
                isMagic = false;
            }
        }

        if (isMagic) {
            System.out.println("Magic Square Check: Valid (Target Sum: " + targetSum + ")");
        } else {
            System.out.println("Not Magic");
        }

        sc.close();
    }
}
