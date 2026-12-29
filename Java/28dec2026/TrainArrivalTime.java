import java.util.Scanner;

public class TrainArrivalTime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter departure hour (0-23): ");
        int hour = sc.nextInt();
        System.out.print("Enter departure minute (0-59): ");
        int minute = sc.nextInt();
        System.out.print("Enter travel duration (minutes): ");
        int duration = sc.nextInt();

        int totalMinutes = (hour * 60 + minute) + duration;
        int daysAhead = totalMinutes / 1440;
        int remainingMinutes = totalMinutes % 1440;

        int arrivalHour = remainingMinutes / 60;
        int arrivalMinute = remainingMinutes % 60;

        if (daysAhead > 0) {
            System.out.printf("Arrival Time: %02d:%02d (+%d day%s)%n",
                    arrivalHour, arrivalMinute, daysAhead, daysAhead == 1 ? "" : "s");
        } else {
            System.out.printf("Arrival Time: %02d:%02d (Same day)%n", arrivalHour, arrivalMinute);
        }

        sc.close();
    }
}
