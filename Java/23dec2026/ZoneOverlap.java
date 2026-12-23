import java.util.Scanner;

public class ZoneOverlap {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Zone 1 bottom-left (x1 y1) and top-right (x2 y2): ");
        double x1 = scanner.nextDouble();
        double y1 = scanner.nextDouble();
        double x2 = scanner.nextDouble();
        double y2 = scanner.nextDouble();

        System.out.print("Enter Zone 2 bottom-left (x3 y3) and top-right (x4 y4): ");
        double x3 = scanner.nextDouble();
        double y3 = scanner.nextDouble();
        double x4 = scanner.nextDouble();
        double y4 = scanner.nextDouble();

        double overlapWidth = Math.min(x2, x4) - Math.max(x1, x3);
        double overlapHeight = Math.min(y2, y4) - Math.max(y1, y3);

        if (overlapWidth > 0.0 && overlapHeight > 0.0) {
            double area = overlapWidth * overlapHeight;
            System.out.printf("Zones Overlap: Yes | Overlap Area: %.0f sq.m%n", area);
        } else {
            System.out.println("Zones Overlap: No | Overlap Area: 0 sq.m");
        }

        scanner.close();
    }
}