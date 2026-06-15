import model.Admin;
import model.Equipment;
import model.EquipmentType;
import model.Hero;
import model.HeroType;
import model.MatchRecord;
import model.MatchResult;
import model.Person;
import model.Player;
import model.Team;
import service.AuthenticationService;
import service.EquipmentService;
import service.FileStorageService;
import service.GameDataManager;
import service.HeroService;
import service.LeaderboardService;
import service.ManagementService;
import service.MatchService;
import service.PlayerService;
import service.TeamService;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static final String DEFAULT_SYSTEM_SUMMARY_PATH = "data/system-summary.txt";
    private static final String DEFAULT_PLAYERS_CSV_PATH = "data/players.csv";

    private static GameDataManager manager;
    private static PlayerService playerService;
    private static TeamService teamService;
    private static HeroService heroService;
    private static EquipmentService equipmentService;
    private static MatchService matchService;
    private static LeaderboardService leaderboardService;
    private static AuthenticationService authenticationService;
    private static ManagementService managementService;
    private static FileStorageService fileStorageService;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        initializeServices();
        runMainMenu(scanner);
        scanner.close();
    }

    private static void initializeServices() {
        manager = new GameDataManager();
        playerService = new PlayerService(manager);
        teamService = new TeamService(manager);
        heroService = new HeroService(manager);
        equipmentService = new EquipmentService(manager);
        matchService = new MatchService(manager);
        leaderboardService = new LeaderboardService(manager);
        authenticationService = new AuthenticationService(manager);
        managementService = new ManagementService(manager, authenticationService);
        fileStorageService = new FileStorageService(manager);
    }

    private static void runMainMenu(Scanner scanner) {
        boolean running = true;

        while (running) {
            printMainMenu();
            String choice = readLine(scanner, "Choose an option: ");

            switch (choice) {
                case "1":
                    login(scanner);
                    break;
                case "2":
                    showPlayerLookup(scanner);
                    break;
                case "3":
                    showTeamOverview(scanner);
                    break;
                case "4":
                    showHeroDetails(scanner);
                    break;
                case "5":
                    showEquipmentStatistics();
                    break;
                case "6":
                    showMatchHistory(scanner);
                    break;
                case "7":
                    showLeaderboard();
                    break;
                case "8":
                    showAdminDataManagement(scanner);
                    break;
                case "9":
                    showFileStorageMenu(scanner);
                    break;
                case "10":
                    logout();
                    break;
                case "11":
                    running = false;
                    System.out.println("Goodbye.");
                    break;
                default:
                    System.out.println("Invalid option. Please choose a number from 1 to 11.");
                    break;
            }

            if (running) {
                pause(scanner);
            }
        }
    }

    private static void printMainMenu() {
        System.out.println();
        System.out.println("Honor of Kings Information Management System");
        System.out.println("Current user: " + getCurrentUserText());
        System.out.println("1. Login");
        System.out.println("2. Player Lookup");
        System.out.println("3. Team Overview");
        System.out.println("4. Hero Details");
        System.out.println("5. Equipment Statistics");
        System.out.println("6. Match History");
        System.out.println("7. Leaderboard");
        System.out.println("8. Admin Data Management");
        System.out.println("9. File Storage");
        System.out.println("10. Logout");
        System.out.println("11. Exit");
    }

    private static void login(Scanner scanner) {
        String username = readLine(scanner, "Username: ");
        String password = readLine(scanner, "Password: ");
        Person user = authenticationService.login(username, password);

        if (user == null) {
            System.out.println("Login failed. Please check your username and password.");
            return;
        }

        System.out.println("Login successful. Welcome, " + user.getName() + " (" + user.getRole() + ").");
    }

    private static void logout() {
        if (!authenticationService.isLoggedIn()) {
            System.out.println("No user is currently logged in.");
            return;
        }

        authenticationService.logout();
        System.out.println("Logged out successfully.");
    }

    private static void showPlayerLookup(Scanner scanner) {
        System.out.println();
        System.out.println("Player Lookup");
        System.out.println("1. Search by player ID");
        System.out.println("2. Search by player name");
        String choice = readLine(scanner, "Choose an option: ");

        Player player = null;

        if ("1".equals(choice)) {
            String playerId = readLine(scanner, "Player ID: ");
            player = playerService.findPlayerById(playerId);
        } else if ("2".equals(choice)) {
            String playerName = readLine(scanner, "Player name: ");
            player = playerService.findPlayerByName(playerName);
        } else {
            System.out.println("Invalid option.");
            return;
        }

        System.out.println();
        System.out.println(playerService.getPlayerReport(player));
    }

    private static void showTeamOverview(Scanner scanner) {
        System.out.println();
        System.out.println("Team Overview");
        System.out.println("1. Search by team ID");
        System.out.println("2. Search by team name");
        String choice = readLine(scanner, "Choose an option: ");

        Team team = null;

        if ("1".equals(choice)) {
            String teamId = readLine(scanner, "Team ID: ");
            team = teamService.findTeamById(teamId);
        } else if ("2".equals(choice)) {
            String teamName = readLine(scanner, "Team name: ");
            team = teamService.findTeamByName(teamName);
        } else {
            System.out.println("Invalid option.");
            return;
        }

        System.out.println();
        System.out.println(teamService.getTeamReport(team));
    }

    private static void showHeroDetails(Scanner scanner) {
        String heroName = readLine(scanner, "Hero name: ");
        Hero hero = heroService.findHeroByName(heroName);

        System.out.println();
        System.out.println(heroService.getHeroReport(hero));
    }

    private static void showEquipmentStatistics() {
        System.out.println();
        System.out.println(equipmentService.getEquipmentStatisticsReport());
    }

    private static void showMatchHistory(Scanner scanner) {
        System.out.println();
        System.out.println("Match History");
        System.out.println("1. Search by player ID");
        System.out.println("2. Search by team ID");
        String choice = readLine(scanner, "Choose an option: ");

        System.out.println();

        if ("1".equals(choice)) {
            String playerId = readLine(scanner, "Player ID: ");
            System.out.println(matchService.getPlayerMatchHistoryReport(playerId));
        } else if ("2".equals(choice)) {
            String teamId = readLine(scanner, "Team ID: ");
            System.out.println(matchService.getTeamMatchHistoryReport(teamId));
        } else {
            System.out.println("Invalid option.");
        }
    }

    private static void showLeaderboard() {
        System.out.println();
        System.out.println(leaderboardService.getPlayerLeaderboardReport());
        System.out.println(leaderboardService.getTeamLeaderboardReport());
    }

    private static void showAdminDataManagement(Scanner scanner) {
        if (!authenticationService.isAdmin()) {
            System.out.println("Access denied. Admin only.");
            return;
        }

        boolean managing = true;

        while (managing) {
            printAdminMenu();
            String choice = readLine(scanner, "Choose an option: ");

            switch (choice) {
                case "1":
                    managePlayers(scanner);
                    break;
                case "2":
                    manageHeroes(scanner);
                    break;
                case "3":
                    manageEquipment(scanner);
                    break;
                case "4":
                    manageTeams(scanner);
                    break;
                case "5":
                    manageMatchRecords(scanner);
                    break;
                case "6":
                    managing = false;
                    break;
                default:
                    System.out.println("Invalid option. Please choose a number from 1 to 6.");
                    break;
            }
        }
    }

    private static void printAdminMenu() {
        System.out.println();
        System.out.println("Admin Data Management");
        System.out.println("1. Manage Players");
        System.out.println("2. Manage Heroes");
        System.out.println("3. Manage Equipment");
        System.out.println("4. Manage Teams");
        System.out.println("5. Manage Match Records");
        System.out.println("6. Back to Main Menu");
    }

    private static void managePlayers(Scanner scanner) {
        boolean managing = true;

        while (managing) {
            printManageMenu("Player Management");
            String choice = readLine(scanner, "Choose an option: ");

            switch (choice) {
                case "1":
                    addPlayer(scanner);
                    break;
                case "2":
                    deletePlayer(scanner);
                    break;
                case "3":
                    updatePlayer(scanner);
                    break;
                case "4":
                    managing = false;
                    break;
                default:
                    System.out.println("Invalid option. Please choose a number from 1 to 4.");
                    break;
            }

            if (managing) {
                pause(scanner);
            }
        }
    }

    private static void manageHeroes(Scanner scanner) {
        boolean managing = true;

        while (managing) {
            printManageMenu("Hero Management");
            String choice = readLine(scanner, "Choose an option: ");

            switch (choice) {
                case "1":
                    addHero(scanner);
                    break;
                case "2":
                    deleteHero(scanner);
                    break;
                case "3":
                    updateHero(scanner);
                    break;
                case "4":
                    managing = false;
                    break;
                default:
                    System.out.println("Invalid option. Please choose a number from 1 to 4.");
                    break;
            }

            if (managing) {
                pause(scanner);
            }
        }
    }

    private static void manageEquipment(Scanner scanner) {
        boolean managing = true;

        while (managing) {
            printManageMenu("Equipment Management");
            String choice = readLine(scanner, "Choose an option: ");

            switch (choice) {
                case "1":
                    addEquipment(scanner);
                    break;
                case "2":
                    deleteEquipment(scanner);
                    break;
                case "3":
                    updateEquipment(scanner);
                    break;
                case "4":
                    managing = false;
                    break;
                default:
                    System.out.println("Invalid option. Please choose a number from 1 to 4.");
                    break;
            }

            if (managing) {
                pause(scanner);
            }
        }
    }

    private static void manageTeams(Scanner scanner) {
        boolean managing = true;

        while (managing) {
            printManageMenu("Team Management");
            String choice = readLine(scanner, "Choose an option: ");

            switch (choice) {
                case "1":
                    addTeam(scanner);
                    break;
                case "2":
                    deleteTeam(scanner);
                    break;
                case "3":
                    updateTeam(scanner);
                    break;
                case "4":
                    managing = false;
                    break;
                default:
                    System.out.println("Invalid option. Please choose a number from 1 to 4.");
                    break;
            }

            if (managing) {
                pause(scanner);
            }
        }
    }

    private static void manageMatchRecords(Scanner scanner) {
        boolean managing = true;

        while (managing) {
            printManageMenu("Match Record Management");
            String choice = readLine(scanner, "Choose an option: ");

            switch (choice) {
                case "1":
                    addMatchRecord(scanner);
                    break;
                case "2":
                    deleteMatchRecord(scanner);
                    break;
                case "3":
                    updateMatchRecord(scanner);
                    break;
                case "4":
                    managing = false;
                    break;
                default:
                    System.out.println("Invalid option. Please choose a number from 1 to 4.");
                    break;
            }

            if (managing) {
                pause(scanner);
            }
        }
    }

    private static void printManageMenu(String title) {
        System.out.println();
        System.out.println(title);
        System.out.println("1. Add");
        System.out.println("2. Delete");
        System.out.println("3. Update");
        System.out.println("4. Back");
    }

    private static void addPlayer(Scanner scanner) {
        String playerId = readLine(scanner, "Player ID: ");
        String name = readLine(scanner, "Name: ");
        Integer level = readRequiredInt(scanner, "Level: ");

        if (level == null) {
            System.out.println("Player was not added.");
            return;
        }

        String username = readOptionalLine(scanner, "Username (optional): ");
        String password = readOptionalLine(scanner, "Password (optional): ");

        Player player = new Player(playerId, name, level);
        if (!isEmpty(username)) {
            player.setUsername(username);
        }
        if (!isEmpty(password)) {
            player.setPassword(password);
        }

        managementService.addPlayer(player);
        System.out.println(managementService.getLastMessage());
    }

    private static void deletePlayer(Scanner scanner) {
        String playerId = readLine(scanner, "Player ID to delete: ");
        managementService.deletePlayerById(playerId);
        System.out.println(managementService.getLastMessage());
    }

    private static void updatePlayer(Scanner scanner) {
        String playerId = readLine(scanner, "Existing player ID: ");
        Player player = manager.findPlayerById(playerId);

        if (player == null) {
            System.out.println("Update failed. Player not found.");
            return;
        }

        String name = readOptionalLine(scanner, "New name (Enter to keep " + formatCurrentValue(player.getName()) + "): ");
        Integer level = readIntOrKeep(scanner, "New level (Enter to keep " + player.getLevel() + "): ", player.getLevel());
        if (level == null) {
            System.out.println("Player was not updated.");
            return;
        }

        String username = readOptionalLine(scanner,
                "New username (Enter to keep " + formatCurrentValue(player.getUsername()) + "): ");
        if (!isEmpty(username) && isUsernameUsedByOtherUser(username, player)) {
            System.out.println("Update failed. Username already exists.");
            return;
        }

        String password = readOptionalLine(scanner,
                "New password (Enter to keep " + formatCurrentValue(player.getPassword()) + "): ");

        if (!isEmpty(name)) {
            player.setName(name);
        }
        player.setLevel(level);
        if (!isEmpty(username)) {
            player.setUsername(username);
        }
        if (!isEmpty(password)) {
            player.setPassword(password);
        }

        System.out.println("Player updated successfully.");
    }

    private static void addHero(Scanner scanner) {
        String heroId = readLine(scanner, "Hero ID: ");
        String heroName = readLine(scanner, "Hero name: ");
        printAvailableHeroTypes();
        HeroType type = parseHeroType(readLine(scanner, "Hero type: "));

        if (type == null) {
            System.out.println("Hero was not added.");
            return;
        }

        Integer attackPower = readRequiredInt(scanner, "Attack power: ");
        if (attackPower == null) {
            System.out.println("Hero was not added.");
            return;
        }

        Integer defensePower = readRequiredInt(scanner, "Defense power: ");
        if (defensePower == null) {
            System.out.println("Hero was not added.");
            return;
        }

        Hero hero = new Hero(heroId, heroName, type, attackPower, defensePower);
        managementService.addHero(hero);
        System.out.println(managementService.getLastMessage());
    }

    private static void deleteHero(Scanner scanner) {
        String heroName = readLine(scanner, "Hero name to delete: ");
        managementService.deleteHeroByName(heroName);
        System.out.println(managementService.getLastMessage());
    }

    private static void updateHero(Scanner scanner) {
        String heroName = readLine(scanner, "Existing hero name: ");
        Hero hero = manager.findHeroByName(heroName);

        if (hero == null) {
            System.out.println("Update failed. Hero not found.");
            return;
        }

        String newName = readOptionalLine(scanner, "New hero name (Enter to keep " + formatCurrentValue(hero.getName()) + "): ");
        printAvailableHeroTypes();
        String typeText = readOptionalLine(scanner, "New hero type (Enter to keep " + hero.getType() + "): ");
        HeroType type = hero.getType();

        if (!isEmpty(typeText)) {
            type = parseHeroType(typeText);
            if (type == null) {
                System.out.println("Hero was not updated.");
                return;
            }
        }

        Integer attackPower = readIntOrKeep(scanner,
                "New attack power (Enter to keep " + hero.getAttackPower() + "): ", hero.getAttackPower());
        if (attackPower == null) {
            System.out.println("Hero was not updated.");
            return;
        }

        Integer defensePower = readIntOrKeep(scanner,
                "New defense power (Enter to keep " + hero.getDefensePower() + "): ", hero.getDefensePower());
        if (defensePower == null) {
            System.out.println("Hero was not updated.");
            return;
        }

        if (!isEmpty(newName)) {
            hero.setName(newName);
        }
        hero.setType(type);
        hero.setAttackPower(attackPower);
        hero.setDefensePower(defensePower);

        System.out.println("Hero updated successfully.");
    }

    private static void addEquipment(Scanner scanner) {
        String equipmentId = readLine(scanner, "Equipment ID: ");
        String name = readLine(scanner, "Name: ");
        printAvailableEquipmentTypes();
        EquipmentType type = parseEquipmentType(readLine(scanner, "Equipment type: "));

        if (type == null) {
            System.out.println("Equipment was not added.");
            return;
        }

        Integer price = readRequiredInt(scanner, "Price: ");
        if (price == null) {
            System.out.println("Equipment was not added.");
            return;
        }

        String description = readLine(scanner, "Description: ");
        Equipment equipment = new Equipment(equipmentId, name, type, price, description);
        managementService.addEquipment(equipment);
        System.out.println(managementService.getLastMessage());
    }

    private static void deleteEquipment(Scanner scanner) {
        String equipmentId = readLine(scanner, "Equipment ID to delete: ");
        managementService.deleteEquipmentById(equipmentId);
        System.out.println(managementService.getLastMessage());
    }

    private static void updateEquipment(Scanner scanner) {
        String equipmentId = readLine(scanner, "Existing equipment ID: ");
        Equipment equipment = manager.findEquipmentById(equipmentId);

        if (equipment == null) {
            System.out.println("Update failed. Equipment not found.");
            return;
        }

        String name = readOptionalLine(scanner, "New name (Enter to keep " + formatCurrentValue(equipment.getName()) + "): ");
        printAvailableEquipmentTypes();
        String typeText = readOptionalLine(scanner, "New equipment type (Enter to keep " + equipment.getType() + "): ");
        EquipmentType type = equipment.getType();

        if (!isEmpty(typeText)) {
            type = parseEquipmentType(typeText);
            if (type == null) {
                System.out.println("Equipment was not updated.");
                return;
            }
        }

        Integer price = readIntOrKeep(scanner, "New price (Enter to keep " + equipment.getPrice() + "): ",
                equipment.getPrice());
        if (price == null) {
            System.out.println("Equipment was not updated.");
            return;
        }

        String description = readOptionalLine(scanner,
                "New description (Enter to keep " + formatCurrentValue(equipment.getDescription()) + "): ");

        if (!isEmpty(name)) {
            equipment.setName(name);
        }
        equipment.setType(type);
        equipment.setPrice(price);
        if (!isEmpty(description)) {
            equipment.setDescription(description);
        }

        System.out.println("Equipment updated successfully.");
    }

    private static void addTeam(Scanner scanner) {
        String teamId = readLine(scanner, "Team ID: ");
        String teamName = readLine(scanner, "Team name: ");
        String playerIds = readOptionalLine(scanner, "Member player IDs separated by commas (optional): ");

        Team team = new Team(teamId, teamName);
        if (!isEmpty(playerIds)) {
            ArrayList<Player> members = parsePlayersFromIds(playerIds);
            for (Player player : members) {
                team.addMember(player);
            }
        }

        managementService.addTeam(team);
        System.out.println(managementService.getLastMessage());
    }

    private static void deleteTeam(Scanner scanner) {
        String teamId = readLine(scanner, "Team ID to delete: ");
        managementService.deleteTeamById(teamId);
        System.out.println(managementService.getLastMessage());
    }

    private static void updateTeam(Scanner scanner) {
        String teamId = readLine(scanner, "Existing team ID: ");
        Team team = manager.findTeamById(teamId);

        if (team == null) {
            System.out.println("Update failed. Team not found.");
            return;
        }

        String teamName = readOptionalLine(scanner, "New team name (Enter to keep " + formatCurrentValue(team.getName()) + "): ");
        String playerIds = readOptionalLine(scanner,
                "New member player IDs separated by commas (Enter to keep current members): ");
        ArrayList<Player> members = null;

        if (!isEmpty(playerIds)) {
            members = parsePlayersFromIds(playerIds);
            if (members.isEmpty()) {
                System.out.println("No valid players were entered. Team members were not changed.");
                return;
            }
        }

        if (!isEmpty(teamName)) {
            team.setName(teamName);
        }
        if (members != null) {
            team.setMembers(members);
        }

        System.out.println("Team updated successfully.");
    }

    private static void addMatchRecord(Scanner scanner) {
        String matchId = readLine(scanner, "Match ID: ");
        Team teamA = readTeamById(scanner, "Team A ID: ");
        if (teamA == null) {
            System.out.println("Match record was not added.");
            return;
        }

        Team teamB = readTeamById(scanner, "Team B ID: ");
        if (teamB == null) {
            System.out.println("Match record was not added.");
            return;
        }

        printAvailableMatchResults();
        MatchResult result = parseMatchResult(readLine(scanner, "Result: "));
        if (result == null) {
            System.out.println("Match record was not added.");
            return;
        }

        String date = readLine(scanner, "Date: ");
        MatchRecord matchRecord = new MatchRecord(matchId, teamA, teamB, result, date);
        managementService.addMatchRecord(matchRecord);
        System.out.println(managementService.getLastMessage());
    }

    private static void deleteMatchRecord(Scanner scanner) {
        String matchId = readLine(scanner, "Match record ID to delete: ");
        managementService.deleteMatchRecordById(matchId);
        System.out.println(managementService.getLastMessage());
    }

    private static void updateMatchRecord(Scanner scanner) {
        String matchId = readLine(scanner, "Existing match ID: ");
        MatchRecord matchRecord = findMatchRecordById(matchId);

        if (matchRecord == null) {
            System.out.println("Update failed. Match record not found.");
            return;
        }

        Team teamA = matchRecord.getTeamA();
        String teamAId = readOptionalLine(scanner,
                "New team A ID (Enter to keep " + formatTeamId(teamA) + "): ");
        if (!isEmpty(teamAId)) {
            teamA = manager.findTeamById(teamAId);
            if (teamA == null) {
                System.out.println("Update failed. Team A not found.");
                return;
            }
        }

        Team teamB = matchRecord.getTeamB();
        String teamBId = readOptionalLine(scanner,
                "New team B ID (Enter to keep " + formatTeamId(teamB) + "): ");
        if (!isEmpty(teamBId)) {
            teamB = manager.findTeamById(teamBId);
            if (teamB == null) {
                System.out.println("Update failed. Team B not found.");
                return;
            }
        }

        printAvailableMatchResults();
        String resultText = readOptionalLine(scanner,
                "New result (Enter to keep " + matchRecord.getResult() + "): ");
        MatchResult result = matchRecord.getResult();
        if (!isEmpty(resultText)) {
            result = parseMatchResult(resultText);
            if (result == null) {
                System.out.println("Match record was not updated.");
                return;
            }
        }

        String date = readOptionalLine(scanner,
                "New date (Enter to keep " + formatCurrentValue(matchRecord.getMatchDate()) + "): ");

        matchRecord.setTeamA(teamA);
        matchRecord.setTeamB(teamB);
        matchRecord.setResult(result);
        if (!isEmpty(date)) {
            matchRecord.setMatchDate(date);
        }

        System.out.println("Match record updated successfully.");
    }

    private static Integer readRequiredInt(Scanner scanner, String prompt) {
        String input = readLine(scanner, prompt);

        if (isEmpty(input)) {
            System.out.println("Invalid number. Please enter a whole number.");
            return null;
        }

        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException exception) {
            System.out.println("Invalid number. Please enter a whole number.");
            return null;
        }
    }

    private static Integer readIntOrKeep(Scanner scanner, String prompt, int currentValue) {
        String input = readOptionalLine(scanner, prompt);

        if (isEmpty(input)) {
            return currentValue;
        }

        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException exception) {
            System.out.println("Invalid number. Please enter a whole number.");
            return null;
        }
    }

    private static HeroType parseHeroType(String input) {
        if (isEmpty(input)) {
            System.out.println("Invalid hero type. Available values: " + getHeroTypeValues());
            return null;
        }

        try {
            return HeroType.valueOf(input.trim().toUpperCase());
        } catch (IllegalArgumentException exception) {
            System.out.println("Invalid hero type. Available values: " + getHeroTypeValues());
            return null;
        }
    }

    private static EquipmentType parseEquipmentType(String input) {
        if (isEmpty(input)) {
            System.out.println("Invalid equipment type. Available values: " + getEquipmentTypeValues());
            return null;
        }

        try {
            return EquipmentType.valueOf(input.trim().toUpperCase());
        } catch (IllegalArgumentException exception) {
            System.out.println("Invalid equipment type. Available values: " + getEquipmentTypeValues());
            return null;
        }
    }

    private static MatchResult parseMatchResult(String input) {
        if (isEmpty(input)) {
            System.out.println("Invalid match result. Available values: " + getMatchResultValues());
            return null;
        }

        try {
            return MatchResult.valueOf(input.trim().toUpperCase());
        } catch (IllegalArgumentException exception) {
            System.out.println("Invalid match result. Available values: " + getMatchResultValues());
            return null;
        }
    }

    private static MatchRecord findMatchRecordById(String matchId) {
        if (manager == null || manager.getMatchRecords() == null || isEmpty(matchId)) {
            return null;
        }

        for (MatchRecord matchRecord : manager.getMatchRecords()) {
            if (matchRecord != null && isSameText(matchRecord.getId(), matchId)) {
                return matchRecord;
            }
        }

        return null;
    }

    private static String readOptionalLine(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static Team readTeamById(Scanner scanner, String prompt) {
        String teamId = readLine(scanner, prompt);
        Team team = manager.findTeamById(teamId);

        if (team == null) {
            System.out.println("Team not found: " + teamId);
        }

        return team;
    }

    private static ArrayList<Player> parsePlayersFromIds(String playerIds) {
        ArrayList<Player> members = new ArrayList<Player>();

        if (isEmpty(playerIds)) {
            return members;
        }

        String[] ids = playerIds.split(",");

        for (String id : ids) {
            String trimmedId = id.trim();

            if (isEmpty(trimmedId)) {
                continue;
            }

            Player player = manager.findPlayerById(trimmedId);

            if (player == null) {
                System.out.println("Player not found and skipped: " + trimmedId);
            } else {
                members.add(player);
            }
        }

        return members;
    }

    private static void printAvailableHeroTypes() {
        System.out.println("Available hero types: " + getHeroTypeValues());
    }

    private static void printAvailableEquipmentTypes() {
        System.out.println("Available equipment types: " + getEquipmentTypeValues());
    }

    private static void printAvailableMatchResults() {
        System.out.println("Available match results: " + getMatchResultValues());
    }

    private static String getHeroTypeValues() {
        String values = "";

        for (HeroType type : HeroType.values()) {
            if (!values.isEmpty()) {
                values += ", ";
            }
            values += type;
        }

        return values;
    }

    private static String getEquipmentTypeValues() {
        String values = "";

        for (EquipmentType type : EquipmentType.values()) {
            if (!values.isEmpty()) {
                values += ", ";
            }
            values += type;
        }

        return values;
    }

    private static String getMatchResultValues() {
        String values = "";

        for (MatchResult result : MatchResult.values()) {
            if (!values.isEmpty()) {
                values += ", ";
            }
            values += result;
        }

        return values;
    }

    private static boolean isUsernameUsedByOtherUser(String username, Player currentPlayer) {
        if (manager == null || isEmpty(username)) {
            return false;
        }

        if (manager.getPlayers() != null) {
            for (Player player : manager.getPlayers()) {
                if (player != null && player != currentPlayer && isSameText(player.getUsername(), username)) {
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

    private static boolean isSameText(String firstText, String secondText) {
        if (firstText == null || secondText == null) {
            return false;
        }

        return firstText.trim().equalsIgnoreCase(secondText.trim());
    }

    private static String formatTeamId(Team team) {
        if (team == null || isEmpty(team.getId())) {
            return "not available";
        }

        return team.getId();
    }

    private static String formatCurrentValue(String value) {
        if (isEmpty(value)) {
            return "none";
        }

        return value;
    }

    private static boolean isEmpty(String text) {
        return text == null || text.trim().isEmpty();
    }

    private static void showFileStorageMenu(Scanner scanner) {
        System.out.println();
        System.out.println("File Storage");
        System.out.println("1. Save system summary");
        System.out.println("2. Save players to CSV");
        System.out.println("3. Load players from CSV");
        System.out.println("4. Back to main menu");
        String choice = readLine(scanner, "Choose an option: ");

        switch (choice) {
            case "1":
                saveSystemSummary();
                break;
            case "2":
                savePlayersToCsv();
                break;
            case "3":
                loadPlayersFromCsv();
                break;
            case "4":
                System.out.println("Returning to the main menu.");
                break;
            default:
                System.out.println("Invalid option. Please choose a number from 1 to 4.");
                break;
        }
    }

    private static void saveSystemSummary() {
        System.out.println(fileStorageService.saveSystemSummary(DEFAULT_SYSTEM_SUMMARY_PATH));
    }

    private static void savePlayersToCsv() {
        System.out.println(fileStorageService.savePlayersToCsv(DEFAULT_PLAYERS_CSV_PATH));
    }

    private static void loadPlayersFromCsv() {
        System.out.println(fileStorageService.loadPlayersFromCsv(DEFAULT_PLAYERS_CSV_PATH));
    }

    private static String getCurrentUserText() {
        Person currentUser = authenticationService.getCurrentUser();

        if (currentUser == null) {
            return "Not logged in";
        }

        return currentUser.getName() + " (" + currentUser.getRole() + ")";
    }

    private static String readLine(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static void pause(Scanner scanner) {
        System.out.println();
        System.out.print("Press Enter to return to the menu...");
        scanner.nextLine();
    }
}
