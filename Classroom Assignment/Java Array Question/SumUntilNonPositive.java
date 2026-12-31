import java.util.Scanner;

// Adds positive decimal numbers until zero or a negative number is entered.
public class SumUntilNonPositive {
    public static void main(String[] args) {
        // Create the Scanner and initialize the running total.
        Scanner input = new Scanner(System.in);
        double total = 0.0;

        // Keep accepting values until a non-positive value is entered.
        while (true) {
            System.out.print("Enter a number (0 or negative to stop): ");
            double enteredValue = input.nextDouble();

            // Stop the loop when the entered value is zero or negative.
            if (enteredValue <= 0) {
                break;
            }

            // Add the positive value to the running total.
            total += enteredValue;
        }

        // Display the final sum.
        System.out.println("The sum of positive numbers is " + total);
        input.close();
    }
}
