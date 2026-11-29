public class SozQos {
        public static int sumNumbersInString(String text) {
            int totalSum = 0;
            StringBuilder currentNumber = new StringBuilder();
            for (int i = 0; i < text.length(); i++) {
                char ch = text.charAt(i);
                if (Character.isDigit(ch)) {
                    currentNumber.append(ch);
                } else {
                    if (currentNumber.length() > 0) {
                        totalSum += Integer.parseInt(currentNumber.toString());
                        currentNumber.setLength(0);
                    }
                }
            }
            if (currentNumber.length() > 0) {
                totalSum += Integer.parseInt(currentNumber.toString());
            }
            return totalSum;
        }
        public static void main(String[] args) {
            String text = "В комнате было 12 столов, 4 стула и 25 книг";
            int sum = sumNumbersInString(text);
            System.out.println("Мәтін: " + text);
            System.out.println("Сандар қосындысы: " + sum);
        }
    }

