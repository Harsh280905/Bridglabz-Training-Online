import java.util.Scanner;

public class ThermostatSelector {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter season (S for Summer, W for Winter): ");
        char season = Character.toUpperCase(scanner.next().charAt(0));

        System.out.print("Enter current room temperature (C): ");
        double temp = scanner.nextDouble();

        String seasonName;
        String mode;
        double targetTemp;

        if (season == 'S') {
            seasonName = "Summer";
            if (temp > 28.0) {
                mode = "High Cool";
                targetTemp = 24.0;
            } else if (temp >= 23.0) {
                mode = "Eco Cool";
                targetTemp = 25.0;
            } else {
                mode = "Fan Only";
                targetTemp = temp;
            }
        } else if (season == 'W') {
            seasonName = "Winter";
            if (temp < 16.0) {
                mode = "High Heat";
                targetTemp = 21.0;
            } else if (temp <= 22.0) {
                mode = "Eco Heat";
                targetTemp = 20.0;
            } else {
                mode = "Fan Only";
                targetTemp = temp;
            }
        } else {
            System.out.println("Invalid season. Use 'S' for Summer or 'W' for Winter.");
            scanner.close();
            return;
        }

        System.out.printf("Season: %s | Temp: %.0f C -> Mode: %s | Recommended Target: %.0f C%n",
                seasonName, temp, mode, targetTemp);

        scanner.close();
    }
}