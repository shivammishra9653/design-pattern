package design.pattern.creational.abstractfactory.uifactory;


import design.pattern.creational.abstractfactory.os.IButton;
import design.pattern.creational.abstractfactory.os.ICheckBox;
import design.pattern.creational.abstractfactory.os.WinIButton;
import design.pattern.creational.abstractfactory.os.WinICheckBox;

public class WinUIFactory implements UIFactory{
    @Override
    public IButton createButton() {
        return new WinIButton();
    }
    @Override
    public ICheckBox createCheckBox() {
        return new WinICheckBox();
    }
}
