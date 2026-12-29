import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PrimeFactorization {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a positive whole number: ");
        int n = sc.nextInt();

        if (n <= 1) {
            System.out.println("Prime Factors of " + n + ": []");
            sc.close();
            return;
        }

        List<Integer> factors = new ArrayList<>();
        int remaining = n;

        // Divide out repeated factors starting from 2 up to sqrt(remaining)
        for (int d = 2; d * d <= remaining; d++) {
            while (remaining % d == 0) {
                factors.add(d);
                remaining /= d;
            }
        }

        // Leftover prime factor if any
        if (remaining > 1) {
            factors.add(remaining);
        }

        System.out.println("Prime Factors of " + n + ": " + factors);
        sc.close();
    }
}
