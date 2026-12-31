import java.util.Scanner;

// Calculates a 5 percent bonus for employees with more than five years of service.
public class EmployeeBonus {
    public static void main(String[] args) {
        // Read salary and years of service.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter employee salary: ");
        double salary = input.nextDouble();
        System.out.print("Enter years of service: ");
        int yearsOfService = input.nextInt();

        // Calculate the bonus only when service is more than five years.
        double bonus = 0.0;
        if (yearsOfService > 5) {
            bonus = salary * 0.05;
        }

        // Display the bonus amount.
        System.out.println("Bonus amount = " + bonus);
        input.close();
    }
}
