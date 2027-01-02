package OOPS.Inheritance;

public class ElectricCar extends Car {
    
     private int batteryLevel; //spcific to Electric Car.

    public ElectricCar(String brand, String model) {
        super(brand, model);
        this.batteryLevel = 100;
    }

    // Specialized method for Electric Car
    public void chargeBattery() {
        batteryLevel = 100;
        System.out.println(brand + " " + model + " : Battery fully charged!");
    }

}
