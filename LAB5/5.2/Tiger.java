import static java.lang.System.out;
public class Tiger {
    private String name;
    private int age;
    private String color;
    private boolean isHungry;

    public Tiger(String name, int age, String color) {
        this.name = name;
        this.age = age;
        this.color = color;
        this.isHungry = true;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public boolean isHungry() {
        return isHungry;
    }

    public void run(int distance) {
        for (int i = 1; i<=distance; i++)
        {
            out.println("Qasqyr" + name + " " + i + "km jugirdi.");
        }
    }

    public void  sound() {
        out.println(name + " atty qasqyr lyp jatyr:   Uuuu-u-u! A-u-u!");
    }


        public void hunt (String prey){
            out.println(name + " " + prey + " aulauga shyqty!");
            this.isHungry = false;
        }
        public void sleep () {
            out.println(name + " tatti uiqyga ketti... ");
        }
        public void printInfo () {
            out.println("Qasqyrdin aty: " + name + ", Jasy: " + age + ", Tusi: " + color + ", Qarny ashpa?: " + isHungry);
        }
        public static void main (String[]args){
            Tiger myTiger = new Tiger("Aqtos", 3, " Sur");
            myTiger.printInfo();
            myTiger.run(3);
            myTiger.sound();
            myTiger.hunt("Qoian");
            myTiger.sleep();

            myTiger.printInfo();
        }
    }





