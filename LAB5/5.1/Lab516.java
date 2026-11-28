class Wolf {
    String name  = "Bori";
    int age = 4;
}
public class Lab516 {
    public static void printWolfPro(){
        Wolf wolf = new Wolf();
        System.out.println("Qasqyrdyn aty: " + wolf.name + ", Zhasy: " + wolf.age);
    }

    public static void main(String[] args) {
        printWolfPro();
    }
}
