package design.pattern.creational.factory;

import design.pattern.creational.factory.factories.OperatingSystem;

public class Main {
    public static void main(String[] args){
        OperatingSystem os = OperatingSystemFactory.getInstance("Linux", "21.0", "64bit");
        OperatingSystem os1 = OperatingSystemFactory.getInstance("Windows", "11.0", "64bit");
        os.changeDir("sampleDir");
        os.removeDir("sampleDir");
        os1.changeDir("sampleDir");
        os1.removeDir("sampleDir");
    }
}
