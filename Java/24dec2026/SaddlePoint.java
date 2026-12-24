public class SaddlePoint {
    public static void main(String[] args) {

        int[][] arr = {
                {3, 7, 8},
                {9, 11, 13},
                {15, 16, 17}
        };

        int rows = 3;
        int cols = 3;
        boolean found = false;

        for (int i = 0; i < rows; i++) {


            int min = arr[i][0];
            int colIndex = 0;

            for (int j = 1; j < cols; j++) {
                if (arr[i][j] < min) {
                    min = arr[i][j];
                    colIndex = j;
                }
            }


            int max = min;

            for (int k = 0; k < rows; k++) {
                if (arr[k][colIndex] > max) {
                    max = arr[k][colIndex];
                }
            }


            if (min == max) {
                System.out.println("Saddle Point: " + min
                        + " at (Row " + (i + 1)
                        + ", Col " + (colIndex + 1) + ")");

                found = true;
            }
        }

        if (!found) {
            System.out.println("No Saddle Point Found");
        }
    }
}