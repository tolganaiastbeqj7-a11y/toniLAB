// 1. Алдымен Bicycle класын жасаймыз
class Bicycle {
    // Велосипедтің сипаттары (өрістері)
    int cadence = 0;
    int speed = 0;
    int gear = 1;

    // Жылдамдықты (педаль айналымын) өзгерту әдісі
    void changeCadence(int newValue) {
        cadence = newValue;
    }

    // Жылдамдықты арттыру әдісі
    void speedUp(int increment) {
        speed = speed + increment;
    }

    // Жылдамдықты (тежеу) азайту әдісі
    void applyBrakes(int decrement) {
        speed = speed - decrement;
    }

    // Берілісті (gear) өзгерту әдісі
    void changeGear(int newValue) {
        gear = newValue;
    }

    // Велосипедтің қазіргі күйін консольге шығару әдісі
    void printStates() {
        System.out.println("cadence:" + cadence + " speed:" + speed + " gear:" + gear);
    }
}

// 2. Сізде бар демонстрациялық класc
class BicycleDemo {
    public static void main(String[] args) {

        // Екі түрлі Bicycle объектісін жасаймыз
        Bicycle bike1 = new Bicycle();
        Bicycle bike2 = new Bicycle();

        // bike1 объектісінің әдістерін шақырамыз
        bike1.changeCadence(50);
        bike1.speedUp(10);
        bike1.changeGear(2);
        bike1.printStates();

        // bike2 объектісінің әдістерін шақырамыз
        bike2.changeCadence(50);
        bike2.speedUp(10);
        bike2.changeGear(2);
        bike2.changeCadence(40);
        bike2.speedUp(10);
        bike2.changeGear(3);
        bike2.printStates();
    }
}
