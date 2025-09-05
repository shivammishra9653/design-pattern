package design.pattern.creational.factory.factories;

public class LinuxOperatingSystem extends OperatingSystem{

    public LinuxOperatingSystem(String arch, String version){
        super(arch, version);
    }
    @Override
    public void changeDir(String dir) {
        System.out.println("Linux change " + dir + version + " arch " + arch);
    }

    @Override
    public void removeDir(String dir) {
        System.out.println("Linux remove " + dir + version + " arch " + arch);
    }
}
