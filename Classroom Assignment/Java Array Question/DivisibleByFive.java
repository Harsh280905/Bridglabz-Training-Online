import java.util.Scanner;

// Checks whether an integer is divisible by 5.
public class DivisibleByFive {
    public static void main(String[] args) {
        // Create a Scanner object and read the number.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Check divisibility using the remainder operator.
        boolean isDivisibleByFive = number % 5 == 0;

        // Display the result.
        System.out.println("Is the number " + number + " divisible by 5? " + isDivisibleByFive);
        input.close();
    }
}
