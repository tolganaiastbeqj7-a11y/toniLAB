class Counter {
    int value = 5;
}

public class Lab520 {
    public static void pole (Counter obj) {
        obj.value++;
    }

    public static void main(String[] args) {
        Counter myCounter = new Counter();
        System.out.println("Bastapqy man: " + myCounter.value);

        pole(myCounter);
        System.out.println("Artyq songy man: " + myCounter.value);
    }
}
