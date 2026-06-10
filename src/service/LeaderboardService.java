package service;

import model.MatchRecord;
import model.MatchResult;
import model.Player;
import model.Team;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Locale;

public class LeaderboardService {
    private GameDataManager manager;

    public LeaderboardService(GameDataManager manager) {
        this.manager = manager;
        updateWinRates();
    }

    public ArrayList<Player> getPlayersByLevel(int limit) {
        updateWinRates();

        ArrayList<Player> players = getAvailablePlayers();

        Collections.sort(players, new Comparator<Player>() {
            public int compare(Player firstPlayer, Player secondPlayer) {
                int levelCompare = Integer.compare(secondPlayer.getLevel(), firstPlayer.getLevel());

                if (levelCompare != 0) {
                    return levelCompare;
                }

                return compareNames(firstPlayer.getName(), secondPlayer.getName());
            }
        });

        return limitPlayers(players, limit);
    }

    public ArrayList<Player> getPlayersByWinRate(int limit) {
        updateWinRates();

        ArrayList<Player> players = getAvailablePlayers();

        Collections.sort(players, new Comparator<Player>() {
            public int compare(Player firstPlayer, Player secondPlayer) {
                int winRateCompare = Double.compare(secondPlayer.getWinRate(), firstPlayer.getWinRate());

                if (winRateCompare != 0) {
                    return winRateCompare;
                }

                return compareNames(firstPlayer.getName(), secondPlayer.getName());
            }
        });

        return limitPlayers(players, limit);
    }

    public ArrayList<Player> getPlayersByMatchCount(int limit) {
        updateWinRates();

        ArrayList<Player> players = getAvailablePlayers();

        Collections.sort(players, new Comparator<Player>() {
            public int compare(Player firstPlayer, Player secondPlayer) {
                int matchCountCompare = Integer.compare(
                        getPlayerMatchCount(secondPlayer),
                        getPlayerMatchCount(firstPlayer));

                if (matchCountCompare != 0) {
                    return matchCountCompare;
                }

                return compareNames(firstPlayer.getName(), secondPlayer.getName());
            }
        });

        return limitPlayers(players, limit);
    }

    public ArrayList<Team> getTeamsByAverageLevel(int limit) {
        updateWinRates();

        ArrayList<Team> teams = getAvailableTeams();

        Collections.sort(teams, new Comparator<Team>() {
            public int compare(Team firstTeam, Team secondTeam) {
                int averageLevelCompare = Double.compare(
                        calculateAverageLevel(secondTeam),
                        calculateAverageLevel(firstTeam));

                if (averageLevelCompare != 0) {
                    return averageLevelCompare;
                }

                return compareNames(firstTeam.getName(), secondTeam.getName());
            }
        });

        return limitTeams(teams, limit);
    }

    public ArrayList<Team> getTeamsByWinRate(int limit) {
        updateWinRates();

        ArrayList<Team> teams = getAvailableTeams();

        Collections.sort(teams, new Comparator<Team>() {
            public int compare(Team firstTeam, Team secondTeam) {
                int winRateCompare = Double.compare(secondTeam.getWinRate(), firstTeam.getWinRate());

                if (winRateCompare != 0) {
                    return winRateCompare;
                }

                return compareNames(firstTeam.getName(), secondTeam.getName());
            }
        });

        return limitTeams(teams, limit);
    }

    public ArrayList<Team> getTeamsByMatchCount(int limit) {
        updateWinRates();

        ArrayList<Team> teams = getAvailableTeams();

        Collections.sort(teams, new Comparator<Team>() {
            public int compare(Team firstTeam, Team secondTeam) {
                int matchCountCompare = Integer.compare(
                        getTeamMatchCount(secondTeam),
                        getTeamMatchCount(firstTeam));

                if (matchCountCompare != 0) {
                    return matchCountCompare;
                }

                return compareNames(firstTeam.getName(), secondTeam.getName());
            }
        });

        return limitTeams(teams, limit);
    }

    public String getPlayerLeaderboardReport() {
        if (manager == null) {
            return "Leaderboard data is not available.";
        }

        ArrayList<Player> playersByLevel = getPlayersByLevel(Integer.MAX_VALUE);

        if (playersByLevel.isEmpty()) {
            return "No players available for leaderboard.";
        }

        StringBuilder report = new StringBuilder();

        report.append("Player Leaderboard Report\n\n");
        appendPlayerSection(report, "Ranking by Level", playersByLevel);
        appendPlayerSection(report, "Ranking by Win Rate", getPlayersByWinRate(Integer.MAX_VALUE));
        appendPlayerSection(report, "Ranking by Match Count", getPlayersByMatchCount(Integer.MAX_VALUE));

        return report.toString();
    }

    public String getTeamLeaderboardReport() {
        if (manager == null) {
            return "Leaderboard data is not available.";
        }

        ArrayList<Team> teamsByAverageLevel = getTeamsByAverageLevel(Integer.MAX_VALUE);

        if (teamsByAverageLevel.isEmpty()) {
            return "No teams available for leaderboard.";
        }

        StringBuilder report = new StringBuilder();

        report.append("Team Leaderboard Report\n\n");
        appendTeamSection(report, "Ranking by Average Level", teamsByAverageLevel);
        appendTeamSection(report, "Ranking by Win Rate", getTeamsByWinRate(Integer.MAX_VALUE));
        appendTeamSection(report, "Ranking by Match Count", getTeamsByMatchCount(Integer.MAX_VALUE));

        return report.toString();
    }

    private void updateWinRates() {
        if (manager == null) {
            return;
        }

        for (Team team : getAvailableTeams()) {
            team.setWinRate(calculateTeamWinRate(team));
        }

        for (Player player : getAvailablePlayers()) {
            player.setWinRate(calculatePlayerWinRate(player));
        }
    }

    private ArrayList<Player> getAvailablePlayers() {
        ArrayList<Player> players = new ArrayList<Player>();

        if (manager == null || manager.getPlayers() == null) {
            return players;
        }

        for (Player player : manager.getPlayers()) {
            if (player != null) {
                players.add(player);
            }
        }

        return players;
    }

    private ArrayList<Team> getAvailableTeams() {
        ArrayList<Team> teams = new ArrayList<Team>();

        if (manager == null || manager.getTeams() == null) {
            return teams;
        }

        for (Team team : manager.getTeams()) {
            if (team != null) {
                teams.add(team);
            }
        }

        return teams;
    }

    private ArrayList<Player> limitPlayers(ArrayList<Player> players, int limit) {
        ArrayList<Player> limitedPlayers = new ArrayList<Player>();

        if (players == null || limit <= 0) {
            return limitedPlayers;
        }

        int count = Math.min(limit, players.size());

        for (int i = 0; i < count; i++) {
            limitedPlayers.add(players.get(i));
        }

        return limitedPlayers;
    }

    private ArrayList<Team> limitTeams(ArrayList<Team> teams, int limit) {
        ArrayList<Team> limitedTeams = new ArrayList<Team>();

        if (teams == null || limit <= 0) {
            return limitedTeams;
        }

        int count = Math.min(limit, teams.size());

        for (int i = 0; i < count; i++) {
            limitedTeams.add(teams.get(i));
        }

        return limitedTeams;
    }

    private double calculatePlayerWinRate(Player player) {
        Team team = findTeamForPlayer(player);

        if (team == null) {
            return 0;
        }

        return calculateTeamWinRate(team);
    }

    private double calculateTeamWinRate(Team team) {
        int matchCount = 0;
        int winCount = 0;

        if (manager == null || manager.getMatchRecords() == null || team == null) {
            return 0;
        }

        for (MatchRecord match : manager.getMatchRecords()) {
            if (!isPlayedMatchForTeam(match, team)) {
                continue;
            }

            matchCount++;

            if (didTeamWin(match, team)) {
                winCount++;
            }
        }

        if (matchCount == 0) {
            return 0;
        }

        return (double) winCount * 100 / matchCount;
    }

    private int getPlayerMatchCount(Player player) {
        Team team = findTeamForPlayer(player);

        if (team == null) {
            return 0;
        }

        return getTeamMatchCount(team);
    }

    private int getTeamMatchCount(Team team) {
        int matchCount = 0;

        if (manager == null || manager.getMatchRecords() == null || team == null) {
            return 0;
        }

        for (MatchRecord match : manager.getMatchRecords()) {
            if (isPlayedMatchForTeam(match, team)) {
                matchCount++;
            }
        }

        return matchCount;
    }

    private double calculateAverageLevel(Team team) {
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

    private Team findTeamForPlayer(Player player) {
        if (manager == null || manager.getTeams() == null || player == null) {
            return null;
        }

        for (Team team : manager.getTeams()) {
            if (team == null || team.getMembers() == null) {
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

    private boolean isPlayedMatchForTeam(MatchRecord match, Team team) {
        if (match == null || team == null || match.getResult() == null) {
            return false;
        }

        if (match.getResult() == MatchResult.NOT_PLAYED) {
            return false;
        }

        return isSameTeam(match.getTeamA(), team) || isSameTeam(match.getTeamB(), team);
    }

    private boolean didTeamWin(MatchRecord match, Team team) {
        if (match == null || team == null || match.getResult() == null) {
            return false;
        }

        if (match.getResult() == MatchResult.TEAM_A_WIN) {
            return isSameTeam(match.getTeamA(), team);
        }

        if (match.getResult() == MatchResult.TEAM_B_WIN) {
            return isSameTeam(match.getTeamB(), team);
        }

        return false;
    }

    private boolean isSamePlayer(Player firstPlayer, Player secondPlayer) {
        if (firstPlayer == null || secondPlayer == null) {
            return false;
        }

        if (!isEmpty(firstPlayer.getId()) && !isEmpty(secondPlayer.getId())) {
            return firstPlayer.getId().equalsIgnoreCase(secondPlayer.getId());
        }

        if (!isEmpty(firstPlayer.getName()) && !isEmpty(secondPlayer.getName())) {
            return firstPlayer.getName().equalsIgnoreCase(secondPlayer.getName());
        }

        return firstPlayer == secondPlayer;
    }

    private boolean isSameTeam(Team firstTeam, Team secondTeam) {
        if (firstTeam == null || secondTeam == null) {
            return false;
        }

        if (!isEmpty(firstTeam.getId()) && !isEmpty(secondTeam.getId())) {
            return firstTeam.getId().equalsIgnoreCase(secondTeam.getId());
        }

        if (!isEmpty(firstTeam.getName()) && !isEmpty(secondTeam.getName())) {
            return firstTeam.getName().equalsIgnoreCase(secondTeam.getName());
        }

        return firstTeam == secondTeam;
    }

    private int compareNames(String firstName, String secondName) {
        return getSortName(firstName).compareToIgnoreCase(getSortName(secondName));
    }

    private String getSortName(String name) {
        if (isEmpty(name)) {
            return "zzzzzzzz";
        }

        return name.trim();
    }

    private void appendPlayerSection(StringBuilder report, String title, ArrayList<Player> players) {
        report.append(title).append("\n");
        report.append("Rank | Player ID | Player Name | Level | Win Rate | Match Count\n");

        if (players == null || players.isEmpty()) {
            report.append("No players available.\n\n");
            return;
        }

        for (int i = 0; i < players.size(); i++) {
            Player player = players.get(i);

            report.append(i + 1)
                    .append(" | ")
                    .append(formatText(player.getId()))
                    .append(" | ")
                    .append(formatText(player.getName()))
                    .append(" | ")
                    .append(player.getLevel())
                    .append(" | ")
                    .append(formatWinRate(player.getWinRate()))
                    .append(" | ")
                    .append(getPlayerMatchCount(player))
                    .append("\n");
        }

        report.append("\n");
    }

    private void appendTeamSection(StringBuilder report, String title, ArrayList<Team> teams) {
        report.append(title).append("\n");
        report.append("Rank | Team ID | Team Name | Average Level | Win Rate | Match Count\n");

        if (teams == null || teams.isEmpty()) {
            report.append("No teams available.\n\n");
            return;
        }

        for (int i = 0; i < teams.size(); i++) {
            Team team = teams.get(i);

            report.append(i + 1)
                    .append(" | ")
                    .append(formatText(team.getId()))
                    .append(" | ")
                    .append(formatText(team.getName()))
                    .append(" | ")
                    .append(formatAverageLevel(calculateAverageLevel(team)))
                    .append(" | ")
                    .append(formatWinRate(team.getWinRate()))
                    .append(" | ")
                    .append(getTeamMatchCount(team))
                    .append("\n");
        }

        report.append("\n");
    }

    private String formatAverageLevel(double averageLevel) {
        return String.format(Locale.US, "%.2f", averageLevel);
    }

    private String formatWinRate(double winRate) {
        return String.format(Locale.US, "%.2f%%", winRate);
    }

    private String formatText(String text) {
        if (isEmpty(text)) {
            return "Not available";
        }

        return text;
    }

    private boolean isEmpty(String text) {
        return text == null || text.trim().isEmpty();
    }
}
