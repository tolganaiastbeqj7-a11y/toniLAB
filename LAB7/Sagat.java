import static java.lang.System.out;

public class Sagat {

    public static void main(String[] args) {
        sandWatches();
    }

    public static void sandWatches() {
        int[][] matrix = new int[10][10];

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                boolean isHourglass = (i <= j && j <= 9 - i) || (i >= j && j >= 9 - i);
                matrix[i][j] = isHourglass ? 0 : 1;
            }
        }

        printAll(matrix);
    }

    public static void printAll(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                out.print(matrix[i][j] + " ");
            }
            out.println();
        }
    }
}
