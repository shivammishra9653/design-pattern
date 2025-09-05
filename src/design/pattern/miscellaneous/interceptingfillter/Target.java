package design.pattern.miscellaneous.interceptingfillter;

public class Target {

    public void execute(String req){
        System.out.println("executing request :: " + req);
    }
}
