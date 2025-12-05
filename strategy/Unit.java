package strategy;

public abstract class Unit {
    protected String name;
    protected int health;
    protected int damage;

    public Unit(String name, int health, int damage) {
        this.name = name;
        this.health = health;
        this.damage = damage;
    }

    public void attack(Unit target) {
        target.takeDamge(damage);
    }

    public void takeDamge(int damage) {
        health -= damage;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getDamage() {
        return damage;
    }

    
    
}
