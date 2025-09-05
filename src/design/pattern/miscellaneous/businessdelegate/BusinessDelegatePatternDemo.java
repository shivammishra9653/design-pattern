package design.pattern.miscellaneous.businessdelegate;

public class BusinessDelegatePatternDemo {

    public void run() {
        BusinessDelegate businessDelegate = new BusinessDelegate();
        businessDelegate.setServiceType("JMS");

        businessDelegate.doTask();

        businessDelegate.setServiceType("EJB");
        businessDelegate.doTask();
    }
}
