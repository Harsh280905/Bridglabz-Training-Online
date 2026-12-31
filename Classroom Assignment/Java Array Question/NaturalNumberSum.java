import java.util.Scanner;

// Checks whether a number is natural and calculates the sum from 1 to n.
public class NaturalNumberSum {
    public static void main(String[] args) {
        // Read the number from the user.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Validate that the number is positive.
        if (number > 0) {
            // Calculate the sum using the arithmetic formula.
            long sum = (long) number * (number + 1) / 2;
            System.out.println("The sum of " + number + " natural numbers is " + sum);
        } else {
            // Display a message for a non-natural number.
            System.out.println("The number " + number + " is not a natural number");
        }
        input.close();
    }
}
