import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public class NotHalf {

        public static void main(String[] args) {
            List<Integer> numbers = new ArrayList<>(
                    List.of(25, 4, 88, 12, 3, 67, 19, 45, 1, 53, 9, 31)
            );
            System.out.println("Бастапқы тізім (өлшемі " + numbers.size() + "): " + numbers);
            int removeCount = numbers.size() / 2;
            List<Integer> sortedCopy = new ArrayList<>(numbers);
            Collections.sort(sortedCopy);

            List<Integer> smallestToRemove = new ArrayList<>(sortedCopy.subList(0, removeCount));
            for (Integer value : smallestToRemove) {
                numbers.remove(value);
            }
            System.out.println("Өшірілген ең кіші " + removeCount + " элемент: " + smallestToRemove);
            System.out.println("Қалған тізім: " + numbers);
        }
    }

