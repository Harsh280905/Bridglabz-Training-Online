import java.util.Scanner;

public class GridPerimeterSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();
        System.out.print("Enter number of columns: ");
        int cols = sc.nextInt();

        int[][] grid = new int[rows][cols];
        System.out.println("Enter grid elements row by row:");
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                grid[r][c] = sc.nextInt();
            }
        }

        int borderSum = 0;
        int interiorSum = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (r == 0 || r == rows - 1 || c == 0 || c == cols - 1) {
                    borderSum += grid[r][c];
                } else {
                    interiorSum += grid[r][c];
                }
            }
        }

        System.out.println("Outer Border Sum: " + borderSum);
        System.out.println("Interior Sum: " + interiorSum);
        sc.close();
    }
}
