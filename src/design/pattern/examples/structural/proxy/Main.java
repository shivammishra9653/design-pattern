package design.pattern.examples.structural.proxy;
public class Main { public static void main(String[] args){ Image image=new ImageProxy("photo.png"); image.display(); image.display(); }}
interface Image{ void display(); } class RealImage implements Image{ private final String file; RealImage(String file){ this.file=file; System.out.println("Loading "+file);} public void display(){ System.out.println("Showing "+file);} }
class ImageProxy implements Image{ private final String file; private RealImage realImage; ImageProxy(String file){ this.file=file;} public void display(){ if(realImage==null)realImage=new RealImage(file); realImage.display(); }}
