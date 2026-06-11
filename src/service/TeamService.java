package service;

import model.Player;
import model.Team;

import java.lang.reflect.Method;
import java.util.Locale;

public class TeamService implements Reportable<Team> {
    private GameDataManager manager;

    public TeamService(GameDataManager manager) {
        this.manager = manager;
    }

    public Team findTeamById(String id) {
        if (manager == null || isEmpty(id)) {
            return null;
        }

        return manager.findTeamById(id.trim());
    }

    public Team findTeamByName(String name) {
        if (manager == null || isEmpty(name)) {
            return null;
        }

        return manager.findTeamByName(name.trim());
    }

    public double calculateAverageLevel(Team team) {
        if (team == null || team.getMembers() == null || team.getMembers().isEmpty()) {
            return 0;
        }

        int totalLevel = 0;
        int memberCount = 0;

        for (Player player : team.getMembers()) {
            if (player == null) {
                continue;
            }

            totalLevel += player.getLevel();
            memberCount++;
        }

        if (memberCount == 0) {
            return 0;
        }

        return (double) totalLevel / memberCount;
    }

    public Player getTopPlayer(Team team) {
        if (team == null || team.getMembers() == null || team.getMembers().isEmpty()) {
            return null;
        }

        Player topPlayer = null;

        for (Player player : team.getMembers()) {
            if (player == null) {
                continue;
            }

            if (topPlayer == null || player.getLevel() > topPlayer.getLevel()) {
                topPlayer = player;
            }
        }

        return topPlayer;
    }

    public String getTeamReport(Team team) {
        if (team == null) {
            return "Team not found. Please check the team ID or name.";
        }

        StringBuilder report = new StringBuilder();

        report.append("Team Report\n");
        report.append("ID: ").append(team.getId()).append("\n");
        report.append("Name: ").append(team.getName()).append("\n");
        report.append("Members:\n");
        appendMembers(report, team);
        report.append("Average level: ").append(formatLevel(calculateAverageLevel(team))).append("\n");
        appendOptionalTeamValue(report, team, "Total matches", "getTotalMatches");
        appendOptionalTeamValue(report, team, "Win rate", "getWinRate");
        report.append("Top player: ").append(formatPlayer(getTopPlayer(team))).append("\n");

        return report.toString();
    }

    @Override
    public String getReport(Team team) {
        return getTeamReport(team);
    }

    private void appendMembers(StringBuilder report, Team team) {
        if (team.getMembers() == null || team.getMembers().isEmpty()) {
            report.append("- No members\n");
            return;
        }

        boolean hasMember = false;

        for (Player player : team.getMembers()) {
            if (player == null) {
                continue;
            }

            report.append("- ").append(formatPlayer(player)).append("\n");
            hasMember = true;
        }

        if (!hasMember) {
            report.append("- No members\n");
        }
    }

    private String formatPlayer(Player player) {
        if (player == null) {
            return "No players available";
        }

        return player.getId() + " - " + player.getName() + " (level: " + player.getLevel() + ")";
    }

    private String formatLevel(double level) {
        return String.format(Locale.US, "%.2f", level);
    }

    private void appendOptionalTeamValue(StringBuilder report, Team team, String label, String getterName) {
        Object value = getOptionalTeamValue(team, getterName);

        if (value != null) {
            report.append(label).append(": ").append(value).append("\n");
        }
    }

    private Object getOptionalTeamValue(Team team, String getterName) {
        try {
            Method getter = team.getClass().getMethod(getterName);
            return getter.invoke(team);
        } catch (Exception exception) {
            return null;
        }
    }

    private boolean isEmpty(String text) {
        return text == null || text.trim().isEmpty();
    }
}
