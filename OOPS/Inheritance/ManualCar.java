package OOPS.Inheritance;

public class ManualCar extends Car{

     private int currentGear; //spcific to Manual Car.

    public ManualCar(String brand, String model) {
        super(brand, model);
        this.currentGear = 0;
    }

    // Specialized method for Manual Car
    public void shiftGear(int gear) {
        this.currentGear = gear;
        System.out.println(brand + " " + model + " : Shifted to gear " + currentGear);
    }
    
}
