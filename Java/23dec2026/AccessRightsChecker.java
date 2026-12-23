import java.util.Scanner;

public class AccessRightsChecker {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter permission code (0-7): ");
        int code = scanner.nextInt();

        final int VIEW = 1;
        final int EDIT = 2;
        final int DELETE = 4;

        boolean canView = (code & VIEW) != 0;
        boolean canEdit = (code & EDIT) != 0;
        boolean canDelete = (code & DELETE) != 0;

        System.out.printf("Code %d -> View: %s | Edit: %s | Delete: %s%n",
                code,
                canView ? "Yes" : "No",
                canEdit ? "Yes" : "No",
                canDelete ? "Yes" : "No");

        scanner.close();
    }
}