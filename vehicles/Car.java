package vehicles;

public class Car extends Vehicle {
    private int horses;

    public Car(float tank, String fuelType, int horses) {
        super(tank, fuelType);   
        this.horses = horses;
    }

    @Override
    public void move() {
        fuel -= 10;
    }

    public int getHorses() {
        return horses;
    }   
    
    
    
}
