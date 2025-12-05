package strategy;

public class Main {

    public static void main(String[] args) {
        Unit[] units = {new Warrior("Kratos", 150, 25, 0),
                new Archer("Legolas", 80, 50, 100),
                new Mage("Gandalf", 100, 30, 100)
        };

        Warrior dummy = new Warrior("Dummy", 1000, 0, 0);

        for(Unit u: units) {
            System.out.println(dummy.getHealth());
            u.attack(dummy);
            System.out.println(dummy.getHealth());
            
            System.out.println();
        }
    }
    
}
