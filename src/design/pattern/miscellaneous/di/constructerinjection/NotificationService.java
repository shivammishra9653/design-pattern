package design.pattern.miscellaneous.di.constructerinjection;

import design.pattern.miscellaneous.di.constructerinjection.NotificationProvider;

public class NotificationService {

    NotificationProvider notificationProvider;

    public NotificationService(NotificationProvider notificationProvider){
        this.notificationProvider = notificationProvider;
    }

    public void sendNotification(String message, String recipient){
        notificationProvider.sendNotification(message, recipient);
    }
}
