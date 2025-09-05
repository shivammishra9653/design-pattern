package design.pattern.miscellaneous.interceptingfillter;

public class DebugFilter implements Filter {

    public void execute(String req) {
        System.out.println("Request log :: " + req);
    }
}
