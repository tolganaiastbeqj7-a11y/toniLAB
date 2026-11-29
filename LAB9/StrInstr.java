import java.util.ArrayList;
import java.util.List;
public class StrInstr {
        public static void main(String[] args) {
            ArrayList<ArrayList<String>> matrixList = new ArrayList<>();
            ArrayList<String> row1 = new ArrayList<>(List.of("Алма", "Алмұрт"));
            ArrayList<String> row2 = new ArrayList<>(List.of("Сәбіз", "Картоп", "Қызанақ"));
            ArrayList<String> row3 = new ArrayList<>(List.of("Нан"));
            matrixList.add(row1);
            matrixList.add(row2);
            matrixList.add(row3);
            matrixList.get(0).add("Банан");
            for (int i = 0; i < matrixList.size(); i++) {
                System.out.println(i + "-ішкі тізім: " + matrixList.get(i));
            }
        }
    }

