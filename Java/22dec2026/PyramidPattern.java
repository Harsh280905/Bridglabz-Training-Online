import java.util.Scanner;

public class PyramidPattern {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter pyramid height: ");
            if (!sc.hasNextInt()) {
                System.out.println("Please enter a valid integer.");
                return;
            }

            int height = sc.nextInt();
            if (height <= 0) {
                System.out.println("Height must be greater than 0.");
                return;
            }

            for (int r = 1; r <= height; r++) {
                // Leading spaces: (height - r)
                for (int s = 0; s < height - r; s++) {
                    System.out.print(" ");
                }
                // Stars: (2 * r - 1)
                for (int star = 0; star < 2 * r - 1; star++) {
                    System.out.print("*");
                }
                System.out.println();
            }
        }
    }
}