package droids.model;

public class SniperDroid extends Droid {
    public SniperDroid(String name) {
        super(name, 80, 35);
    }

    @Override
    public void attack(Droid enemy) {
        enemy.takeDamage(damage);
    }
}
