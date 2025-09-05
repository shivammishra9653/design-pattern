package design.pattern.miscellaneous.di.constructerinjection;

public class Main {

    public static void main(String args[]) {
        NotificationService notificationService = new NotificationService(new EmailProvider());
        notificationService.sendNotification("Hi", "John Doe");

        NotificationService notificationService1 = new NotificationService(new SMSProvider());
        notificationService1.sendNotification("Hi", "Statham");
    }
}
