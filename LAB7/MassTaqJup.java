import java.util.Arrays;
public class MassTaqJup {
    public static void main(String[] args) {
        double[] bastapkyMassiv = {2.5, 4.0, 6.25, 8.5, 10.75, 12.0, 14.5, 16.2};
        int jupKolemi = (bastapkyMassiv.length + 1) / 2;
        int takKolemi = bastapkyMassiv.length / 2;
        double[] jupIndekster = new double[jupKolemi];
        double[] takIndekster = new double[takKolemi];
        int jupIdx = 0;
        int takIdx = 0;
        for (int i = 0; i < bastapkyMassiv.length; i++) {
            if (i % 2 == 0) {
                jupIndekster[jupIdx] = bastapkyMassiv[i];
                jupIdx++;
            } else {
                takIndekster[takIdx] = bastapkyMassiv[i];
                takIdx++;
            }
        }
        System.out.println("Бастапқы массив: " + Arrays.toString(bastapkyMassiv));
        System.out.println("Жұп индекстегі элементтер: " + Arrays.toString(jupIndekster));
        System.out.println("Тақ индекстегі элементтер: " + Arrays.toString(takIndekster));
    }
}

