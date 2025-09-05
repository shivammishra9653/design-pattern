package design.pattern.miscellaneous.businessdelegate;

public class EJBService implements BusinessService {

    @Override
    public void doProcessing() {
        System.out.println("Processing by invoking EJPService");
    }
}
