class Tiger {
    private String name;

    private static int tigerCount = 0;

    public Tiger(String name) {
        this.name = name;
        tigerCount++;
    }

    public static int getTigerCount() {
        return tigerCount;
    }
}
    public class TestTiger {
        public static void main(String[] args) {
            System.out.println("Bastapqy jolbarystar sany: " +Tiger.getTigerCount());

            Tiger t1 = new Tiger("Kubic");
            Tiger t2 = new Tiger("Sherkhan");
            Tiger t3 = new Tiger("Bagira");

            System.out.println("Qazirgi jolbarystar sany: " + Tiger.getTigerCount());

        }
    }


