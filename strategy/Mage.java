package strategy;

public class Mage extends Unit {
    private int mana;

    public Mage(String name, int health, int damage, int mana) {
        super(name, health, damage);
        this.mana = mana;
    }

    @Override
    public void attack(Unit target) {
        if(mana >= 50) {
            mana -= 50;
            target.takeDamge(damage * 2);
        }
        else {
            target.takeDamge(damage);
        }
    }
        
}
