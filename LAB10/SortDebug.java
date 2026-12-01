import static java.lang.System.out;
public class SortDebug {
        public static void main(String[] args) {
            int[] numbers = {41, 5, 5, 5, 2, 7};
            boolean isSorted = false;
            int stakan;
            while (!isSorted) {
                isSorted = true;
                for (int i = 0; i < numbers.length - 1; i++) {
                    // Тең элементтерде орын ауыстырмау үшін қатаң '>' қолданамыз
                    if (numbers[i] > numbers[i + 1]) {
                        isSorted = false;
                        stakan = numbers[i];
                        numbers[i] = numbers[i + 1];
                        numbers[i + 1] = stakan;
                    }
                }
                out.println("while ...?");
            }
            out.println("Сұрыпталған массив:");
            for (int number : numbers) {
                out.println(number);
            }
        }
    }

