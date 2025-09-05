package design.pattern.miscellaneous.di.constructerinjection;

public class EmailProvider implements NotificationProvider {

    @Override
    public void sendNotification(String message, String recipient){
        System.out.println(message + " email sent to " + recipient);
    }
}
