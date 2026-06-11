import service.AuthenticationService;
import service.GameDataManager;
import service.ManagementService;

public class Main {
    public static void main(String[] args) {
        GameDataManager manager = new GameDataManager();
        AuthenticationService authService = new AuthenticationService(manager);
        ManagementService managementService = new ManagementService(manager, authService);

        System.out.println("Honor of Kings Information Management System");
        System.out.println("ManagementService test started.");
        System.out.println();

        System.out.println("Try delete player without login:");
        System.out.println(managementService.deletePlayerById("P001"));
        System.out.println("Message: " + managementService.getLastMessage());

        authService.login("player001", "player123");
        System.out.println();
        System.out.println("Try delete player as Player:");
        System.out.println(managementService.deletePlayerById("P001"));
        System.out.println("Message: " + managementService.getLastMessage());

        authService.logout();
        authService.login("admin", "admin123");
        System.out.println();
        System.out.println("Try delete player as Admin:");
        System.out.println(managementService.deletePlayerById("P012"));
        System.out.println("Message: " + managementService.getLastMessage());

        System.out.println("Remaining players: " + manager.getPlayers().size());
    }
}