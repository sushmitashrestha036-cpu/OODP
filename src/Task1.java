public class Task1{
    public static void main(String[] args) {
        MessageService email = new EmailService();

        Notification notification = new Notification(email);

        notification.notifyUser();
    }
}
interface MessageService {
    void sendMessage();
}

class EmailService implements MessageService {
    public void sendMessage() {
        System.out.println("Sending Email");
    }
}

class Notification {
    private MessageService service;

    public Notification(MessageService service) {
        this.service = service;
    }

    public void notifyUser() {
        service.sendMessage();
    }
}

