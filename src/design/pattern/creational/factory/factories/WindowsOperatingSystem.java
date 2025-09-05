package design.pattern.creational.factory.factories;

public class WindowsOperatingSystem extends OperatingSystem{

    public WindowsOperatingSystem(String arch, String version) {
        super(arch, version);
    }
    @Override
    public void changeDir(String dir) {
        System.out.println("Windows change " + dir + " version " + version + " arch " + arch);
    }

    @Override
    public void removeDir(String dir) {
        System.out.println("Windows remove "+ dir+ " version " + version + " arch " + arch);
    }
}
