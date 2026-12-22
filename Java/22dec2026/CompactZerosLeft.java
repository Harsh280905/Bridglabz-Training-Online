import java.util.Arrays;
import java.util.Scanner;

public class CompactZerosLeft {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of bins: ");
        int n = sc.nextInt();
        int[] rowCounts = new int[n];

        System.out.println("Enter " + n + " bin counts:");
        for (int i = 0; i < n; i++) {
            rowCounts[i] = sc.nextInt();
        }

        int writePos = 0;

        // Copy non-zero counts forward in original order
        for (int num : rowCounts) {
            if (num != 0) {
                rowCounts[writePos] = num;
                writePos++;
            }
        }

        // Fill trailing positions with 0
        for (int i = writePos; i < rowCounts.length; i++) {
            rowCounts[i] = 0;
        }

        System.out.println("Compacted Row: " + Arrays.toString(rowCounts));
        sc.close();
    }
}
