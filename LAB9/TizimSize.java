import java.util.ArrayList;
import java.util.List;
public class TizimSize {
        public static void main(String[] args) {
            List<String> students = new ArrayList<>(
                    List.of("Аружан", "Әлихан", "Диана", "Темірлан", "Мәдина")
            );
            System.out.println("Тізім: " + students);
            System.out.println("Тізімнің өлшемі (size): " + students.size());
        }
    }

