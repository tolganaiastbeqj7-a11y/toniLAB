import java.util.ArrayList;
import java.util.List;
public class TizimQosu {
        public static void main(String[] args) {
            List<String> groupA = new ArrayList<>(List.of("Аружан", "Әлихан", "Диана"));
            List<String> groupB = new ArrayList<>(List.of("Ерлан", "Зарина", "Нұрсұлтан"));
            List<String> merged = new ArrayList<>(groupA);
            merged.addAll(groupB);
            System.out.println("1-тізім: " + groupA);
            System.out.println("2-тізім: " + groupB);
            System.out.println("Біріктірілген тізім: " + merged);
        }
    }

