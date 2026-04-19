package design.pattern.examples.creational.builder;
public class Main { public static void main(String[] args){ Computer pc=new Computer.Builder().cpu("i7").ram(16).ssd(512).build(); System.out.println(pc);} }
class Computer{ private final String cpu; private final int ram; private final int ssd; private Computer(Builder b){ cpu=b.cpu; ram=b.ram; ssd=b.ssd; }
public String toString(){ return "Computer{cpu='"+cpu+"', ram="+ram+"GB, ssd="+ssd+"GB}"; }
static class Builder{ private String cpu; private int ram; private int ssd; Builder cpu(String cpu){ this.cpu=cpu; return this;} Builder ram(int ram){ this.ram=ram; return this;} Builder ssd(int ssd){ this.ssd=ssd; return this;} Computer build(){ return new Computer(this);} }}
