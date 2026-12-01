 import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

    public class ElTabu {

        public static void main(String[] args) {
            List<String> secondNames = new ArrayList<>(Arrays.asList(
                    "Смирнов", "Иванов", "Ахметов", "Иванов", "Ким", "Иванов", "Серіков"
            ));

            int count = 0;
            for (String name : secondNames) {
                if ("Иванов".equals(name)) {
                    count++;
                }
            }

            System.out.println("Тізім: " + secondNames);
            System.out.println("«Иванов» саны: " + count);
        }
    }

