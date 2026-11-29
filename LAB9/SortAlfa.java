import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public class SortAlfa {
        public static void sortStrings(List<String> list) {
            Collections.sort(list);
        }
        public static void main(String[] args) {
            List<String> names = new ArrayList<>(
                    List.of("Темірлан", "Аружан", "Санжар", "Диана", "Әлихан")
            );
            System.out.println("Сұрыптауға дейін: " + names);
            sortStrings(names);
            System.out.println("Сұрыптаудан кейін: " + names);
        }
    }

