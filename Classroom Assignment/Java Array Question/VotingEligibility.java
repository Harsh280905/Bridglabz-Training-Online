import java.util.Scanner;

// Checks whether a person is eligible to vote based on age.
public class VotingEligibility {
    public static void main(String[] args) {
        // Read the person's age.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter age: ");
        int age = input.nextInt();

        // Check the minimum voting age.
        if (age >= 18) {
            System.out.println("The person's age is " + age + " and can vote.");
        } else {
            System.out.println("The person's age is " + age + " and cannot vote.");
        }
        input.close();
    }
}
