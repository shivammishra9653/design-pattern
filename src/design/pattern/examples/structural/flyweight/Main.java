package design.pattern.examples.structural.flyweight;
import java.util.*;
public class Main { public static void main(String[] args){ IconFactory factory=new IconFactory(); factory.get("file").draw(1,2); factory.get("file").draw(5,8);} }
interface Icon{ void draw(int x,int y);} class FileIcon implements Icon{ private final String type; FileIcon(String type){ this.type=type;} public void draw(int x,int y){ System.out.println(type+" icon at "+x+","+y);} }
class IconFactory{ private final Map<String,Icon> cache=new HashMap<>(); Icon get(String type){ return cache.computeIfAbsent(type,FileIcon::new);} }
