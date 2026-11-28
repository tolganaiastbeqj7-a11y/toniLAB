import java.util.Random;

public class Lab524 {
    public static int m1(boolean b) {
        System.out.println("m1 (int) adisi qabyldagan boolean mani: " + b);
        return b ? 1 : 0;
    }

    public static void BooleanInt() {
        Random random = new Random();
        boolean randomVal = random.nextBoolean();

        int result = m1(randomVal);
        System.out.println("m1 adisinen qaitqan int natizhesi: " + result);
    }

    public static void main(String[] args) {
        BooleanInt();
    }

}
