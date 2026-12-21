import java.util.Scanner;

public class ThermometerConverter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Measured Temperature (C): ");
        double celsius = scanner.nextDouble();

        double fahrenheit = (celsius * 9.0 / 5.0) + 32.0;
        String status = (celsius >= 37.5) ? "Fever Alert" : "Normal Reading";

        System.out.printf("Celsius   : %.2f C%n", celsius);
        System.out.printf("Fahrenheit: %.2f F%n", fahrenheit);
        System.out.println("Status    : " + status);

        scanner.close();
    }
}