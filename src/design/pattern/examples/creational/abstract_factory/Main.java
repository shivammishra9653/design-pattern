package design.pattern.examples.creational.abstract_factory;
public class Main { public static void main(String[] args){ UIFactory factory=new DarkThemeFactory(); factory.createButton().render(); factory.createCheckbox().render(); }}
interface Button{ void render(); } interface Checkbox{ void render(); } interface UIFactory{ Button createButton(); Checkbox createCheckbox(); }
class DarkButton implements Button{ public void render(){ System.out.println("Dark button"); }} class DarkCheckbox implements Checkbox{ public void render(){ System.out.println("Dark checkbox"); }}
class DarkThemeFactory implements UIFactory{ public Button createButton(){ return new DarkButton(); } public Checkbox createCheckbox(){ return new DarkCheckbox(); }}
