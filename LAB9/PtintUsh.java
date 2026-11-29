import java.util.ArrayList;
import java.util.List;
import static java.lang.System.out;
public class PtintUsh {
        public static void main(String[] args) {
            List<String> students = new ArrayList<>(List.of("Аружан", "Әлихан", "Диана", "Темірлан"));
            out.println("1) Қарапайым for():");
            for (int i = 0; i < students.size(); i++) {
                out.println("  [" + i + "] " + students.get(i));
            }
            out.println("2) foreach:");
            for (String student : students) {
                out.println("  " + student);
            }
            out.println("3) out.println():");
            out.println("  " + students);
        }
    }

