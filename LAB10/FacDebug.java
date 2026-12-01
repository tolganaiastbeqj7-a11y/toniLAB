public class FacDebug {
        public static void main(String[] args) {
            int number = 10;
            long result = 1; // Көбейтудің бейтарап элементі — 1

            for (int i = 1; i <= number; i++) { // 0-ден емес, 1-ден бастап number-ге дейін
                result = result * i;
            }
            System.out.println(number + "! = " + result);
        }
    }

