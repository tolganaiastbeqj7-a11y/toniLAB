public class NotProb {
        public static String removeSpaces(String text) {
            return text.replace(" ", "");
        }
        public static void main(String[] args) {
            String sentence = "На улице стоял рояль с нотами";
            String result = removeSpaces(sentence);
            System.out.println("Бастапқы жол: " + sentence);
            System.out.println("Бос орынсыз: " + result);
        }
    }
