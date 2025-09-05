package design.pattern.miscellaneous.interceptingfillter;

public class InterceptingFilterDemo {

    public void run() {
        FilterManager filterManager = new FilterManager(new Target());

        filterManager.setFilter(new AuthenticationFilter());
        filterManager.setFilter(new DebugFilter());

        Client client = new Client();
        client.setFilterManager(filterManager);

        client.sendRequest("HOME");

    }
}
