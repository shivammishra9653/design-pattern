package design.pattern.examples.structural.bridge;
public class Main { public static void main(String[] args){ Device tv=new Tv(); Remote remote=new BasicRemote(tv); remote.togglePower(); }}
interface Device{ void on(); void off(); } class Tv implements Device{ public void on(){ System.out.println("TV ON"); } public void off(){ System.out.println("TV OFF"); }}
interface Remote{ void togglePower(); } class BasicRemote implements Remote{ private final Device device; private boolean powered; BasicRemote(Device device){ this.device=device;} public void togglePower(){ if(powered)device.off(); else device.on(); powered=!powered; }}
