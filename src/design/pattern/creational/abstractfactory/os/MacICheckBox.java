package design.pattern.creational.abstractfactory.os;

public class MacICheckBox implements ICheckBox {
    @Override
    public void paint() {
        System.out.println("*** Mac" +
                " checkbox painting ***");
    }
}
