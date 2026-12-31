import java.util.Scanner;

// Calculates the factorial of a non-negative integer using a while loop.
public class FactorialWhile {
    public static void main(String[] args) {
        // Read the integer from the user.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a non-negative integer: ");
        int number = input.nextInt();

        // Validate the input and calculate the factorial.
        if (number >= 0) {
            long factorial = 1;
            int counter = 1;

            // Multiply all integers from 1 through the entered number.
            while (counter <= number) {
                factorial *= counter;
                counter++;
            }

            // Display the calculated factorial.
            System.out.println("Factorial of " + number + " = " + factorial);
        } else {
            System.out.println("Factorial is not defined for negative integers.");
        }
        input.close();
    }
}
