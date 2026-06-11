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
        if (player == null || findPlayerById(player.getId()) != null) {
            return false;
        }

        players.add(player);
        return true;
    }

    public boolean addHero(Hero hero) {
        if (hero == null || isHeroIdUsed(hero.getId())) {
            return false;
        }

        heroes.add(hero);
        return true;
    }

    public boolean addEquipment(Equipment newEquipment) {
        if (newEquipment == null || findEquipmentById(newEquipment.getId()) != null) {
            return false;
        }

        equipment.add(newEquipment);
        return true;
    }

    public boolean addTeam(Team team) {
        if (team == null || findTeamById(team.getId()) != null) {
            return false;
        }

        teams.add(team);
        return true;
    }

    public boolean addMatchRecord(MatchRecord matchRecord) {
        if (matchRecord == null || isMatchRecordIdUsed(matchRecord.getId())) {
            return false;
        }

        matchRecords.add(matchRecord);
        return true;
    }

    public Player findPlayerById(String id) {
        for (Player player : players) {
            if (isSameText(player.getId(), id)) {
                return player;
            }
        }

        return null;
    }

    public Player findPlayerByName(String name) {
        for (Player player : players) {
            if (isSameText(player.getName(), name)) {
                return player;
            }
        }

        return null;
    }

    public Team findTeamById(String id) {
        for (Team team : teams) {
            if (isSameText(team.getId(), id)) {
                return team;
            }
        }

        return null;
    }

    public Team findTeamByName(String name) {
        for (Team team : teams) {
            if (isSameText(team.getName(), name)) {
                return team;
            }
        }

        return null;
    }

    public Hero findHeroByName(String name) {
        for (Hero hero : heroes) {
            if (isSameText(hero.getName(), name)) {
                return hero;
            }
        }

        return null;
    }

    public Equipment findEquipmentById(String id) {
        for (Equipment item : equipment) {
            if (isSameText(item.getId(), id)) {
                return item;
            }
        }

        return null;
    }

    private boolean isHeroIdUsed(String id) {
        for (Hero hero : heroes) {
            if (isSameText(hero.getId(), id)) {
                return true;
            }
        }

        return false;
    }

    private boolean isMatchRecordIdUsed(String id) {
        for (MatchRecord matchRecord : matchRecords) {
            if (isSameText(matchRecord.getId(), id)) {
                return true;
            }
        }

        return false;
    }

    private boolean isSameText(String firstText, String secondText) {
        if (firstText == null || secondText == null) {
            return false;
        }

        return firstText.equalsIgnoreCase(secondText);
    }
}
