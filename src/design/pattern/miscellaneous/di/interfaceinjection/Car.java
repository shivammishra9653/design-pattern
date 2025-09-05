package design.pattern.miscellaneous.di.interfaceinjection;

public class Car implements EngineInjector {
    Engine engine;

    public void injectEngine(Engine engine){
        this.engine = engine;
    }

    public void drive(){
        engine.start();
        System.out.println("Driving the Car");
    }
}
