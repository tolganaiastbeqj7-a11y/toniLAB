import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
    class Man {
        private String name;
        private int age;
        public Man(String name, int age) {
            this.name = name;
            this.age = age;
        }
        public String getName() {
            return name;
        }
    }
    public class PrintName {
        public static void main(String[] args) {
            List<Man> people = new ArrayList<>();
            people.add(new Man("Айдос", 20));
            people.add(new Man("Дана", 19));
            people.add(new Man("Марат", 21));
            people.add(new Man("Әсел", 18));
            people.add(new Man("Тимур", 22));
            Iterator<Man> iterator = people.iterator();
            System.out.println("Тізімдегі барлық Man объектілерінің есімдері:");
            while (iterator.hasNext()) {
                Man current = iterator.next();
                System.out.println("- " + current.getName());
            }
        }
    }

