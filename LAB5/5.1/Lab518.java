public class Lab518 {
    public static double[] calculatehousepara(double length, double width, double heigth){
        double area = length * width;
        double volume = area * heigth;
        return new double[]{area, volume};
    }

    public static void main(String[]args) {
        double[] param = calculatehousepara(10.5, 6.0, 3.2);
        System.out.println("Uidin audany: " + param[0] + param[1]);
    }
}
