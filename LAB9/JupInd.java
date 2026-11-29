import java.util.ArrayList;
import java.util.List;
public class JupInd {
        public static void main(String[] args) {
            List<String> students = new ArrayList<>(
                    List.of("Аружан", "Әлихан", "Диана", "Темірлан", "Мәдина", "Санжар")
            );
            System.out.println("Жұп индексті элементтер (0, 2, 4...):");
            for (int i = 0; i < students.size(); i += 2) {
                System.out.println("Индекс " + i + ": " + students.get(i));
            }
        }
    }

