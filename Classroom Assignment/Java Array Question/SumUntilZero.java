import java.util.Scanner;

// Adds user-entered decimal numbers until the user enters zero.
public class SumUntilZero {
    public static void main(String[] args) {
        // Create the Scanner and initialize the running total.
        Scanner input = new Scanner(System.in);
        double total = 0.0;

        // Read the first value before entering the loop.
        System.out.print("Enter a number (0 to stop): ");
        double enteredValue = input.nextDouble();

        // Continue adding values until zero is entered.
        while (enteredValue != 0) {
            total += enteredValue;

            // Read the next value.
            System.out.print("Enter a number (0 to stop): ");
            enteredValue = input.nextDouble();
        }

        // Display the final sum.
        System.out.println("The sum of the entered numbers is " + total);
        input.close();
    }
}
