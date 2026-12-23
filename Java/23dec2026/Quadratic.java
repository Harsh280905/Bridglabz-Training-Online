import java.util.Scanner;

public class Quadratic {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter coefficients a, b, c: ");
        double a = scanner.nextDouble();
        double b = scanner.nextDouble();
        double c = scanner.nextDouble();

        if (a == 0.0) {
            System.out.println("Not a quadratic equation (a must not be 0).");
            scanner.close();
            return;
        }

        double d = (b * b) - (4.0 * a * c);

        if (d > 0.0) {
            double sqrtD = Math.sqrt(d);
            double root1 = (-b + sqrtD) / (2.0 * a);
            double root2 = (-b - sqrtD) / (2.0 * a);
            System.out.printf("Discriminant: %.2f | Nature: Two Real Roots%n", d);
            System.out.printf("Root 1: %.2f | Root 2: %.2f%n", root1, root2);
        } else if (d == 0.0) {
            double root = -b / (2.0 * a);
            System.out.printf("Discriminant: %.2f | Nature: One Repeated Real Root%n", d);
            System.out.printf("Root: %.2f%n", root);
        } else {
            System.out.printf("Discriminant: %.2f | Nature: Complex (No Real Roots)%n", d);
        }

        scanner.close();
    }
}