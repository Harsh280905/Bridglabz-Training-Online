import java.util.Scanner;

public class PascalTriangleBuilder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int numRows = sc.nextInt();

        int[][] triangle = new int[numRows][];

        for (int r = 0; r < numRows; r++) {
            triangle[r] = new int[r + 1];
            // Outer edges start and end with 1
            triangle[r][0] = 1;
            triangle[r][r] = 1;

            // Inner entries equal sum of two entries directly above
            for (int c = 1; c < r; c++) {
                triangle[r][c] = triangle[r - 1][c - 1] + triangle[r - 1][c];
            }
        }

        for (int r = 0; r < numRows; r++) {
            for (int c = 0; c <= r; c++) {
                System.out.print(triangle[r][c]);
                if (c < r) {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

        sc.close();
    }
}
