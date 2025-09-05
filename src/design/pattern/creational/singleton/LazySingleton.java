package design.pattern.creational.singleton;

import java.io.Serializable;

public class LazySingleton implements Serializable {
    private static LazySingleton lazySingleton;

    private LazySingleton(){
        System.out.println("LazySingleton instance created");
    };

    public static LazySingleton getInstance() {
        if(lazySingleton == null) {
           lazySingleton = new LazySingleton();
        }
        return lazySingleton;
    }

}
