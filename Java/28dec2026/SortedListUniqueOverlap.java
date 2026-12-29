import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SortedListUniqueOverlap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of Shelf A: ");
        int n1 = sc.nextInt();
        int[] shelfA = new int[n1];
        System.out.println("Enter sorted elements of Shelf A:");
        for (int i = 0; i < n1; i++) {
            shelfA[i] = sc.nextInt();
        }

        System.out.print("Enter size of Shelf B: ");
        int n2 = sc.nextInt();
        int[] shelfB = new int[n2];
        System.out.println("Enter sorted elements of Shelf B:");
        for (int i = 0; i < n2; i++) {
            shelfB[i] = sc.nextInt();
        }

        List<Integer> shared = new ArrayList<>();
        int i = 0, j = 0;

        while (i < n1 && j < n2) {
            if (shelfA[i] == shelfB[j]) {
                if (shared.isEmpty() || shared.get(shared.size() - 1) != shelfA[i]) {
                    shared.add(shelfA[i]);
                }
                i++;
                j++;
            } else if (shelfA[i] < shelfB[j]) {
                i++;
            } else {
                j++;
            }
        }

        System.out.println("Unique Shared Codes: " + shared);
        sc.close();
    }
}
