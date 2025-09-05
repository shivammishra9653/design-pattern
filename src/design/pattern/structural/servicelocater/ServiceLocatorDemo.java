package design.pattern.structural.servicelocater;

public class ServiceLocatorDemo {

    public static void run() {
        Service service = ServiceLocator.getService("ServiceOne");
        service.execute();

        System.out.println("****************************************");
        service = ServiceLocator.getService("ServiceTwo");
        service.execute();
        System.out.println("*****************************************");
//        Cached service
        service = ServiceLocator.getService("ServiceOne");
        service.execute();

        System.out.println("****************************************");

        service = ServiceLocator.getService("ServiceTwo");
        service.execute();
    }
}
