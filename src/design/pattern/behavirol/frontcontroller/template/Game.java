package design.pattern.behavirol.frontcontroller.template;

public abstract class Game {
    public abstract void initialize();
    public abstract void startGame();
    public abstract void endGame();

    public final void play(){
        initialize();
        startGame();
        endGame();
    }
}
