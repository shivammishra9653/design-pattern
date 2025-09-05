package design.pattern.structural.facade;

public class BlackBerry implements MobileShop {
    @Override
    public void modelNo() {
        System.out.println("BlackBerry Z10");
    }

    @Override
    public void price() {
        System.out.println("Rs. 30,000");
    }
}
