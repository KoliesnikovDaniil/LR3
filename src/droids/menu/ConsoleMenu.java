package droids.menu;

import droids.model.*;
import droids.battle.*;
import droids.storage.BattleRecorder;

import java.util.*;

public class ConsoleMenu {
    private List<Droid> droids = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    public void start() {
        while (true) {
            System.out.println("""
            1. Створити дроїда
            2. Показати дроїдів
            3. Бій 1 на 1
            4. Бій команда на команду
            5. Вийти
            """);

            switch (sc.nextInt()) {
                case 1 -> createDroid();
                case 2 -> droids.forEach(System.out::println);
                case 3 -> fightOneVsOne();
                case 4 -> fightTeams();
                case 5 -> System.exit(0);
            }
        }
    }

    private void createDroid() {
        System.out.println("1. Warrior  2. Sniper");
        int type = sc.nextInt();
        System.out.print("Ім'я: ");
        String name = sc.next();
        droids.add(type == 1 ? new WarriorDroid(name) : new SniperDroid(name));
    }

    private void fightOneVsOne() {
        Droid d1 = droids.get(0);
        Droid d2 = droids.get(1);
        Battle battle = new OneVsOneBattle(d1, d2);
        System.out.println(battle.fight());
    }

    private void fightTeams() {
        Battle battle = new TeamBattle(
                droids.subList(0, droids.size()/2),
                droids.subList(droids.size()/2, droids.size())
        );
        System.out.println(battle.fight());
    }
}
