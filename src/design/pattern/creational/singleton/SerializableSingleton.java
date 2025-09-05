package design.pattern.creational.singleton;

import java.io.Serializable;


//In case of normal singleton pattern while doing the serialization
// and de-serialization the hasCode of serialized object and de-serialized object was different.
//to fix that problem we follow the below practice.
public class SerializableSingleton implements Serializable {
    private static SerializableSingleton instance;
    private SerializableSingleton(){
        System.out.println("instance created");
    }

    public static SerializableSingleton getInstance(){
        if(instance == null) {
            instance = new SerializableSingleton();
        }
        return instance;
    }

/*
* This is the key method which will be called by JVM during the de-serialization process and it returns
*  the already created Object.
*
* */
    protected Object readResolve() {
        return instance;
    }

}
