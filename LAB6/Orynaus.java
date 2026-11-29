import java.util.Arrays;
public class Orynaus {
    public static void Orynaus(int[] massiv) {
        int Uzyndyq = massiv.length;

        for (int i = 0; i < Uzyndyq - 1; i++) {
            boolean auystyryldy = false;

            for (int j = 0; j < Uzyndyq - 1 -i; j++) {
                if (massiv[j] > massiv[j+1]) {
                    int uaqytsha = massiv[j];
                    massiv[j] = massiv[j + 1];
                    massiv[j+1] = uaqytsha;
                    auystyryldy = true;
                }
            }
            if (!auystyryldy) {
                break;
            }
        }
    }
    public static void main(String[] args) {
        int[] sandar = {64, 34, 25, 12, 22, 11, 90};

        System.out.println("Bastapqy massiv: " + Arrays.toString(sandar));
        Orynaus(sandar);
        System.out.println("Suryptalgan massiv: " + Arrays.toString(sandar));
    }
}
