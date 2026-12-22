import java.util.Scanner;

public class ArmstrongSpotter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("How many numbers to test? ");
        int count = sc.nextInt();
        int[] testNumbers = new int[count];

        System.out.println("Enter " + count + " numbers:");
        for (int i = 0; i < count; i++) {
            testNumbers[i] = sc.nextInt();
        }

        for (int num : testNumbers) {
            int temp = num;
            int cubeSum = 0;

            while (temp > 0) {
                int digit = temp % 10;
                cubeSum += digit * digit * digit;
                temp /= 10;
            }

            String verdict = (cubeSum == num) ? "Special Match" : "Regular";
            System.out.println(num + " -> " + verdict);
        }

        sc.close();
    }
}
