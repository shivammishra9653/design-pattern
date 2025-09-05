package design.pattern.creational.abstractfactory.uifactory;

import design.pattern.creational.abstractfactory.os.IButton;
import design.pattern.creational.abstractfactory.os.ICheckBox;
import design.pattern.creational.abstractfactory.os.MacIButton;
import design.pattern.creational.abstractfactory.os.MacICheckBox;


public class MacUIFactory implements UIFactory{
    @Override
    public IButton createButton() {
        return new MacIButton();
    }
    @Override
    public ICheckBox createCheckBox() {
        return new MacICheckBox();
    }
}
