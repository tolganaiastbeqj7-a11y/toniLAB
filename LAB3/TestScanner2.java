import java.util.Scanner;
import static java.lang.System.*;

public class TestScanner2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        out.println("ведите ваше имя:");
        String name = sc.next();
        out.println("Введите ваш возраст:");
        int age = sc.nextInt();
        out.println("Привет, "+name+". Baм "+age+" лeт.");
    }
}
