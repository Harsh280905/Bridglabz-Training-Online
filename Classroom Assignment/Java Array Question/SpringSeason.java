// Checks whether a date falls within the spring season (March 20 to June 20).
public class SpringSeason {
    public static void main(String[] args) {
        // Read month and day from command-line arguments.
        if (args.length < 2) {
            System.out.println("Usage: java SpringSeason <month> <day>");
            return;
        }

        // Convert command-line values to integers.
        int month = Integer.parseInt(args[0]);
        int day = Integer.parseInt(args[1]);

        // Check the inclusive spring-season date range.
        boolean isSpringSeason =
                (month == 3 && day >= 20 && day <= 31)
                || (month == 4 && day >= 1 && day <= 30)
                || (month == 5 && day >= 1 && day <= 31)
                || (month == 6 && day >= 1 && day <= 20);

        // Display the result.
        if (isSpringSeason) {
            System.out.println("Its a Spring Season");
        } else {
            System.out.println("Not a Spring Season");
        }
    }
}
