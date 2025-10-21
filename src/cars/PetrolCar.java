package cars;

public class PetrolCar extends Car {

    private double fuelEfficiency;
    private int fuelCapacity;

    public PetrolCar(String brand, String model, FuelSource fuelSource, int milage, double fuelEfficiency, int fuelCapacity) {
        super(brand, model, fuelSource, milage);
        this.fuelEfficiency = fuelEfficiency;
        this.fuelCapacity = fuelCapacity;
    }

    public String getInfo(){
        return "Info for Petrol Car: " + super.toString() + toString();
    }

    @Override
    public String toString() {
        return "PetrolCar{" + "fuelEfficiency=" + fuelEfficiency + ", fuelCapacity=" + fuelCapacity + '}';
    }
}
