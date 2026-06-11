package service;

import model.Admin;
import model.Equipment;
import model.Hero;
import model.MatchRecord;
import model.Player;
import model.Team;
import util.DataInitializer;

import java.util.ArrayList;

public class GameDataManager {
    private ArrayList<Player> players;
    private ArrayList<Admin> admins;
    private ArrayList<Hero> heroes;
    private ArrayList<Equipment> equipment;
    private ArrayList<Team> teams;
    private ArrayList<MatchRecord> matchRecords;

    public GameDataManager() {
        equipment = DataInitializer.createSampleEquipment();
        heroes = DataInitializer.createSampleHeroes(equipment);
        players = DataInitializer.createSamplePlayers(heroes);
        teams = DataInitializer.createSampleTeams(players);
        matchRecords = DataInitializer.createSampleMatches(teams);
        admins = DataInitializer.createSampleAdmins();
    }

    public ArrayList<Player> getPlayers() {
        return players;
    }

    public ArrayList<Admin> getAdmins() {
        return admins;
    }

    public ArrayList<Hero> getHeroes() {
        return heroes;
    }

    public ArrayList<Equipment> getEquipmentList() {
        return equipment;
    }

    public ArrayList<Team> getTeams() {
        return teams;
    }

    public ArrayList<MatchRecord> getMatchRecords() {
        return matchRecords;
    }

    public boolean addPlayer(Player player) {
        if (player == null || isEmpty(player.getId()) || findPlayerById(player.getId()) != null) {
            return false;
        }

        players.add(player);
        return true;
    }

    public boolean addHero(Hero hero) {
        if (hero == null || isEmpty(hero.getId()) || isHeroIdUsed(hero.getId())) {
            return false;
        }

        heroes.add(hero);
        return true;
    }

    public boolean addEquipment(Equipment newEquipment) {
        if (newEquipment == null || isEmpty(newEquipment.getId()) || findEquipmentById(newEquipment.getId()) != null) {
            return false;
        }

        equipment.add(newEquipment);
        return true;
    }

    public boolean addTeam(Team team) {
        if (team == null || isEmpty(team.getId()) || findTeamById(team.getId()) != null) {
            return false;
        }

        teams.add(team);
        return true;
    }

    public boolean addMatchRecord(MatchRecord matchRecord) {
        if (matchRecord == null || isEmpty(matchRecord.getId()) || isMatchRecordIdUsed(matchRecord.getId())) {
            return false;
        }

        matchRecords.add(matchRecord);
        return true;
    }

    public Player findPlayerById(String id) {
        if (players == null || isEmpty(id)) {
            return null;
        }

        for (Player player : players) {
            if (player != null && isSameText(player.getId(), id)) {
                return player;
            }
        }

        return null;
    }

    public Player findPlayerByName(String name) {
        if (players == null || isEmpty(name)) {
            return null;
        }

        for (Player player : players) {
            if (player != null && isSameText(player.getName(), name)) {
                return player;
            }
        }

        return null;
    }

    public Team findTeamById(String id) {
        if (teams == null || isEmpty(id)) {
            return null;
        }

        for (Team team : teams) {
            if (team != null && isSameText(team.getId(), id)) {
                return team;
            }
        }

        return null;
    }

    public Team findTeamByName(String name) {
        if (teams == null || isEmpty(name)) {
            return null;
        }

        for (Team team : teams) {
            if (team != null && isSameText(team.getName(), name)) {
                return team;
            }
        }

        return null;
    }

    public Hero findHeroByName(String name) {
        if (heroes == null || isEmpty(name)) {
            return null;
        }

        for (Hero hero : heroes) {
            if (hero != null && isSameText(hero.getName(), name)) {
                return hero;
            }
        }

        return null;
    }

    public Equipment findEquipmentById(String id) {
        if (equipment == null || isEmpty(id)) {
            return null;
        }

        for (Equipment item : equipment) {
            if (item != null && isSameText(item.getId(), id)) {
                return item;
            }
        }

        return null;
    }

    private boolean isHeroIdUsed(String id) {
        if (heroes == null || isEmpty(id)) {
            return false;
        }

        for (Hero hero : heroes) {
            if (hero != null && isSameText(hero.getId(), id)) {
                return true;
            }
        }

        return false;
    }

    private boolean isMatchRecordIdUsed(String id) {
        if (matchRecords == null || isEmpty(id)) {
            return false;
        }

        for (MatchRecord matchRecord : matchRecords) {
            if (matchRecord != null && isSameText(matchRecord.getId(), id)) {
                return true;
            }
        }

        return false;
    }

    private boolean isSameText(String firstText, String secondText) {
        if (firstText == null || secondText == null) {
            return false;
        }

        return firstText.trim().equalsIgnoreCase(secondText.trim());
    }

    private boolean isEmpty(String text) {
        return text == null || text.trim().isEmpty();
    }
}
