public class Lab512 {
    public static void sendEmail(String email) {
        String message = "Hello,World!";
        System.out.println(email + " поштасына хат жіберілді: " + message);
    }
    public static void main(String[] args) {
        sendEmail("client@example.com");
    }
}
