package design.pattern.structural.facade;

public class Iphone implements MobileShop {

    @Override
    public void modelNo() {
        System.out.println("Iphone 16 pro max");
    }

    @Override
    public void price() {
        System.out.println("Rs 95,000");
    }
}
