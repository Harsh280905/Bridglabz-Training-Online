import java.util.Scanner;

// Performs a rocket countdown using a for loop.
public class RocketCountdownFor {
    public static void main(String[] args) {
        // Read the starting countdown value.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter countdown starting value: ");
        int counter = input.nextInt();

        // Print each value while counting down to 1.
        for (int currentNumber = counter; currentNumber >= 1; currentNumber--) {
            System.out.println(currentNumber);
        }

        // Announce the end of the countdown.
        System.out.println("Liftoff!");
        input.close();
    }
}
