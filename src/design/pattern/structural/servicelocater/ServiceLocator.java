package design.pattern.structural.servicelocater;

public class ServiceLocator {

    private static Cache cache;
    static {
        cache = new Cache();
    }

    public static Service getService(String name) {
        Service service = cache.getService(name);
        if(service != null) {
            return service;
        }

        InitialContext initialContext = new InitialContext();
        service = (Service)initialContext.lookup(name);
        cache.addService(service);
        return service;
    }

}
