package design.pattern.behavirol.frontcontroller.template;

public class Main {

    public static void main(String[] args) {
        Game cricGame = new Cricket();
        cricGame.initialize();
        cricGame.startGame();
        cricGame.endGame();

        System.out.println("================================");
        Game footGame = new Football();
        footGame.initialize();
        footGame.startGame();
        footGame.endGame();
    }
}
