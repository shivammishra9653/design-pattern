package design.pattern.creational.abstractfactory;

import design.pattern.creational.abstractfactory.os.IButton;
import design.pattern.creational.abstractfactory.os.ICheckBox;
import design.pattern.creational.abstractfactory.uifactory.UIFactory;

public class Application {
    private IButton button;
    private ICheckBox checkBox;
    public Application(UIFactory factory){
        button = factory.createButton();
        checkBox = factory.createCheckBox();
    }
    public void paint() {
        button.paint();
        checkBox.paint();
    }
}
