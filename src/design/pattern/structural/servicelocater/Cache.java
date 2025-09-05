package design.pattern.structural.servicelocater;
import java.util.*;

public class Cache {
    List<Service> services;

    public Cache() {
        services = new ArrayList<>();
    }

    public Service getService(String serviceName) {
        for(Service service : services) {
            if(service.getName().equalsIgnoreCase(serviceName)) {
                System.out.println("Returning Cached Service " + serviceName + " Object");
                return service;
            }
        }
        return null;
    }

    public void addService(Service newService) {
        boolean isExists = false;
        for(Service service : services) {
         if(service.getName().equalsIgnoreCase(newService.getName())) {
             isExists = true;
         }
        }

        if(!isExists){
            services.add(newService);
        }
    }
}
