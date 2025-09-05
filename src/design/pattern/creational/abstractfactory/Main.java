package design.pattern.creational.abstractfactory;

import design.pattern.creational.abstractfactory.uifactory.MacUIFactory;
import design.pattern.creational.abstractfactory.uifactory.WinUIFactory;

public class Main {
    public static void main(String []args){
        Application winApp = new Application(new WinUIFactory());
        winApp.paint();
        Application macApp = new Application(new MacUIFactory());
        macApp.paint();
    }
}
