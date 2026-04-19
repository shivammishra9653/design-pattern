package design.pattern.examples.creational.prototype;
public class Main { public static void main(String[] args){ Resume original=new Resume("Alex","Java"); Resume clone=original.clone(); System.out.println(clone);} }
class Resume implements Cloneable{ private final String name; private final String skill; Resume(String name,String skill){ this.name=name; this.skill=skill; }
public Resume clone(){ try { return (Resume)super.clone(); } catch(CloneNotSupportedException e){ throw new RuntimeException(e);} }
public String toString(){ return "Resume{name='"+name+"', skill='"+skill+"'}"; }}
