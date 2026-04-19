package design.pattern.examples.behavioral.command;
public class Main { public static void main(String[] args){ Light light=new Light(); Command cmd=new LightOnCommand(light); Remote remote=new Remote(cmd); remote.press(); }}
interface Command{ void execute(); } class Light{ void on(){ System.out.println("Light ON"); }} class LightOnCommand implements Command{ private final Light light; LightOnCommand(Light light){ this.light=light;} public void execute(){ light.on(); }}
class Remote{ private final Command command; Remote(Command command){ this.command=command;} void press(){ command.execute(); }}
