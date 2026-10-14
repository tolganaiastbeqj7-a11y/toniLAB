public class apt4 {
    // Ұсыныс беретін жеке әдіс
    public static void bio(double bmi) {
        if (bmi < 18.5) {
            System.out.println("Салмақ аз: Тамақтану рационын арттырып, калориясы жоғары тағамдарды көбірек жеуге кеңес беріледі.");
        } else if (bmi >= 18.5 && bmi < 25) {
            System.out.println("Қалыпты салмақ: Керемет! Осы қалыпты ұстап тұру үшін салауатты өмір салтын сақтаңыз.");
        } else if (bmi >= 25 && bmi < 30) {
            System.out.println("Артық салмақ: Физикалық белсенділікті арттырып, тамақтану тәртібіне назар аудару қажет.");
        } else {
            System.out.println("Салмақ шамадан тыс көп (Семіздік): Маманмен (дәрігермен немесе диетологпен) кеңесуге кеңес беріледі.");
        }
    }

    public static void main(String[] args) {
        // Мысал үшін BMI мәнін беру (немесе Scanner арқылы енгізуге болады)
        double bmiValue = 22.4;
        System.out.println("Сіздің ДСИ (BMI): " + bmiValue);
        bio(bmiValue);
    }
}
