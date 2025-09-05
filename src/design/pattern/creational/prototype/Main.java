package design.pattern.creational.prototype;

public class Main {

    public static void main(String[] args){
        try{
            VehicleRegistry vehicleRegistry = new VehicleRegistry();
            Vehicle twoWheelerVehicle = vehicleRegistry.getVehicle("TWO");
            Vehicle fourWheelerVehicle = vehicleRegistry.getVehicle("FOUR");
        }catch (CloneNotSupportedException cne) {
            cne.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
