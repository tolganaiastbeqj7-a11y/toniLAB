 import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

    public class NotQaiFam {

        public static void main(String[] args) {
            List<String> secondNames = new ArrayList<>(Arrays.asList(
                    "Смирнов", "Иванов", "Ахметов", "Иванов", "Ким", "Ахметов", "Серіков"
            ));

            Set<String> set = new LinkedHashSet<>(secondNames);
            List<String> uniqueNames = new ArrayList<>(set);

            System.out.println("Бастапқы тізім: " + secondNames);
            System.out.println("Бірегей тізім (uniqueNames): " + uniqueNames);
        }
    }

