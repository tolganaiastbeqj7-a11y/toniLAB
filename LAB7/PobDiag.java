import static java.lang.System.out;
public class PobDiag {
    public static void printAll(int[][] a) {
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                out.print(a[i][j] + " ");
            }
            out.println();
        }
    }
    public static void diagPoboch() {
        int n = 10;
        int[][] a = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i + j < n) {
                    a[i][j] = 0;
                } else {
                    a[i][j] = 1;
                }
            }
        }
        printAll(a);
    }
    public static void main(String[] args) {
        diagPoboch();
    }
}

