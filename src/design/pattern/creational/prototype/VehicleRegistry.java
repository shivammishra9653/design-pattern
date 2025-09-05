package design.pattern.creational.prototype;

import java.util.HashMap;
import java.util.Map;

public class VehicleRegistry {
    private static Map<String, Vehicle> vehicleMap = new HashMap<>();
    static {
        vehicleMap.put("TWO", new TwoWheelerVehicle("1200", "RE", 100000l, false));
        vehicleMap.put("FOUR", new FourWheelerVehicle("1700", "BMW", 10000000l, false, false));
    }

    public Vehicle getVehicle(String vehicle) throws CloneNotSupportedException {
        System.out.println("**** getting vehicle *********");
        return vehicleMap.get(vehicle).clone();
    }

}
