import java.util.Arrays;
import java.util.Scanner;

public class LongestConsecutiveRun {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of badge numbers: ");
        int n = sc.nextInt();

        if (n == 0) {
            System.out.println("Longest Consecutive Run Length: 0");
            sc.close();
            return;
        }

        int[] nums = new int[n];
        System.out.println("Enter the badge numbers:");
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        // Sort array so consecutive numbers sit next to each other
        Arrays.sort(nums);

        int longestStreak = 1;
        int currentStreak = 1;

        for (int i = 1; i < n; i++) {
            // Ignore duplicates
            if (nums[i] == nums[i - 1]) {
                continue;
            }
            // Consecutive +1 step
            if (nums[i] == nums[i - 1] + 1) {
                currentStreak++;
            } else {
                currentStreak = 1;
            }
            longestStreak = Math.max(longestStreak, currentStreak);
        }

        System.out.println("Longest Consecutive Run Length: " + longestStreak);
        sc.close();
    }
}
