import java.util.Random;

public class Lab521 {
    public static char Randomchar() {
        Random random = new Random();
        char randomChar = (char) ('A' + random.nextInt(26));
        return randomChar;
    }

    public static void main(String[] args) {
        char ch = Randomchar();
        System.out.println("Qurylgan arip: " + ch);
    }
}
