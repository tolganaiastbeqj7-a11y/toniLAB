public class IndTaqJup {
        public static String combineStrings(String oddIndexed, String evenIndexed) {
            StringBuilder restored = new StringBuilder();
            int maxLen = Math.max(oddIndexed.length(), evenIndexed.length());
            for (int i = 0; i < maxLen; i++) {
                if (i < evenIndexed.length()) {
                    restored.append(evenIndexed.charAt(i));
                }
                if (i < oddIndexed.length()) {
                    restored.append(oddIndexed.charAt(i));
                }
            }
            return restored.toString();
        }
        public static void main(String[] args) {
            String source = "Добрый день!";
            StringBuilder odd = new StringBuilder();
            StringBuilder even = new StringBuilder();
            for (int i = 0; i < source.length(); i++) {
                if (i % 2 == 0) {
                    even.append(source.charAt(i));
                } else {
                    odd.append(source.charAt(i));
                }
            }
            String oddStr = odd.toString();
            String evenStr = even.toString();
            String restoredStr = combineStrings(oddStr, evenStr);
            System.out.println("Бастапқы жол: " + source);
            System.out.println("Тақ индекстер (1-жол): \"" + oddStr + "\"");
            System.out.println("Жұп индекстер (2-жол): \"" + evenStr + "\"");
            System.out.println("Қайта біріктірілген жол: \"" + restoredStr + "\"");
        }
    }

