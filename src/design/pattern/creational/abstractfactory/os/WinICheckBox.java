package design.pattern.creational.abstractfactory.os;

public class WinICheckBox implements ICheckBox {
    @Override
    public void paint() {
        System.out.println("*** Window checkbox painting *****");
    }
}
