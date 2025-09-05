package design.pattern.creational.factory.factories;

public abstract class OperatingSystem {
    String arch;
    String version;
    public OperatingSystem(String arch, String version) {
        this.arch = arch;
        this.version = version;
    }

    public String getArch() {
        return arch;
    }

    public void setArch(String arch) {
        this.arch = arch;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public abstract void changeDir(String dir);
    public abstract void removeDir(String dir);
}
