package design.pattern.structural.facade;

public class Samsung implements MobileShop {

    @Override
    public void modelNo() {
        System.out.println("Samsung pro Ultra");
    }

    @Override
    public void price() {
        System.out.println("Rs 50,000");
    }
}
