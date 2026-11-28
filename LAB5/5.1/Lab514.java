public class Lab514 {
    public static char[] generatechar() {
        String text = "Hello, World!";
        return text.toCharArray();
    }

    public static void main(String[] args) {
        char[] chars = generatechar();
        System.out.println("Символдар массиві: ");
        for (char c : chars) {
            System.out.print(c+ " ");
        }
    }
}
