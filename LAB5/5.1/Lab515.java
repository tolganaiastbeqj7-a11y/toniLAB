class Wolf {
    String name;
    int age;
}

public class Lab515 {
    public static Wolf createwolf(String name, int age) {
        Wolf wolf = new Wolf();
        wolf.name = name;
        wolf.age = age;
        return wolf;
    }
    public static void main(String[] args) {
        Wolf myWolf = createwolf("Көкжал", 3);
        System.out.println("Қасқыр аты: " + myWolf.name + ", Жасы: " + myWolf.age);
    }
}
