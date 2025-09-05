package design.pattern.structural.servicelocater;

public class ServiceOne implements Service{
    @Override
    public String getName(){
//        System.out.println("Returning the name of ServiceOne");
        return "ServiceOne";
    }

    @Override
    public void execute(){
        System.out.println("Executing the ServiceOne");
    }
}
