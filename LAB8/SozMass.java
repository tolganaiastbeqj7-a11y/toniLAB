import java.util.Arrays;
public class SozMass {
        public static String[] splitBySpace(String sentence) {
            return sentence.split(" ");
        }
        public static void main(String[] args) {
            String sentence = "По вечерам все музыканты города собирались на набережной";
            String[] words = splitBySpace(sentence);
            System.out.println("Сөздер саны: " + words.length);
            System.out.println("Массив түрінде: " + Arrays.toString(words));
            for (int i = 0; i < words.length; i++) {
                System.out.println((i + 1) + "-сөз: " + words[i]);
            }
        }
    }

