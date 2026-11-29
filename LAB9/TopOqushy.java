import java.util.ArrayList;
import java.util.List;
public class TopOqushy { ;
        public static List<String> createStudentsList() {
            List<String> students = new ArrayList<>();
            students.add("Аружан");
            students.add("Әлихан");
            students.add("Диана");
            students.add("Темірлан");
            students.add("Мәдина");
            students.add("Санжар");
            return students;
        }
        public static void main(String[] args) {
            List<String> students = createStudentsList();
            System.out.println("Оқушылар тізімі: " + students);
        }
    }

