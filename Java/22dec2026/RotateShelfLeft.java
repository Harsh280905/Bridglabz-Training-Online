import java.util.Arrays;
import java.util.Scanner;

public class RotateShelfLeft {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of items on shelf: ");
        int n = sc.nextInt();
        int[] shelf = new int[n];

        System.out.println("Enter " + n + " shelf items:");
        for (int i = 0; i < n; i++) {
            shelf[i] = sc.nextInt();
        }

        System.out.print("Rotate left by K steps: ");
        int k = sc.nextInt();

        int effectiveK = ((k % n) + n) % n; // Safe for negative/large K
        int[] updatedShelf = new int[n];

        for (int i = 0; i < n; i++) {
            updatedShelf[i] = shelf[(i + effectiveK) % n];
        }

        System.out.println("Updated Shelf: " + Arrays.toString(updatedShelf));
        sc.close();
    }
}
