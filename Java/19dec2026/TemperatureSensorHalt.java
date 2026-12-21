public class TemperatureSensorHalt {
    public static void main(String[] args) {
        int[] readings = {4, -15, 6, 9, 7, 11};
        boolean spikeFound = false;

        for (int i = 0; i < readings.length; i++) {
            int temp = readings[i];
            if (temp < -10) {
                System.out.println("Skipped Glitch : " + temp + " C");
                continue;
            }
            if (temp > 8) {
                System.out.println("Danger Spike Halted at Reading #" + (i + 1) + " (" + temp + " C)");
                spikeFound = true;
                break;
            }
        }

        if (!spikeFound) {
            System.out.println("All Safe");
        }
    }
}
