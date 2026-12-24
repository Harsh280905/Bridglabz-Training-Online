
public class Spiral {

    public static void main(String[] args) {

        int[][] arr = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        boolean[][] visited = new boolean[3][3];

        int i = 0, j = 0;

        System.out.print("Spiral Order: ");

        for (int count = 0; count < 9; count++) {

            System.out.print(arr[i][j] + " ");
            visited[i][j] = true;

            if (i == 0 && j < 2 && !visited[i][j + 1]) {
                j++;
            }
            else if (j == 2 && i < 2 && !visited[i + 1][j]) {
                i++;
            }
            else if (i == 2 && j > 0 && !visited[i][j - 1]) {
                j--;
            }
            else if (j == 0 && i > 0 && !visited[i - 1][j]) {
                i--;
            }
            else if (!visited[1][1]) {
                i = 1;
                j = 1;
            }
        }
    }
}
