package design.pattern.structural.servicelocater;

public class InitialContext {

    public Object lookup(String name){
        if(name.equalsIgnoreCase("ServiceOne")){
            System.out.println("Creating new ServiceOne Object");
            return new ServiceOne();
        } else if(name.equalsIgnoreCase("ServiceTwo")) {
            System.out.println("Creating new ServiceTwo Object");
            return new ServiceTwo();
        }
        return null;
    }
}
