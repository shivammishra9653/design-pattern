package design.pattern.examples.structural.facade;
public class Main { public static void main(String[] args){ HomeTheaterFacade theater=new HomeTheaterFacade(); theater.watchMovie(); }}
class Amplifier{ void on(){ System.out.println("Amp on"); }} class Projector{ void on(){ System.out.println("Projector on"); }} class StreamingPlayer{ void play(){ System.out.println("Movie playing"); }}
class HomeTheaterFacade{ private final Amplifier amp=new Amplifier(); private final Projector projector=new Projector(); private final StreamingPlayer player=new StreamingPlayer(); void watchMovie(){ amp.on(); projector.on(); player.play(); }}
