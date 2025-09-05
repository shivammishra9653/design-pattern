package design.pattern.miscellaneous.interceptingfillter;

public class AuthenticationFilter implements Filter {

    public void execute(String req){
        System.out.println("Authenticating request :: " + req);
    }
}
