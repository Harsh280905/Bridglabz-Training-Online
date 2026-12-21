import java.util.Scanner;

public class ClockAngleCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Hour (0-23): ");
        int hour = scanner.nextInt();

        System.out.print("Enter Minute (0-59): ");
        int minute = scanner.nextInt();


        double hourAngle = (hour % 12) * 30.0 + minute * 0.5;
        double minuteAngle = minute * 6.0;

        double diff = Math.abs(hourAngle - minuteAngle);
        double smallerAngle = (diff > 180.0) ? 360.0 - diff : diff;

        int displayHour = hour % 12 == 0 ? 12 : hour % 12;
        System.out.printf("Smaller Hand Angle at %d:%02d -> %.1f degrees%n",
                displayHour, minute, smallerAngle);

        scanner.close();
    }
}