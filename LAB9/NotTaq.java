import java.util.ArrayList;
import java.util.List;
public class NotTaq {
        public static void main(String[] args) {
            List<String> students = new ArrayList<>(
                    List.of("Аружан", "Әлихан", "Диана", "Темірлан", "Мәдина", "Санжар")
            );
            System.out.println("Бастапқы тізім: " + students);
            for (int i = students.size() - 1; i >= 0; i--) {
                if (i % 2 != 0) {
                    students.remove(i);
                }
            }
            System.out.println("Тақ индексті элементтер өшірілгеннен кейін: " + students);
        }
    }

