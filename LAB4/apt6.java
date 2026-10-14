import java.util.Locale;
import java.util.Scanner;

public class apt6 {

    // 1-әдіс: Дене салмағының индексін (BMI) есептеу
    public static double calculateBMI(double weight, double height) {
        return weight / (height * height);
    }

    // 2-әдіс: Есептелген индекске қарай ұсыныс шығару
    public static void printRecommendation(double bmi) {
        if (bmi < 18.5) {
            System.out.println("Нәтиже: Салмақ жеткіліксіз.");
        } else if (bmi >= 18.5 && bmi < 25) {
            System.out.println("Нәтиже: Салмағыңыз қалыпты жағдайда.");
        } else {
            System.out.println("Нәтиже: Артық салмақ бар.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Салмағыңызды кг енгізіңіз (мысалы, 70): ");
        double weight = sc.nextDouble();

        System.out.print("Бойыңызды метрмен енгізіңіз (мысалы, 1.75): ");
        double height = sc.nextDouble();

        // Есептеу әдісін шақыру
        double bmi = calculateBMI(weight, height);
        System.out.printf("Сіздің ДСИ (BMI): %.2f\n", bmi);

        // Ұсыныс шығару әдісін шақыру
        printRecommendation(bmi);
    }
}
