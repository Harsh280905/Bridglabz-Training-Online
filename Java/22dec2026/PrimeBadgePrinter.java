import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PrimeBadgePrinter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter start of range: ");
        int start = sc.nextInt();
        System.out.print("Enter end of range: ");
        int end = sc.nextInt();

        List<Integer> primes = new ArrayList<>();

        for (int num = start; num <= end; num++) {
            if (num < 2) {
                continue;
            }
            boolean isPrime = true;
            for (int divisor = 2; divisor * divisor <= num; divisor++) {
                if (num % divisor == 0) {
                    isPrime = false;
                    break; // Early divisor exit
                }
            }
            if (isPrime) {
                primes.add(num);
            }
        }

        System.out.println("Primes (" + start + "-" + end + "): " + primes + " | Count: " + primes.size());
        sc.close();
    }
}
