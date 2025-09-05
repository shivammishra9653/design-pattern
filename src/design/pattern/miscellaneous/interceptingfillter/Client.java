package design.pattern.miscellaneous.interceptingfillter;

public class Client {
    FilterManager filterManager;

    public void setFilterManager(FilterManager filterManager) {
        this.filterManager = filterManager;
    }

    public void sendRequest(String req){
        filterManager.filterRequest(req);
    }


}
