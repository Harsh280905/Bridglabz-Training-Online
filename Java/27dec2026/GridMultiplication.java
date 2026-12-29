import java.util.Arrays;
import java.util.Scanner;

public class GridMultiplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter rows of Grid A (r1): ");
        int r1 = sc.nextInt();
        System.out.print("Enter cols of Grid A / rows of Grid B (c1_r2): ");
        int common = sc.nextInt();
        System.out.print("Enter cols of Grid B (c2): ");
        int c2 = sc.nextInt();

        int[][] a = new int[r1][common];
        System.out.println("Enter elements of Grid A row by row:");
        for (int r = 0; r < r1; r++) {
            for (int c = 0; c < common; c++) {
                a[r][c] = sc.nextInt();
            }
        }

        int[][] b = new int[common][c2];
        System.out.println("Enter elements of Grid B row by row:");
        for (int r = 0; r < common; r++) {
            for (int c = 0; c < c2; c++) {
                b[r][c] = sc.nextInt();
            }
        }

        int[][] product = new int[r1][c2];
        for (int r = 0; r < r1; r++) {
            for (int c = 0; c < c2; c++) {
                int sum = 0;
                for (int k = 0; k < common; k++) {
                    sum += a[r][k] * b[k][c];
                }
                product[r][c] = sum;
            }
        }

        System.out.println("Product Grid:");
        for (int[] row : product) {
            System.out.println(Arrays.toString(row));
        }

        sc.close();
    }
}
