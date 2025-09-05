package design.pattern.creational.abstractfactory.os;

public class WinIButton implements IButton {
    @Override
    public void paint() {
        System.out.println("*** Window button " +
                "painting *****");
    }
}
