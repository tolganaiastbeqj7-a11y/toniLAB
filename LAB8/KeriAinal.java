public class KeriAinal {
        public static String reverseString(String text) {
            StringBuilder reversed = new StringBuilder(text.length());
            for (int i = text.length() - 1; i >= 0; i--) {
                reversed.append(text.charAt(i));
            }
            return reversed.toString();
        }
        public static void main(String[] args) {
            String original = "Привет мир";
            String reversed = reverseString(original);
            System.out.println("Бастапқы: " + original);
            System.out.println("Кері: " + reversed);
        }
    }

