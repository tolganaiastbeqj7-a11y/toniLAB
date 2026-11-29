import java.util.Scanner;

public class FackFor {
    public static long FactorialFor(int n) {
        long result = 1L;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("San engiziniz (0..20): ");
        int n = scanner.nextInt();
        if (n<0) {
            System.out.println("Teris sannyn Factorialy eseptelmeidi. ");
        } else {
            System.out.println(n + "! (for arqyly) = " + FactorialFor(n));
        }
        scanner.close();
    }
}
