import static java.lang.System.out;
public class TestPrivet {

    public static void main(String[] args) {
        String name = "IT Cube";
        String text = "Привет";

        out.println("1) for: 0-ден 100-ге дейін");
        print1(text, name);

        out.println("2) for: 100-ден 0-ге дейін");
        print2(text, name);

        out.println("3) for: 200-ден 0-ге дейін");
        print3(text, name);

        out.println("4) for: 0-ден 300-ге дейін");
        print4(text, name);

        out.println("5) while");
        print5(text, name);

        out.println("6) do-while");
        print6(text, name);

        out.println("7) шексіз цикл for(;;)");
        print7(text, name);

        out.println("8) for: 0-ден 10-ға дейін");
        print8(text, name);

        out.println("9) қос цикл for");
        print9(text, name);

        out.println("10) үштік цикл for");
        print10(text, name);
    }

    // 1) for: 0-ден 100-ге дейін
    public static void print1(String text, String name) {
        for (int i = 0; i < 100; i++) {
            out.println(text + ", " + name);
        }
    }

    // 2) for: 100-ден 0-ге дейін
    public static void print2(String text, String name) {
        for (int i = 100; i > 0; i--) {
            out.println(text + ", " + name);
        }
    }

    // 3) for: 200-ден 0-ге дейін
    public static void print3(String text, String name) {
        for (int i = 200; i > 0; i -= 2) {
            out.println(text + ", " + name);
        }
    }

    // 4) for: 0-ден 300-ге дейін
    public static void print4(String text, String name) {
        for (int i = 0; i < 300; i += 3) {
            out.println(text + ", " + name);
        }
    }

    // 5) while
    public static void print5(String text, String name) {
        int i = 0;
        while (i < 100) {
            out.println(text + ", " + name);
            i++;
        }
    }

    // 6) do-while
    public static void print6(String text, String name) {
        int i = 0;
        do {
            out.println(text + ", " + name);
            i++;
        } while (i < 100);
    }

    // 7) шексіз цикл for(;;)
    public static void print7(String text, String name) {
        int i = 0;
        for (;;) {
            out.println(text + ", " + name);
            i++;
            if (i == 100) break;
        }
    }

    // 8) for: 0-ден 10-ға дейін
    public static void print8(String text, String name) {
        for (int a = 0; a < 10; a++) {
            for (int b = 0; b < 10; b++) {
                out.println(text + ", " + name);
            }
        }
    }

    // 9) қос цикл for
    public static void print9(String text, String name) {
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                out.println(text + ", " + name);
            }
        }
    }

    // 10) үштік цикл for
    public static void print10(String text, String name) {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                for (int k = 0; k < 4; k++) {
                    out.println(text + ", " + name);
                }
            }
        }
    }
}