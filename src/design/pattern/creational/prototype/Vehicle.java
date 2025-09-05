package design.pattern.creational.prototype;

public abstract class Vehicle implements Cloneable {
    private String engine;
    private String model;
    private Long price;

    public Vehicle(String engine, String model, Long price) {
        this.engine = engine;
        this.model = model;
        this.price = price;
    }

//    Getters
    public String getEngine(){
        return engine;
    }
    public String getModel() {
        return model;
    }
    public Long getPrice() {
        return price;
    }

//    Setters
    public void setEngine(String engine) {
        this.engine = engine;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setPrice(Long price) {
        this.price = price;
    }

    protected Vehicle clone() throws CloneNotSupportedException {
        return (Vehicle) super.clone();
    }
}
