package vehicles;

public class Main {
    
    public static void main(String[] args) {
        Vehicle[] vehicles = {new Car(100, "benzin", 50),
                        new Bike(10),
                        new Boat(150, "idk what boats use"),
                        new Plane(100000, "Plane fuel idk", "Economic")
        };

        for(Vehicle v: vehicles) {
            System.out.println(v.getFuel());
            v.move();
            System.out.println(v.getFuel());
        }
        
    }
    
}
