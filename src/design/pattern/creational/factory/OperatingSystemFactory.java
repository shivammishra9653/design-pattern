package design.pattern.creational.factory;

import design.pattern.creational.factory.factories.LinuxOperatingSystem;
import design.pattern.creational.factory.factories.OperatingSystem;
import design.pattern.creational.factory.factories.WindowsOperatingSystem;

public class OperatingSystemFactory {
    private OperatingSystemFactory(){}

    public static OperatingSystem getInstance(String type, String version, String arch) {
        switch (type) {
            case "Linux" :
                return new LinuxOperatingSystem(arch, version);
            case "Windows":
                return new WindowsOperatingSystem(arch, version);
            default:
                throw new IllegalArgumentException("Invalid operating system type : " + type);
        }
    }
}
