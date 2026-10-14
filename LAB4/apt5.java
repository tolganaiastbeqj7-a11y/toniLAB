public class apt5 {

    // Баллға байланысты сыйақы/ұсыныс беретін әдіс
    public static void printStudentReward(int score) {
        if (score >= 0 && score <= 50) {
            System.out.println("Балл: " + score + " -> Отчислить (Оқудан шығару)");
        } else if (score >= 51 && score <= 75) {
            System.out.println("Балл: " + score + " -> Поздравить (Құттықтау)");
        } else if (score >= 76 && score <= 90) {
            System.out.println("Балл: " + score + " -> Вручить грамоту (Грамота тапсыру)");
        } else if (score >= 91 && score <= 100) {
            System.out.println("Балл: " + score + " -> Подарить кубик Рубика (Рубик кубигін сыйлау)");
        } else {
            System.out.println("Қате балл енгізілді! (0 мен 100 аралығында болуы тиіс)");
        }
    }

    public static void main(String[] args) {
        // Мысал ретінде әртүрлі баллдарды тексеріп көру
        printStudentReward(45);
        printStudentReward(85);
        printStudentReward(95);
    }
}