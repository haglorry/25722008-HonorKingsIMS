package service;

import model.Hero;
import model.MatchRecord;
import model.Player;
import model.Team;

import java.util.ArrayList;

public class MatchService {
    private GameDataManager manager;

    public MatchService(GameDataManager manager) {
        this.manager = manager;
    }

    public ArrayList<MatchRecord> getMatchesByPlayerId(String playerId) {
        ArrayList<MatchRecord> matches = new ArrayList<MatchRecord>();

        if (manager == null || isEmpty(playerId)) {
            return matches;
        }

        Player player = manager.findPlayerById(playerId.trim());

        if (player == null) {
            return matches;
        }

        Team team = findTeamForPlayer(player);

        if (team == null) {
            return matches;
        }

        return getMatchesForTeam(team);
    }

    public ArrayList<MatchRecord> getMatchesByPlayerName(String playerName) {
        ArrayList<MatchRecord> matches = new ArrayList<MatchRecord>();

        if (manager == null || isEmpty(playerName)) {
            return matches;
        }

        Player player = manager.findPlayerByName(playerName.trim());

        if (player == null) {
            return matches;
        }

        Team team = findTeamForPlayer(player);

        if (team == null) {
            return matches;
        }

        return getMatchesForTeam(team);
    }

    public ArrayList<MatchRecord> getMatchesByTeamId(String teamId) {
        ArrayList<MatchRecord> matches = new ArrayList<MatchRecord>();

        if (manager == null || isEmpty(teamId)) {
            return matches;
        }

        Team team = manager.findTeamById(teamId.trim());

        if (team == null) {
            return matches;
        }

        return getMatchesForTeam(team);
    }

    public ArrayList<MatchRecord> getMatchesByTeamName(String teamName) {
        ArrayList<MatchRecord> matches = new ArrayList<MatchRecord>();

        if (manager == null || isEmpty(teamName)) {
            return matches;
        }

        Team team = manager.findTeamByName(teamName.trim());

        if (team == null) {
            return matches;
        }

        return getMatchesForTeam(team);
    }

    public String getMatchReport(MatchRecord match) {
        if (match == null) {
            return "Match not found. Please check the match information.";
        }

        StringBuilder report = new StringBuilder();

        report.append("Match Report\n");
        appendMatchDetails(report, match, null);

        return report.toString();
    }

    public String getPlayerMatchHistoryReport(String playerId) {
        if (manager == null) {
            return "Match data is not available.";
        }

        if (isEmpty(playerId)) {
            return "Player ID is missing. Please enter a valid player ID.";
        }

        Player player = manager.findPlayerById(playerId.trim());

        if (player == null) {
            return "Player not found. Please check the player ID.";
        }

        Team team = findTeamForPlayer(player);

        if (team == null) {
            return "No team found for this player, so match history cannot be determined from the current data.";
        }

        ArrayList<MatchRecord> matches = getMatchesForTeam(team);

        if (matches.isEmpty()) {
            return "No match history found for " + formatPlayer(player) + ".";
        }

        StringBuilder report = new StringBuilder();

        report.append("Player Match History Report\n");
        report.append("Player: ").append(formatPlayer(player)).append("\n");
        report.append("Team: ").append(formatTeam(team)).append("\n");
        report.append("Matches:\n");

        for (MatchRecord match : matches) {
            appendMatchDetails(report, match, team);
        }

        return report.toString();
    }

    public String getTeamMatchHistoryReport(String teamId) {
        if (manager == null) {
            return "Match data is not available.";
        }

        if (isEmpty(teamId)) {
            return "Team ID is missing. Please enter a valid team ID.";
        }

        Team team = manager.findTeamById(teamId.trim());

        if (team == null) {
            return "Team not found. Please check the team ID.";
        }

        ArrayList<MatchRecord> matches = getMatchesForTeam(team);

        if (matches.isEmpty()) {
            return "No match history found for " + formatTeam(team) + ".";
        }

        StringBuilder report = new StringBuilder();

        report.append("Team Match History Report\n");
        report.append("Team: ").append(formatTeam(team)).append("\n");
        report.append("Matches:\n");

        for (MatchRecord match : matches) {
            appendMatchDetails(report, match, team);
        }

        return report.toString();
    }

    private ArrayList<MatchRecord> getMatchesForTeam(Team team) {
        ArrayList<MatchRecord> matches = new ArrayList<MatchRecord>();

        if (manager == null || manager.getMatchRecords() == null || team == null) {
            return matches;
        }

        for (MatchRecord match : manager.getMatchRecords()) {
            if (matchIncludesTeam(match, team)) {
                matches.add(match);
            }
        }

        return matches;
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

    private boolean matchIncludesTeam(MatchRecord match, Team team) {
        if (match == null || team == null) {
            return false;
        }

        return isSameTeam(match.getTeamA(), team) || isSameTeam(match.getTeamB(), team);
    }

    private Team getOpponent(MatchRecord match, Team team) {
        if (match == null || team == null) {
            return null;
        }

        if (isSameTeam(match.getTeamA(), team)) {
            return match.getTeamB();
        }

        if (isSameTeam(match.getTeamB(), team)) {
            return match.getTeamA();
        }

        return null;
    }

    private void appendMatchDetails(StringBuilder report, MatchRecord match, Team focusTeam) {
        report.append("- Match ID: ").append(formatText(match.getId())).append("\n");
        report.append("  Date: ").append(formatText(match.getMatchDate())).append("\n");
        report.append("  Teams: ")
                .append(formatTeam(match.getTeamA()))
                .append(" vs ")
                .append(formatTeam(match.getTeamB()))
                .append("\n");

        if (focusTeam != null) {
            report.append("  Opponent: ").append(formatTeam(getOpponent(match, focusTeam))).append("\n");
        }

        report.append("  Result: ").append(formatText(match.getResult())).append("\n");
        report.append("  Participants:\n");
        appendTeamMembers(report, "Team A", match.getTeamA());
        appendTeamMembers(report, "Team B", match.getTeamB());
        report.append("  Heroes picked: Not available in the current match model.\n");
        report.append("  Player owned heroes (not match picks):\n");
        appendTeamOwnedHeroes(report, "Team A", match.getTeamA());
        appendTeamOwnedHeroes(report, "Team B", match.getTeamB());
    }

    private void appendTeamMembers(StringBuilder report, String teamLabel, Team team) {
        report.append("  - ").append(teamLabel).append(": ");

        if (team == null || team.getMembers() == null || team.getMembers().isEmpty()) {
            report.append("No participant information available\n");
            return;
        }

        boolean hasMember = false;

        for (Player player : team.getMembers()) {
            if (player == null) {
                continue;
            }

            if (hasMember) {
                report.append(", ");
            }

            report.append(formatPlayer(player));
            hasMember = true;
        }

        if (!hasMember) {
            report.append("No participant information available");
        }

        report.append("\n");
    }

    private void appendTeamOwnedHeroes(StringBuilder report, String teamLabel, Team team) {
        report.append("  - ").append(teamLabel).append(": ");

        if (team == null || team.getMembers() == null || team.getMembers().isEmpty()) {
            report.append("No owned hero information available\n");
            return;
        }

        boolean hasPlayerHeroInfo = false;

        for (Player player : team.getMembers()) {
            if (player == null || player.getOwnedHeroes() == null || player.getOwnedHeroes().isEmpty()) {
                continue;
            }

            if (hasPlayerHeroInfo) {
                report.append("; ");
            }

            report.append(formatPlayer(player)).append(": ");
            appendHeroNames(report, player.getOwnedHeroes());
            hasPlayerHeroInfo = true;
        }

        if (!hasPlayerHeroInfo) {
            report.append("No owned hero information available");
        }

        report.append("\n");
    }

    private void appendHeroNames(StringBuilder report, ArrayList<Hero> heroes) {
        boolean hasHero = false;

        for (Hero hero : heroes) {
            if (hero == null) {
                continue;
            }

            if (hasHero) {
                report.append(", ");
            }

            report.append(formatHero(hero));
            hasHero = true;
        }

        if (!hasHero) {
            report.append("No owned hero information available");
        }
    }

    private String formatPlayer(Player player) {
        if (player == null) {
            return "Unknown player";
        }

        return formatText(player.getId()) + " - " + formatText(player.getName());
    }

    private String formatHero(Hero hero) {
        if (hero == null) {
            return "Unknown hero";
        }

        return formatText(hero.getId()) + " - " + formatText(hero.getName());
    }

    private String formatTeam(Team team) {
        if (team == null) {
            return "Unknown team";
        }

        return formatText(team.getId()) + " - " + formatText(team.getName());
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

    private String formatText(Object value) {
        if (value == null || isEmpty(String.valueOf(value))) {
            return "Not available";
        }

        return String.valueOf(value);
    }

    private boolean isEmpty(String text) {
        return text == null || text.trim().isEmpty();
    }
}
