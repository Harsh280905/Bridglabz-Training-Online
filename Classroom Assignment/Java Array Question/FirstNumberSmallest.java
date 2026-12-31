import java.util.Scanner;

// Checks whether the first of three numbers is the smallest.
public class FirstNumberSmallest {
    public static void main(String[] args) {
        // Read the three numbers from the user.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter three numbers: ");
        int number1 = input.nextInt();
        int number2 = input.nextInt();
        int number3 = input.nextInt();

        // Compare the first number with the other two.
        boolean isFirstSmallest = number1 <= number2 && number1 <= number3;

        // Display the result.
        System.out.println("Is the first number the smallest? " + isFirstSmallest);
        input.close();
    }
}
