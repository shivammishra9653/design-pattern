package design.pattern.behavirol.frontcontroller;

public class FrontController {
    private Dispatcher dispatcher;

    public FrontController() {
        this.dispatcher = new Dispatcher();
    }


    private boolean isAuthenticUser() {
        System.out.println("Authentication success");
        return true;
    }

    private void trackRequest(String request) {
        System.out.println("Page requested : " + request);
    }

    public void dispatchRequest(String request) {
//        Log each request
        trackRequest(request);

//     Authenticate user
        if(isAuthenticUser()) {
            dispatcher.dispatch(request);
        }

    }


}
