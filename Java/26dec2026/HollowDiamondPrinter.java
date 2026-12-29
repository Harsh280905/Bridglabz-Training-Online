import java.util.Scanner;

public class HollowDiamondPrinter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter half height: ");
        int halfHeight = sc.nextInt();

        // Upper half (rows 1 to halfHeight)
        for (int row = 1; row <= halfHeight; row++) {
            // Leading spaces
            for (int space = 1; space <= halfHeight - row; space++) {
                System.out.print(" ");
            }
            // Hollow star border
            for (int col = 1; col <= (2 * row - 1); col++) {
                if (col == 1 || col == (2 * row - 1)) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

        // Lower half (rows halfHeight - 1 down to 1)
        for (int row = halfHeight - 1; row >= 1; row--) {
            // Leading spaces
            for (int space = 1; space <= halfHeight - row; space++) {
                System.out.print(" ");
            }
            // Hollow star border
            for (int col = 1; col <= (2 * row - 1); col++) {
                if (col == 1 || col == (2 * row - 1)) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

        sc.close();
    }
}
