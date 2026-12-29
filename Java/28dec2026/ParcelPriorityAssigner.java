import java.util.Scanner;

public class ParcelPriorityAssigner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Is parcel fragile? (Yes/No): ");
        String fragile = sc.next().trim();
        System.out.print("Is parcel perishable? (Yes/No): ");
        String perishable = sc.next().trim();
        System.out.print("Is parcel express? (Yes/No): ");
        String express = sc.next().trim();
        System.out.print("Enter distance (km): ");
        int distance = sc.nextInt();

        int score = 0;
        if (fragile.equalsIgnoreCase("Yes")) {
            score += 40;
        }
        if (perishable.equalsIgnoreCase("Yes")) {
            score += 50;
        }
        if (express.equalsIgnoreCase("Yes")) {
            score += 30;
        }
        if (distance > 200) {
            score += 20;
        }

        String tier;
        if (score >= 80) {
            tier = "Tier-1 Urgent";
        } else if (score >= 40) {
            tier = "Tier-2 Fast";
        } else {
            tier = "Tier-3 Standard";
        }

        System.out.println("Priority Score: " + score + " | Tier: " + tier);
        sc.close();
    }
}
