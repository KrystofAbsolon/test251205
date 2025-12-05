package vehicles;

public class Plane extends Vehicle {
    private String planeType;

    public Plane(float tank, String fuelType, String planeType) {
        super(tank, fuelType);
        this.planeType = planeType;
    }

    @Override
    public void move() {
        fuel -= 100;
    }

    public String getPlanType() {
        return planeType;
    }
    
    
}
