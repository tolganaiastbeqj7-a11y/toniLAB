import java.util.Scanner;
public class JolTabu {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Бірінші жолды енгізіңіз: ");
            String first = scanner.nextLine();
            System.out.print("Екінші жолды енгізіңіз: ");
            String second = scanner.nextLine();
            if (first.length() < second.length()) {
                System.out.println("Ең қысқа жол: \"" + first + "\" (ұзындығы: " + first.length() + ")");
                System.out.println("Ең ұзын жол: \"" + second + "\" (ұзындығы: " + second.length() + ")");
            } else if (second.length() < first.length()) {
                System.out.println("Ең қысқа жол: \"" + second + "\" (ұзындығы: " + second.length() + ")");
                System.out.println("Ең ұзын жол: \"" + first + "\" (ұзындығы: " + first.length() + ")");
            } else {
                System.out.println("Екі жолдың ұзындығы бірдей (" + first.length() + " таңба).");
            }
            scanner.close();
        }
    }

