import java.util.Random;

public class Lab522 {
    public static boolean genBooleanRandom() {

        Random random = new Random();
        return random.nextBoolean();
    }

    public static void main(String[] rgs) {
        boolean flag = genBooleanRandom();
        System.out.println("Kezdeisoq boolean mani: " + flag);
    }
}
