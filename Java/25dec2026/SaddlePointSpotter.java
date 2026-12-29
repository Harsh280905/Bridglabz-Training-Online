import java.util.Scanner;

public class SaddlePointSpotter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();
        System.out.print("Enter number of columns: ");
        int cols = sc.nextInt();

        int[][] grid = new int[rows][cols];
        System.out.println("Enter the elevation grid elements row by row:");
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                grid[r][c] = sc.nextInt();
            }
        }

        boolean found = false;

        for (int r = 0; r < rows; r++) {
            // Find minimum value in the current row
            int minVal = grid[r][0];
            int minCol = 0;
            for (int c = 1; c < cols; c++) {
                if (grid[r][c] < minVal) {
                    minVal = grid[r][c];
                    minCol = c;
                }
            }

            // Check if this minimum value is also the maximum in its column
            boolean isColMax = true;
            for (int k = 0; k < rows; k++) {
                if (grid[k][minCol] > minVal) {
                    isColMax = false;
                    break;
                }
            }

            if (isColMax) {
                System.out.println("Saddle Point: " + minVal + " at (Row " + (r + 1) + ", Col " + (minCol + 1) + ")");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No saddle point found.");
        }

        sc.close();
    }
}
