package design.pattern.miscellaneous.di.constructerinjection;

import design.pattern.miscellaneous.di.constructerinjection.NotificationProvider;

public class SMSProvider implements NotificationProvider {

    public void sendNotification(String message, String recipient) {
        System.out.println(message + " sms sent to " + recipient);
    }
}
