import java.util.Scanner;

// Prints whether each integer from 1 to the entered number is odd or even.
public class OddEvenNumbers {
    public static void main(String[] args) {
        // Read the upper limit from the user.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        // Validate the input before starting the loop.
        if (number > 0) {
            // Check and print the parity of every number in the range.
            for (int counter = 1; counter <= number; counter++) {
                if (counter % 2 == 0) {
                    System.out.println(counter + " is an even number.");
                } else {
                    System.out.println(counter + " is an odd number.");
                }
            }
        } else {
            System.out.println("The number " + number + " is not a natural number.");
        }
        input.close();
    }
}
