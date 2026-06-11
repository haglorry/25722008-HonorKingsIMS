package service;

import model.Equipment;
import model.Hero;
import model.Player;
import model.Team;

public class PlayerService implements Reportable<Player> {
    private GameDataManager manager;

    public PlayerService(GameDataManager manager) {
        this.manager = manager;
    }

    public Player findPlayerById(String id) {
        if (manager == null || isEmpty(id)) {
            return null;
        }

        return manager.findPlayerById(id.trim());
    }

    public Player findPlayerByName(String name) {
        if (manager == null || isEmpty(name)) {
            return null;
        }

        return manager.findPlayerByName(name.trim());
    }

    public String getPlayerReport(Player player) {
        if (player == null) {
            return "Player not found.";
        }

        StringBuilder report = new StringBuilder();
        Team team = findTeamForPlayer(player);

        report.append("Player Report\n");
        report.append("ID: ").append(player.getId()).append("\n");
        report.append("Name: ").append(player.getName()).append("\n");
        report.append("Team: ").append(formatTeam(team)).append("\n");
        report.append("Level: ").append(player.getLevel()).append("\n");
        report.append("Owned heroes:\n");

        if (player.getOwnedHeroes() == null || player.getOwnedHeroes().isEmpty()) {
            report.append("- None\n");
            return report.toString();
        }

        for (Hero hero : player.getOwnedHeroes()) {
            appendHeroReport(report, hero);
        }

        return report.toString();
    }

    @Override
    public String getReport(Player player) {
        return getPlayerReport(player);
    }

    private Team findTeamForPlayer(Player player) {
        if (manager == null || manager.getTeams() == null || player == null) {
            return null;
        }

        for (Team team : manager.getTeams()) {
            if (team.getMembers() == null) {
                continue;
            }

            for (Player member : team.getMembers()) {
                if (isSamePlayer(member, player)) {
                    return team;
                }
            }
        }

        return null;
    }

    private boolean isSamePlayer(Player firstPlayer, Player secondPlayer) {
        if (firstPlayer == null || secondPlayer == null) {
            return false;
        }

        String firstId = firstPlayer.getId();
        String secondId = secondPlayer.getId();

        if (firstId == null || secondId == null) {
            return false;
        }

        return firstId.equalsIgnoreCase(secondId);
    }

    private String formatTeam(Team team) {
        if (team == null) {
            return "No team assigned";
        }

        return team.getId() + " - " + team.getName();
    }

    private void appendHeroReport(StringBuilder report, Hero hero) {
        if (hero == null) {
            report.append("- Unknown hero\n");
            return;
        }

        report.append("- ")
                .append(hero.getId())
                .append(" - ")
                .append(hero.getName())
                .append(" (")
                .append(hero.getType())
                .append(")\n");

        report.append("  Compatible equipment:\n");

        if (hero.getCompatibleEquipment() == null || hero.getCompatibleEquipment().isEmpty()) {
            report.append("  - None\n");
            return;
        }

        for (Equipment equipment : hero.getCompatibleEquipment()) {
            appendEquipmentReport(report, equipment);
        }
    }

    private void appendEquipmentReport(StringBuilder report, Equipment equipment) {
        if (equipment == null) {
            report.append("  - Unknown equipment\n");
            return;
        }

        report.append("  - ")
                .append(equipment.getId())
                .append(" - ")
                .append(equipment.getName())
                .append(" (")
                .append(equipment.getType())
                .append(", price: ")
                .append(equipment.getPrice())
                .append(")\n");
    }

    private boolean isEmpty(String text) {
        return text == null || text.trim().isEmpty();
    }
}
