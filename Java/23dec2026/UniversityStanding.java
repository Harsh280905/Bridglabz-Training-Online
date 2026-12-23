import java.util.Scanner;

public class UniversityStanding {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter 3 subject marks (out of 100): ");
        double m1 = scanner.nextDouble();
        double m2 = scanner.nextDouble();
        double m3 = scanner.nextDouble();

        double percentage = (m1 + m2 + m3) / 3.0;
        double score10 = percentage / 10.0;

        boolean anyBelow40 = (m1 < 40.0) || (m2 < 40.0) || (m3 < 40.0);
        boolean allAtLeast50 = (m1 >= 50.0) && (m2 >= 50.0) && (m3 >= 50.0);

        String standing;
        if (anyBelow40 || score10 < 4.0) {
            standing = "Fail";
        } else if (score10 >= 8.5 && allAtLeast50) {
            standing = "First Division with Distinction";
        } else if (score10 >= 6.0) {
            standing = "First Division";
        } else {
            standing = "Pass";
        }

        System.out.printf("Percentage: %.2f%% | Score: %.2f/10 | Standing: %s%n",
                percentage, score10, standing);

        scanner.close();
    }
}