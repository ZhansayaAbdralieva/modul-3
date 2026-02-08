package solid;

public class Main {
    public static void main(String[] args) {
        MessageSender sender = new EmailSender();
        NotificationService service = new NotificationService();
        sender.send("Hello SOLID!");
    }
}
