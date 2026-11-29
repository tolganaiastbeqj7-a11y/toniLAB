public class KezInd {
        public static int findNthIndex(String text, String target, int n) {
            int index = -1;
            int fromIndex = 0;
            for (int count = 0; count < n; count++) {
                index = text.indexOf(target, fromIndex);
                if (index == -1) {
                    return -1;
                }
                fromIndex = index + 1;
            }
            return index;
        }
        public static void main(String[] args) {
            String text = "IT-куб преобразуется в IT-инкубатор";
            int secondA = findNthIndex(text, "а", 2);
            int secondIT = findNthIndex(text, "IT", 2);
            System.out.println("Жол: " + text);
            System.out.println("«а» әрпінің 2-кездесу индексі: " + secondA);
            System.out.println("«IT» жолының 2-кездесу индексі: " + secondIT);
        }
    }

