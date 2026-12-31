import java.util.Scanner;

// Performs a rocket countdown using a while loop.
public class RocketCountdownWhile {
    public static void main(String[] args) {
        // Read the starting countdown value.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter countdown starting value: ");
        int counter = input.nextInt();

        // Print each value while counting down to 1.
        while (counter >= 1) {
            System.out.println(counter);
            counter--;
        }

        // Announce the end of the countdown.
        System.out.println("Liftoff!");
        input.close();
    }
}
