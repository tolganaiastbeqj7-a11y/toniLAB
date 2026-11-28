import java.util.Random;

public class Lab523 {
    public static void m1(boolean b) {
        System.out.println("m1 (void adisi qabyldagan man: " + b);
    }

    public static void Boolvoid() {
        Random random = new Random();
        boolean randomVal = random.nextBoolean();
        m1(randomVal);
    }

    public static void main(String[] args) {
        Boolvoid();
    }
}
