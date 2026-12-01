 import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static java.lang.System.out;

    public class SurUshTasil {

        public static void main(String[] args) {
            List<String> secondNames = new ArrayList<>(Arrays.asList(
                    "Смирнов", "Иванов", "Ахметов", "Иванов", "Ким", "Оспанов", "Иванов"
            ));

            Collections.sort(secondNames);

            out.println("а) Обычный цикл for():");
            for (int i = 0; i < secondNames.size(); i++) {
                out.println("  [" + i + "] " + secondNames.get(i));
            }

            out.println("б) Цикл foreach:");
            for (String name : secondNames) {
                out.println("  " + name);
            }

            out.println("в) Упрощённый вариант secondNames.forEach(out::println):");
            secondNames.forEach(out::println);
        }
    }

