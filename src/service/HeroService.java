package service;

import model.Equipment;
import model.Hero;
import model.Player;

import java.lang.reflect.Method;
import java.util.ArrayList;

public class HeroService implements Reportable<Hero> {
    private GameDataManager manager;

    public HeroService(GameDataManager manager) {
        this.manager = manager;
    }

    public Hero findHeroByName(String name) {
        if (manager == null || isEmpty(name)) {
            return null;
        }

        return manager.findHeroByName(name.trim());
    }

    public ArrayList<Player> getPlayersWhoOwnHero(String heroName) {
        ArrayList<Player> playersWhoOwnHero = new ArrayList<Player>();

        if (manager == null || manager.getPlayers() == null || isEmpty(heroName)) {
            return playersWhoOwnHero;
        }

        Hero hero = findHeroByName(heroName);

        if (hero == null) {
            return playersWhoOwnHero;
        }

        for (Player player : manager.getPlayers()) {
            if (ownsHero(player, hero)) {
                playersWhoOwnHero.add(player);
            }
        }

        return playersWhoOwnHero;
    }

    public String getHeroReport(Hero hero) {
        if (hero == null) {
            return "Hero not found. Please check the hero name.";
        }

        StringBuilder report = new StringBuilder();

        report.append("Hero Report\n");
        report.append("ID: ").append(hero.getId()).append("\n");
        report.append("Name: ").append(hero.getName()).append("\n");
        report.append("Type: ").append(hero.getType()).append("\n");
        report.append("Base stats:\n");
        report.append("- Attack: ").append(hero.getAttackPower()).append("\n");
        report.append("- Defense: ").append(hero.getDefensePower()).append("\n");
        appendOptionalHeroStat(report, hero, "Health", "getHealth");
        report.append("Compatible equipment:\n");
        appendCompatibleEquipment(report, hero);
        report.append("Players who own this hero:\n");
        appendPlayersWhoOwnHero(report, hero);

        return report.toString();
    }

    @Override
    public String getReport(Hero hero) {
        return getHeroReport(hero);
    }

    private boolean ownsHero(Player player, Hero hero) {
        if (player == null || hero == null || player.getOwnedHeroes() == null) {
            return false;
        }

        for (Hero ownedHero : player.getOwnedHeroes()) {
            if (isSameHero(ownedHero, hero)) {
                return true;
            }
        }

        return false;
    }

    private boolean isSameHero(Hero firstHero, Hero secondHero) {
        if (firstHero == null || secondHero == null) {
            return false;
        }

        if (!isEmpty(firstHero.getId()) && !isEmpty(secondHero.getId())) {
            return firstHero.getId().equalsIgnoreCase(secondHero.getId());
        }

        if (!isEmpty(firstHero.getName()) && !isEmpty(secondHero.getName())) {
            return firstHero.getName().equalsIgnoreCase(secondHero.getName());
        }

        return false;
    }

    private void appendCompatibleEquipment(StringBuilder report, Hero hero) {
        if (hero.getCompatibleEquipment() == null || hero.getCompatibleEquipment().isEmpty()) {
            report.append("- None\n");
            return;
        }

        boolean hasEquipment = false;

        for (Equipment equipment : hero.getCompatibleEquipment()) {
            if (equipment == null) {
                continue;
            }

            report.append("- ")
                    .append(equipment.getId())
                    .append(" - ")
                    .append(equipment.getName())
                    .append(" (")
                    .append(equipment.getType())
                    .append(", price: ")
                    .append(equipment.getPrice())
                    .append(")\n");
            hasEquipment = true;
        }

        if (!hasEquipment) {
            report.append("- None\n");
        }
    }

    private void appendPlayersWhoOwnHero(StringBuilder report, Hero hero) {
        ArrayList<Player> playersWhoOwnHero = getPlayersWhoOwnHero(hero.getName());

        if (playersWhoOwnHero.isEmpty()) {
            report.append("- No players own this hero\n");
            return;
        }

        for (Player player : playersWhoOwnHero) {
            report.append("- ")
                    .append(player.getId())
                    .append(" - ")
                    .append(player.getName())
                    .append(" (level: ")
                    .append(player.getLevel())
                    .append(")\n");
        }
    }

    private void appendOptionalHeroStat(StringBuilder report, Hero hero, String label, String getterName) {
        Object value = getOptionalHeroValue(hero, getterName);

        if (value != null) {
            report.append("- ").append(label).append(": ").append(value).append("\n");
        }
    }

    private Object getOptionalHeroValue(Hero hero, String getterName) {
        try {
            Method getter = hero.getClass().getMethod(getterName);
            return getter.invoke(hero);
        } catch (Exception exception) {
            return null;
        }
    }

    private boolean isEmpty(String text) {
        return text == null || text.trim().isEmpty();
    }
}
