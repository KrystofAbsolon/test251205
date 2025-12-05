package strategy;

public class Archer extends Unit {
    private int arrows;

    public Archer(String name, int health, int damage, int arrows) {
        super(name, health, damage);
        this.arrows = arrows;
    }

    @Override
    public void attack(Unit target) {
        if(arrows > 0) {
            arrows--;
            target.takeDamge(damage);
        }
    }
        
}
