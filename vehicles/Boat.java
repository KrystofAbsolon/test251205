package vehicles;

public class Boat extends Vehicle {

    public Boat(float tank, String fuelType) {
        super(tank, fuelType);   
    }

    @Override
    public void move() {
        fuel -= 15;
    }   
    
    
}
