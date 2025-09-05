package design.pattern.creational.singleton;


//The normal Singleton Design pattern will fail in case of multi-threaded environment,
// because if at the same time two threads are checking whether intsatnce == null or not then both will be able to find
// instance is null and both will create the instance.
// To fix this issue we have used synchronized block.
public class MultiThreadedSingleton  {

    private static MultiThreadedSingleton instance;
    private MultiThreadedSingleton(){
        System.out.println("singleton.pattern.MultiThreadedSingleton instance created");
    }

    public static MultiThreadedSingleton getInstance(){
        if(instance == null) {
            synchronized (MultiThreadedSingleton.class) {
                if(instance == null) {
                    instance = new MultiThreadedSingleton();
                }
            }
        }
        return instance;
    }
}
