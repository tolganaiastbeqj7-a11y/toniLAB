import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
public class NotQAiMan {
        public static void main(String[] args) {
            List<String> items = new ArrayList<>(List.of(
                    "Java", "Python", "Java", "C++", "SQL",
                    "Python", "HTML", "Java", "Git", "SQL"
            ));
            System.out.println("Бастапқы тізім (өлшемі " + items.size() + "): " + items);
            Set<String> uniqueSet = new LinkedHashSet<>(items);
            List<String> uniqueList = new ArrayList<>(uniqueSet);
            System.out.println("Қайталаусыз тізім: " + uniqueList);
        }
    }

