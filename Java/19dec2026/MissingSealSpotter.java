public class MissingSealSpotter {
    public static void main(String[] args) {
        int[] seals = {1, 2, 4, 5, 6};
        int n = seals.length + 1;
        int expectedSum = n * (n + 1) / 2;
        int actualSum = 0;

        for (int seal : seals) {
            actualSum += seal;
        }

        int missingSeal = expectedSum - actualSum;
        System.out.println("Missing Seal Number: " + missingSeal);
    }
}
