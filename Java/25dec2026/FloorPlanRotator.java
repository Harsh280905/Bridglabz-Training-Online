import java.util.Arrays;
import java.util.Scanner;

public class FloorPlanRotator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter grid size n (for n x n square grid): ");
        int n = sc.nextInt();

        int[][] grid = new int[n][n];
        System.out.println("Enter the grid elements row by row:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                grid[i][j] = sc.nextInt();
            }
        }

        // Step 1: Transpose (flip across main diagonal)
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int temp = grid[i][j];
                grid[i][j] = grid[j][i];
                grid[j][i] = temp;
            }
        }

        // Step 2: Reverse each row left to right
        for (int i = 0; i < n; i++) {
            int left = 0;
            int right = n - 1;
            while (left < right) {
                int temp = grid[i][left];
                grid[i][left] = grid[i][right];
                grid[i][right] = temp;
                left++;
                right--;
            }
        }

        System.out.println("Rotated 90 Clockwise:");
        for (int[] row : grid) {
            System.out.println(Arrays.toString(row));
        }

        sc.close();
    }
}
