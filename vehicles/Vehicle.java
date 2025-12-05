package vehicles;

public abstract class Vehicle {

    protected float tank;
    protected float fuel;
    protected String fuelType;

    public Vehicle(float tank, String fuelType) {
        this.tank = tank;
        this.fuel = tank; //jakože má plnou
        this.fuelType = fuelType;
    }

    public abstract void move();

    public void refuel(float amount) {
        fuel = fuel + amount >= tank ? tank: fuel + amount;
    }

    public float getTank() {
        return tank;
    }

    public float getFuel() {
        return fuel;
    }

    public String getFuelType() {
        return fuelType;
    }

    
    
    
}
