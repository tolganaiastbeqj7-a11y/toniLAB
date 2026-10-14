import java.util.ArrayList;
import java.util.Scanner;
import static java.lang.System.out;

public class TestScanner7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> tizim = new ArrayList<>();

        out.println("Мәндерді енгізіңіз (Шығу үшін 'Q' басыңыз):");

        while (true) {
            String engizgenMani = sc.next();

            if (engizgenMani.equalsIgnoreCase("Q")) {
                out.println("Бағдарлама аяқталды.");
                break;
            }

            // Дәл сол мәннің тізімде неше рет кездесетінін санау
            int қайталауСаны = 0;
            for (String element : tizim) {
                if (element.equals(engizgenMani)) {
                    қайталауСаны++;
                }
            }

            // Егер қайталау саны 5-ке жетсе (немесе асып кетсе)
            if (қайталауСаны >= 5) {
                out.println("Пользователь не ведает, что творит");
                break; // Досрочное завершение
            }

            if (қайталауСаны > 0) {
                out.println("Ескерту: Бұл мәнді қайта енгіздіңіз! (Қайталау саны: " + (қайталауСаны + 1) + ")");
            }

            tizim.add(engizgenMani);
        }
    }
}