import java.util.Scanner;
public class FackWhile {
    public static long factorialWhile(int n) {
        long result = 1L;
        int i = 2;
        while (i <= n) {
            result *= i;
            i++;
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("San engiziniz (0 . . 20): ");
        int n = scanner.nextInt();
        if (n < 0) {
            System.out.println("Teris sannyn factorialy eseptelmeidi. ");
        } else {
            System.out.println(n + "! (While arqyly) = " + factorialWhile(n) );
        }
        scanner.close();
    }
}
