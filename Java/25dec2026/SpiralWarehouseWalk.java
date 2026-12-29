import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SpiralWarehouseWalk {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();
        System.out.print("Enter number of columns: ");
        int cols = sc.nextInt();

        int[][] grid = new int[rows][cols];
        System.out.println("Enter the grid elements row by row:");
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                grid[r][c] = sc.nextInt();
            }
        }

        List<Integer> spiralOrder = new ArrayList<>();
        int top = 0;
        int bottom = rows - 1;
        int left = 0;
        int right = cols - 1;

        while (top <= bottom && left <= right) {
            // Sweep top row (left to right)
            for (int col = left; col <= right; col++) {
                spiralOrder.add(grid[top][col]);
            }
            top++;

            // Sweep right column (top to bottom)
            for (int row = top; row <= bottom; row++) {
                spiralOrder.add(grid[row][right]);
            }
            right--;

            // Sweep bottom row (right to left)
            if (top <= bottom) {
                for (int col = right; col >= left; col--) {
                    spiralOrder.add(grid[bottom][col]);
                }
                bottom--;
            }

            // Sweep left column (bottom to top)
            if (left <= right) {
                for (int row = bottom; row >= top; row--) {
                    spiralOrder.add(grid[row][left]);
                }
                left++;
            }
        }

        System.out.println("Spiral Order: " + spiralOrder);
        sc.close();
    }
}
