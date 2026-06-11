import model.Hero;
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
                    deletePlayer(scanner);
                    break;
                case "2":
                    deleteHero(scanner);
                    break;
                case "3":
                    deleteEquipment(scanner);
                    break;
                case "4":
                    deleteTeam(scanner);
                    break;
                case "5":
                    deleteMatchRecord(scanner);
                    break;
                case "6":
                    managing = false;
                    break;
                default:
                    System.out.println("Invalid option. Please choose a number from 1 to 6.");
                    break;
            }

            if (managing) {
                pause(scanner);
            }
        }
    }

    private static void printAdminMenu() {
        System.out.println();
        System.out.println("Admin Data Management");
        System.out.println("1. Delete player by ID");
        System.out.println("2. Delete hero by name");
        System.out.println("3. Delete equipment by ID");
        System.out.println("4. Delete team by ID");
        System.out.println("5. Delete match record by ID");
        System.out.println("6. Back to main menu");
    }

    private static void deletePlayer(Scanner scanner) {
        String playerId = readLine(scanner, "Player ID to delete: ");
        managementService.deletePlayerById(playerId);
        System.out.println(managementService.getLastMessage());
    }

    private static void deleteHero(Scanner scanner) {
        String heroName = readLine(scanner, "Hero name to delete: ");
        managementService.deleteHeroByName(heroName);
        System.out.println(managementService.getLastMessage());
    }

    private static void deleteEquipment(Scanner scanner) {
        String equipmentId = readLine(scanner, "Equipment ID to delete: ");
        managementService.deleteEquipmentById(equipmentId);
        System.out.println(managementService.getLastMessage());
    }

    private static void deleteTeam(Scanner scanner) {
        String teamId = readLine(scanner, "Team ID to delete: ");
        managementService.deleteTeamById(teamId);
        System.out.println(managementService.getLastMessage());
    }

    private static void deleteMatchRecord(Scanner scanner) {
        String matchId = readLine(scanner, "Match record ID to delete: ");
        managementService.deleteMatchRecordById(matchId);
        System.out.println(managementService.getLastMessage());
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
