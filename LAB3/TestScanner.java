import java.util.Scanner;
import static java.lang.System.*;

    public class TestScanner {
        public static void main(String[] args) { Scanner sc = new Scanner(System.in); out.println("Введите ваше имя и возраст:"); String name = sc.next();
            int age = sc.nextInt();
            out.println("Привет, "+name+". Вам "+age+" лет.");
        }
}
