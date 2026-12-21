public class ElectricityAudit {
    public static void main(String[] args) {
        int[] units = {180, 220, 195, 310, 275, 200};
        int sum = 0;
        int peakMonth = 1;
        int peakUnits = units[0];

        for (int i = 0; i < units.length; i++) {
            sum += units[i];
            if (units[i] > peakUnits) {
                peakUnits = units[i];
                peakMonth = i + 1;
            }
        }

        double average = (double) sum / units.length;
        int aboveAverageCount = 0;

        for (int unit : units) {
            if (unit > average) {
                aboveAverageCount++;
            }
        }

        System.out.printf("6-Month Average   : %.2f units%n", average);
        System.out.printf("Peak Month        : Month %d (%d units)%n", peakMonth, peakUnits);
        System.out.printf("Above-Average Mos : %d%n", aboveAverageCount);
    }
}
