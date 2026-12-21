public class StudentSubjectMarks {
    public static void main(String[] args) {
        int[][] marks = {
            {80, 70, 90},
            {60, 80, 70},
            {100, 90, 80}
        };

        int students = marks.length;
        int subjects = marks[0].length;

        for (int i = 0; i < students; i++) {
            int rowSum = 0;
            for (int j = 0; j < subjects; j++) {
                rowSum += marks[i][j];
            }
            double rowAvg = (double) rowSum / subjects;
            System.out.printf("Student %d Avg: %.2f", i + 1, rowAvg);
            if (i < students - 1) {
                System.out.print(" | ");
            }
        }
        System.out.println();

        for (int j = 0; j < subjects; j++) {
            int colSum = 0;
            for (int i = 0; i < students; i++) {
                colSum += marks[i][j];
            }
            double colAvg = (double) colSum / students;
            System.out.printf("Subject %d Avg: %.2f", j + 1, colAvg);
            if (j < subjects - 1) {
                System.out.print(" | ");
            }
        }
        System.out.println();
    }
}
