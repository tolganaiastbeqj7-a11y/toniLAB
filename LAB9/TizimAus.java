import java.util.ArrayList;
import java.util.List;
public class TizimAus {
        public static void main(String[] args) {
            List<Integer> numbers = new ArrayList<>();
            for (int i = 0; i <= 10; i++) {
                numbers.add(i);
            }
            System.out.println("Бастапқы тізім: " + numbers);
            int indexOfSeven = numbers.indexOf(7);
            if (indexOfSeven != -1) {
                numbers.set(indexOfSeven, 42);
            }
            System.out.println("7 саны 42-ге ауыстырылғаннан кейін: " + numbers);
        }
    }

