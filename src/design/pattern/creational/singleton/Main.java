package design.pattern.creational.singleton;

import java.io.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        LazySingleton obj1 =  LazySingleton.getInstance();

        ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream("object1.obj"));
        objectOutputStream.writeObject(obj1);
        ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream("object1.obj"));
        LazySingleton obj2  = (LazySingleton) objectInputStream.readObject();

        System.out.println("obj1 :: " + obj1.hashCode());
        System.out.println("obj2 :: " + obj2.hashCode());
        System.out.println();

        SerializableSingleton obj3 =  SerializableSingleton.getInstance();

        ObjectOutputStream objectOutputStream1 = new ObjectOutputStream(new FileOutputStream("object2.obj"));
        objectOutputStream1.writeObject(obj3);
        ObjectInputStream objectInputStream1 = new ObjectInputStream(new FileInputStream("object2.obj"));
        SerializableSingleton obj4  = (SerializableSingleton) objectInputStream1.readObject();

        System.out.println("obj3 :: " + obj3.hashCode());
        System.out.println("obj4 :: " + obj4.hashCode());
    }
}