package design.pattern.creational.prototype;

public class FourWheelerVehicle extends Vehicle {
    private Boolean isAutomatic;
    private Boolean isDiesel;

    public FourWheelerVehicle(String engine, String model, Long price, Boolean isAutomatic, Boolean isDiesel) {
        super(engine, model, price);
        this.isAutomatic = isAutomatic;
        this.isDiesel = isDiesel;
    }

//    Getters
    public Boolean getIsAutomatic() {
        return isAutomatic;
    }

    public Boolean getIsDiesel() {
        return isDiesel;
    }


//    Setters
    public void setIsAutomatic(Boolean isAutomatic){
        this.isAutomatic = isAutomatic;
    }
    public void setIsDiesel(Boolean isDiesel) {
        this.isDiesel = isDiesel;
    }

    protected FourWheelerVehicle clone() throws CloneNotSupportedException {
        System.out.println("******* cloning FourWheelerVehicle *********");
        return (FourWheelerVehicle) super.clone();
    }
}
