package droids.battle;

import droids.model.Droid;
import java.util.List;

public class TeamBattle implements Battle {
    private List<Droid> teamA;
    private List<Droid> teamB;

    public TeamBattle(List<Droid> teamA, List<Droid> teamB) {
        this.teamA = teamA;
        this.teamB = teamB;
    }

    @Override
    public String fight() {
        StringBuilder log = new StringBuilder("Team Battle:\n");
        int i = 0;
        while (i < teamA.size() && i < teamB.size()) {
            Droid a = teamA.get(i);
            Droid b = teamB.get(i);

            while (a.isAlive() && b.isAlive()) {
                a.attack(b);
                b.attack(a);
            }
            log.append("Duel result: ")
                    .append(a.isAlive() ? a.getName() : b.getName())
                    .append(" wins\n");
            i++;
        }
        return log.toString();
    }
}
