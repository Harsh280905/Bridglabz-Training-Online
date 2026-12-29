import java.util.Scanner;

public class CrateBalancePoint {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of crates: ");
        int n = sc.nextInt();

        int[] weights = new int[n];
        System.out.println("Enter crate weights:");
        int totalWeight = 0;
        for (int i = 0; i < n; i++) {
            weights[i] = sc.nextInt();
            totalWeight += weights[i];
        }

        int leftSum = 0;
        boolean found = false;

        for (int i = 0; i < n; i++) {
            int rightSum = totalWeight - leftSum - weights[i];
            if (leftSum == rightSum) {
                System.out.println("Balance Point: Slot " + (i + 1) + " (Weight: " + weights[i] + ")");
                found = true;
                break;
            }
            leftSum += weights[i];
        }

        if (!found) {
            System.out.println("No Balance Point");
        }

        sc.close();
    }
}
