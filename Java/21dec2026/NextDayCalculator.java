import java.util.Scanner;

public class NextDayCalculator {

    public static boolean isLeapYear(int year) {
        return (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);
    }

    public static int daysInMonth(int month, int year) {
        switch (month) {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                return 31;
            case 4: case 6: case 9: case 11:
                return 30;
            case 2:
                return isLeapYear(year) ? 29 : 28;
            default:
                return -1;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Day (1-31): ");
        int day = scanner.nextInt();

        System.out.print("Enter Month (1-12): ");
        int month = scanner.nextInt();

        System.out.print("Enter Year: ");
        int year = scanner.nextInt();

        int maxDays = daysInMonth(month, year);
        if (maxDays == -1 || day < 1 || day > maxDays) {
            System.out.println("Invalid date.");
            scanner.close();
            return;
        }

        int nextDay, nextMonth, nextYear;

        if (day < maxDays) {
            nextDay = day + 1;
            nextMonth = month;
            nextYear = year;
        } else if (month == 12) {
            nextDay = 1;
            nextMonth = 1;
            nextYear = year + 1;
        } else {
            nextDay = 1;
            nextMonth = month + 1;
            nextYear = year;
        }

        System.out.printf("Next Date: %02d-%02d-%04d%n", nextDay, nextMonth, nextYear);
        scanner.close();
    }
}