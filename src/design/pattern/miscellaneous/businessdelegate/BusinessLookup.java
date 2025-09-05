package design.pattern.miscellaneous.businessdelegate;

public class BusinessLookup {

    public BusinessService getBusinessService(String businessType) {
        if(businessType.equalsIgnoreCase("JMS")){
            return new JMSService();
        } else {
            return new EJBService();
        }
    }
}
