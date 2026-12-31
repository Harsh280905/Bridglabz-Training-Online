import java.util.Scanner;

// Calculates a natural-number sum with a while loop and formula, then compares them.
public class NaturalSumWhileCompare {
    public static void main(String[] args) {
        // Read the number from the user.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        // Validate the input before calculating.
        if (number > 0) {
            // Calculate the sum using a while loop.
            long loopSum = 0;
            int counter = 1;
            while (counter <= number) {
                loopSum += counter;
                counter++;
            }

            // Calculate the sum using the formula.
            long formulaSum = (long) number * (number + 1) / 2;

            // Display and compare both results.
            System.out.println("Sum using while loop = " + loopSum);
            System.out.println("Sum using formula = " + formulaSum);
            System.out.println("Are both results equal? " + (loopSum == formulaSum));
        } else {
            System.out.println("The number " + number + " is not a natural number.");
        }
        input.close();
    }
}
