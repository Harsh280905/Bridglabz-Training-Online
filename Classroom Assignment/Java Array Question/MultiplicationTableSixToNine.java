import java.util.Scanner;

// Prints the multiplication table of a number for multipliers 6 through 9.
public class MultiplicationTableSixToNine {
    public static void main(String[] args) {
        // Read the number from the user.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Calculate and print the table for multipliers 6, 7, 8, and 9.
        for (int multiplier = 6; multiplier <= 9; multiplier++) {
            int result = number * multiplier;
            System.out.println(number + " * " + multiplier + " = " + result);
        }
        input.close();
    }
}
