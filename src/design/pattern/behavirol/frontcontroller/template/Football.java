package design.pattern.behavirol.frontcontroller.template;

public class Football extends Game{
    @Override
    public void initialize() {
        System.out.println("initialized the Football Game, Start playing");
    }

    @Override
    public void startGame() {
        System.out.println("started the Football game, enjoy!!");
    }

    @Override
    public void endGame() {
        System.out.println("Football game Finished");
    }
}
