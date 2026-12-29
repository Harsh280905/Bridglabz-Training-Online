import java.util.Scanner;

public class FirstRepeatingCode {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of batch codes: ");
        int n = sc.nextInt();

        int[] codes = new int[n];
        System.out.println("Enter batch codes:");
        for (int i = 0; i < n; i++) {
            codes[i] = sc.nextInt();
        }

        boolean found = false;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (codes[j] == codes[i]) {
                    System.out.println("First Repeat Found: " + codes[i] + " (at Position " + (i + 1) + ")");
                    found = true;
                    break;
                }
            }
            if (found) {
                break;
            }
        }

        if (!found) {
            System.out.println("No repeating code found.");
        }

        sc.close();
    }
}
