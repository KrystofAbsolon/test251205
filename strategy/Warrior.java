package strategy;

public class Warrior extends Unit {
    private int rage;

    public Warrior(String name, int health, int damage, int rage) {
        super(name, health, damage);
        this.rage = rage;
    }

    @Override
    public void attack(Unit target) {
        target.takeDamge(damage + rage);
        rage += 5;
    }

        
}
