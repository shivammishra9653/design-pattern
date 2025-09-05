package design.pattern.creational.abstractfactory.os;


public class MacIButton implements IButton {
    @Override
    public void paint() {
        System.out.println("***** Mac Button" +
                " painting *****");
    }
}
