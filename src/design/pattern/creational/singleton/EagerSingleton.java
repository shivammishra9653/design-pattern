package design.pattern.creational.singleton;



public class EagerSingleton {
    private static EagerSingleton eagerSingleton = new EagerSingleton();

    private EagerSingleton(){
        System.out.println("instance created");
    }

    public static EagerSingleton getInstance(){
        return  eagerSingleton;
    }

}
