package design.pattern.miscellaneous.businessdelegate;

public class JMSService implements BusinessService{

    @Override
    public void doProcessing(){
        System.out.println("Processing task by invoking JMSService");
    }

}
