package service;

import model.Equipment;
import model.Hero;
import model.MatchRecord;
import model.Player;
import model.Team;
import model.Admin;

public class ManagementService {
    private GameDataManager manager;
    private AuthenticationService authenticationService;
    private String lastMessage;

    public ManagementService() {
        this(new GameDataManager(), null);
    }

    public ManagementService(GameDataManager manager) {
        this(manager, null);
    }

    public ManagementService(GameDataManager manager, AuthenticationService authenticationService) {
        this.manager = manager != null ? manager : new GameDataManager();
        this.authenticationService = authenticationService != null
                ? authenticationService
                : new AuthenticationService(this.manager);
        this.lastMessage = "Ready.";
    }

    public String getLastMessage() {
        return lastMessage;
    }

    public boolean addPlayer(Player player) {
        if (!hasAdminAccess()) {
            return false;
        }

        if (player == null || isEmpty(player.getId())) {
            lastMessage = "Add failed. Player information is missing.";
            return false;
        }

        if (manager.findPlayerById(player.getId()) != null) {
            lastMessage = "Add failed. Player ID already exists.";
            return false;
        }

        if (isUsernameUsed(player.getUsername())) {
            lastMessage = "Username already exists.";
            return false;
        }

        boolean added = manager.addPlayer(player);
        lastMessage = added ? "Player added successfully." : "Add failed. Player could not be added.";
        return added;
    }

    public boolean deletePlayerById(String playerId) {
        if (!hasAdminAccess()) {
            return false;
        }

        if (isEmpty(playerId)) {
            lastMessage = "Delete failed. Player ID is missing.";
            return false;
        }

        Player player = manager.findPlayerById(playerId.trim());

        if (player == null) {
            lastMessage = "Delete failed. Player not found.";
            return false;
        }

        boolean removed = manager.getPlayers().remove(player);
        lastMessage = removed ? "Player deleted successfully." : "Delete failed. Player could not be removed.";
        return removed;
    }

    public boolean addHero(Hero hero) {
        if (!hasAdminAccess()) {
            return false;
        }

        if (hero == null || isEmpty(hero.getId())) {
            lastMessage = "Add failed. Hero information is missing.";
            return false;
        }

        if (findHeroById(hero.getId()) != null) {
            lastMessage = "Add failed. Hero ID already exists.";
            return false;
        }

        boolean added = manager.addHero(hero);
        lastMessage = added ? "Hero added successfully." : "Add failed. Hero could not be added.";
        return added;
    }

    public boolean deleteHeroByName(String heroName) {
        if (!hasAdminAccess()) {
            return false;
        }

        if (isEmpty(heroName)) {
            lastMessage = "Delete failed. Hero name is missing.";
            return false;
        }

        Hero hero = manager.findHeroByName(heroName.trim());

        if (hero == null) {
            lastMessage = "Delete failed. Hero not found.";
            return false;
        }

        boolean removed = manager.getHeroes().remove(hero);
        lastMessage = removed ? "Hero deleted successfully." : "Delete failed. Hero could not be removed.";
        return removed;
    }

    public boolean addEquipment(Equipment equipment) {
        if (!hasAdminAccess()) {
            return false;
        }

        if (equipment == null || isEmpty(equipment.getId())) {
            lastMessage = "Add failed. Equipment information is missing.";
            return false;
        }

        if (manager.findEquipmentById(equipment.getId()) != null) {
            lastMessage = "Add failed. Equipment ID already exists.";
            return false;
        }

        boolean added = manager.addEquipment(equipment);
        lastMessage = added ? "Equipment added successfully." : "Add failed. Equipment could not be added.";
        return added;
    }

    public boolean deleteEquipmentById(String equipmentId) {
        if (!hasAdminAccess()) {
            return false;
        }

        if (isEmpty(equipmentId)) {
            lastMessage = "Delete failed. Equipment ID is missing.";
            return false;
        }

        Equipment equipment = manager.findEquipmentById(equipmentId.trim());

        if (equipment == null) {
            lastMessage = "Delete failed. Equipment not found.";
            return false;
        }

        boolean removed = manager.getEquipmentList().remove(equipment);
        lastMessage = removed ? "Equipment deleted successfully." : "Delete failed. Equipment could not be removed.";
        return removed;
    }

    public boolean addTeam(Team team) {
        if (!hasAdminAccess()) {
            return false;
        }

        if (team == null || isEmpty(team.getId())) {
            lastMessage = "Add failed. Team information is missing.";
            return false;
        }

        if (manager.findTeamById(team.getId()) != null) {
            lastMessage = "Add failed. Team ID already exists.";
            return false;
        }

        boolean added = manager.addTeam(team);
        lastMessage = added ? "Team added successfully." : "Add failed. Team could not be added.";
        return added;
    }

    public boolean deleteTeamById(String teamId) {
        if (!hasAdminAccess()) {
            return false;
        }

        if (isEmpty(teamId)) {
            lastMessage = "Delete failed. Team ID is missing.";
            return false;
        }

        Team team = manager.findTeamById(teamId.trim());

        if (team == null) {
            lastMessage = "Delete failed. Team not found.";
            return false;
        }

        boolean removed = manager.getTeams().remove(team);
        lastMessage = removed ? "Team deleted successfully." : "Delete failed. Team could not be removed.";
        return removed;
    }

    public boolean addMatchRecord(MatchRecord matchRecord) {
        if (!hasAdminAccess()) {
            return false;
        }

        if (matchRecord == null || isEmpty(matchRecord.getId())) {
            lastMessage = "Add failed. Match record information is missing.";
            return false;
        }

        if (findMatchRecordById(matchRecord.getId()) != null) {
            lastMessage = "Add failed. Match record ID already exists.";
            return false;
        }

        boolean added = manager.addMatchRecord(matchRecord);
        lastMessage = added ? "Match record added successfully." : "Add failed. Match record could not be added.";
        return added;
    }

    public boolean deleteMatchRecordById(String matchId) {
        if (!hasAdminAccess()) {
            return false;
        }

        if (isEmpty(matchId)) {
            lastMessage = "Delete failed. Match record ID is missing.";
            return false;
        }

        MatchRecord matchRecord = findMatchRecordById(matchId.trim());

        if (matchRecord == null) {
            lastMessage = "Delete failed. Match record not found.";
            return false;
        }

        boolean removed = manager.getMatchRecords().remove(matchRecord);
        lastMessage = removed ? "Match record deleted successfully." : "Delete failed. Match record could not be removed.";
        return removed;
    }

    private boolean hasAdminAccess() {
        if (authenticationService == null || !authenticationService.isAdmin()) {
            lastMessage = "Access denied. Admin only.";
            return false;
        }

        return true;
    }

    private Hero findHeroById(String heroId) {
        if (manager == null || manager.getHeroes() == null || isEmpty(heroId)) {
            return null;
        }

        for (Hero hero : manager.getHeroes()) {
            if (hero != null && hero.getId() != null && hero.getId().equalsIgnoreCase(heroId.trim())) {
                return hero;
            }
        }

        return null;
    }

    private MatchRecord findMatchRecordById(String matchId) {
        if (manager == null || manager.getMatchRecords() == null || isEmpty(matchId)) {
            return null;
        }

        for (MatchRecord matchRecord : manager.getMatchRecords()) {
            if (matchRecord != null && matchRecord.getId() != null && matchRecord.getId().equalsIgnoreCase(matchId.trim())) {
                return matchRecord;
            }
        }

        return null;
    }

    private boolean isUsernameUsed(String username) {
        if (manager == null || isEmpty(username)) {
            return false;
        }

        if (manager.getPlayers() != null) {
            for (Player existingPlayer : manager.getPlayers()) {
                if (existingPlayer != null && isSameText(existingPlayer.getUsername(), username)) {
                    return true;
                }
            }
        }

        if (manager.getAdmins() != null) {
            for (Admin admin : manager.getAdmins()) {
                if (admin != null && isSameText(admin.getUsername(), username)) {
                    return true;
                }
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
