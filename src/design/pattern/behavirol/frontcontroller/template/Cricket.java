package design.pattern.behavirol.frontcontroller.template;

public class Cricket extends Game{
    @Override
    public void initialize() {
        System.out.println("initialized the Cricket game, Start playing!");
    }

    @Override
    public void startGame() {
        System.out.println("started the Cricket game, enjoy!!");
    }

    @Override
    public void endGame() {
        System.out.println("Cricket game finished");
    }
}
