import static java.lang.System.out;
public class pupil {
    private static int counter=1; private int id;
    private String name;
    public static final String school="131";
    private pupil() {

        id=counter++; }
    private pupil(String name) {
        this.name=name; id=counter++;
    }
    public int getId() { return id;
    }
    public static void main(String[] args) {
        pupil vasya = new pupil("Вася");
        out.println("vasya id=" + vasya.getId());
        pupil petya = new pupil("Петя");
        out.println("petya id="+petya.getId());
//безымянный ученик
        out.println(new pupil().getId());
    }
}


