import java.util.Scanner;

// Identifies whether a number is positive, negative, or zero.
public class PositiveNegativeZero {
    public static void main(String[] args) {
        // Read an integer from the user.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Determine the sign of the number.
        if (number > 0) {
            System.out.println("The number is positive.");
        } else if (number < 0) {
            System.out.println("The number is negative.");
        } else {
            System.out.println("The number is zero.");
        }
        input.close();
    }
}
