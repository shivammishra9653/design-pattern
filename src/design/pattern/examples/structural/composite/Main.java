package design.pattern.examples.structural.composite;
import java.util.*;
public class Main { public static void main(String[] args){ Folder root=new Folder("root"); root.add(new FileLeaf("a.txt")); root.add(new FileLeaf("b.txt")); root.show(); }}
interface FileNode{ void show(); } class FileLeaf implements FileNode{ private final String name; FileLeaf(String name){ this.name=name;} public void show(){ System.out.println("File: "+name);} }
class Folder implements FileNode{ private final String name; private final List<FileNode> children=new ArrayList<>(); Folder(String name){ this.name=name;} void add(FileNode node){ children.add(node);} public void show(){ System.out.println("Folder: "+name); for(FileNode child:children)child.show(); }}
