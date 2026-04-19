package design.pattern.examples.creational.factory_method;
public class Main { public static void main(String[] args){ NotificationFactory factory=new EmailFactory(); factory.createNotification().send("Welcome!"); }}
interface Notification{ void send(String msg);} class EmailNotification implements Notification{ public void send(String msg){ System.out.println("Email sent: "+msg);} }
interface NotificationFactory{ Notification createNotification(); } class EmailFactory implements NotificationFactory{ public Notification createNotification(){ return new EmailNotification(); }}
