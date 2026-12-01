 import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static java.lang.System.out;

    class Car {
        private final String name;
        private final boolean electro;
        private final boolean oil;
        private final boolean autoPilot;

        public Car(String name, boolean electro, boolean oil, boolean autoPilot) {
            this.name = name;
            this.electro = electro;
            this.oil = oil;
            this.autoPilot = autoPilot;
        }

        public String getName() {
            return name;
        }

        public boolean isElectro() {
            return electro;
        }

        public boolean isOil() {
            return oil;
        }

        public boolean isAutoPilot() {
            return autoPilot;
        }

        public static Car hybridAutoPilotCar(String name) {
            return new Car(name, true, true, true);
        }

        public static Car hybridManCar(String name) {
            return new Car(name, true, true, false);
        }

        public static Car electroAutoPilotCar(String name) {
            return new Car(name, true, false, true);
        }

        public static Car electroManCar(String name) {
            return new Car(name, true, false, false);
        }

        public static Car oilAutoPilotCar(String name) {
            return new Car(name, false, true, true);
        }

        public static Car oilManCar(String name) {
            return new Car(name, false, true, false);
        }

        public static Car rikshaCar(String name) {
            return new Car(name, false, false, false);
        }
    }

    public class CarAdisSHart {

        public static void main(String[] args) {
            List<Car> cars = new ArrayList<>(Arrays.asList(
                    Car.oilManCar("Lada"),
                    Car.electroAutoPilotCar("Tesla1"),
                    Car.hybridAutoPilotCar("BMW"),
                    Car.electroManCar("Tesla2"),
                    Car.oilManCar("Moskvich"),
                    Car.rikshaCar("Riksha")
            ));

            // 5-тапсырма
            out.println("--- 5а: Автопилотпен жұмыс істейтіндер ---");
            for (Car c : cars) {
                if (c.isAutoPilot()) {
                    out.println(c.getName() + " может работать на автопилоте");
                }
            }

            out.println("--- 5б: Автопилот ЖӘНЕ бензин ---");
            for (Car c : cars) {
                if (c.isAutoPilot() && c.isOil()) {
                    out.println(c.getName() + " автопилот И бензин");
                }
            }

            // 6-тапсырма
            out.println("--- 6а: Автопилотпен жұмыс істемейтіндер ---");
            for (Car c : cars) {
                if (!c.isAutoPilot()) {
                    out.println(c.getName());
                }
            }

            out.println("--- 6б: Тек электрмен жұмыс істейтіндер (бензинсіз) ---");
            for (Car c : cars) {
                if (c.isElectro() && !c.isOil()) {
                    out.println(c.getName());
                }
            }

            out.println("--- 6в: (Бензин + автопилот жоқ) XOR (тек автопилот + бензин жоқ) ---");
            for (Car c : cars) {
                boolean cond1 = c.isOil() && !c.isAutoPilot();
                boolean cond2 = c.isAutoPilot() && !c.isOil();
                if (cond1 ^ cond2) {
                    out.println(c.getName());
                }
            }

            out.println("--- 6г: Электр ЖӘНЕ автопилот ---");
            for (Car c : cars) {
                if (c.isElectro() && c.isAutoPilot()) {
                    out.println(c.getName());
                }
            }

            out.println("--- 6д: Электрде де, бензинде де жұмыс істемейтіндер ---");
            for (Car c : cars) {
                if (!c.isElectro() && !c.isOil()) {
                    out.println(c.getName());
                }
            }

            out.println("--- 6е: Автопилотсыз ЖӘНЕ электрлік ---");
            for (Car c : cars) {
                if (!c.isAutoPilot() && c.isElectro()) {
                    out.println(c.getName());
                }
            }
        }
    }

