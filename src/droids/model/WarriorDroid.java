package droids.model;

public class WarriorDroid extends Droid {
    public WarriorDroid(String name) {
        super(name, 120, 20);
    }

    @Override
    public void attack(Droid enemy) {
        enemy.takeDamage(damage);
    }
}
