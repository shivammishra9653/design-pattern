package design.pattern.creational.abstractfactory.uifactory;
import design.pattern.creational.abstractfactory.os.IButton;
import design.pattern.creational.abstractfactory.os.ICheckBox;

public interface UIFactory {
    IButton createButton();
    ICheckBox createCheckBox();
}
