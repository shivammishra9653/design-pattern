package design.pattern.miscellaneous.di.interfaceinjection;

public class Main {

    public static void main(String[] args) {
        Engine engine = new Engine();
        Car car = new Car();
        car.injectEngine(engine);
        car.drive();
    }
}
