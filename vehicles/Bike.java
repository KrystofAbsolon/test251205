package vehicles;

public class Bike extends Vehicle {

    public Bike(float tank) {
        super(tank, "human strength");   
    }

    @Override
    public void move() {
        fuel -= 1;
    }   
    
    
}
