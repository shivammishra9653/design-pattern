package design.pattern.examples.creational.singleton;
public class Main { public static void main(String[] args){ AppConfig c1=AppConfig.getInstance(); AppConfig c2=AppConfig.getInstance(); System.out.println("Singleton same instance: "+(c1==c2)); }}
class AppConfig { private static final AppConfig INSTANCE = new AppConfig(); private AppConfig(){} static AppConfig getInstance(){ return INSTANCE; }}
