package design.pattern.creational.prototype;

public class TwoWheelerVehicle extends Vehicle{
    private Boolean isElectric;

    public TwoWheelerVehicle(String engine, String model, Long price, Boolean isElectric) {
        super(engine, model, price);
        this.isElectric = isElectric;
    }

    public Boolean getIsElectric(){
        return isElectric;
    }

    public void setIsElectric(Boolean isElectric) {
        this.isElectric = isElectric;
    }

    protected TwoWheelerVehicle clone() throws CloneNotSupportedException {
        System.out.println("***** cloning Two wheeler vehicle *******");
        return (TwoWheelerVehicle) super.clone();
    }
}
