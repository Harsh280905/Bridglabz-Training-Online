import java.util.Scanner;

// Calculates a natural-number sum with a for loop and formula, then compares them.
public class NaturalSumForCompare {
    public static void main(String[] args) {
        // Read the number from the user.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        // Validate the input before calculating.
        if (number > 0) {
            // Calculate the sum using a for loop.
            long loopSum = 0;
            for (int counter = 1; counter <= number; counter++) {
                loopSum += counter;
            }

            // Calculate the sum using the formula.
            long formulaSum = (long) number * (number + 1) / 2;

            // Display and compare both results.
            System.out.println("Sum using for loop = " + loopSum);
            System.out.println("Sum using formula = " + formulaSum);
            System.out.println("Are both results equal? " + (loopSum == formulaSum));
        } else {
            System.out.println("The number " + number + " is not a natural number.");
        }
        input.close();
    }
}
