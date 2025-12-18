package droids.battle;

import droids.model.Droid;

public class OneVsOneBattle implements Battle {
    private Droid d1;
    private Droid d2;

    public OneVsOneBattle(Droid d1, Droid d2) {
        this.d1 = d1;
        this.d2 = d2;
    }

    @Override
    public String fight() {
        StringBuilder log = new StringBuilder("1 vs 1 Battle:\n");
        while (d1.isAlive() && d2.isAlive()) {
            d1.attack(d2);
            log.append(d1.getName()).append(" attacks ").append(d2).append("\n");
            if (!d2.isAlive()) break;

            d2.attack(d1);
            log.append(d2.getName()).append(" attacks ").append(d1).append("\n");
        }
        log.append("Winner: ")
                .append(d1.isAlive() ? d1.getName() : d2.getName());
        return log.toString();
    }
}