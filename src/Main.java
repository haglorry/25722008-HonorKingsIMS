import model.Person;
import service.AuthenticationService;
import service.GameDataManager;

public class Main {
    public static void main(String[] args) {
        GameDataManager manager = new GameDataManager();
        AuthenticationService authService = new AuthenticationService(manager);

        System.out.println("Honor of Kings Information Management System");
        System.out.println("AuthenticationService test started.");
        System.out.println();

        Person admin = authService.login("admin", "admin123");
        System.out.println("Admin login success: " + (admin != null));
        System.out.println("Is admin: " + authService.isAdmin());
        System.out.println("Is player: " + authService.isPlayer());

        authService.logout();
        System.out.println("After logout, logged in: " + authService.isLoggedIn());

        Person player = authService.login("player001", "player123");
        System.out.println("Player login success: " + (player != null));
        System.out.println("Is admin: " + authService.isAdmin());
        System.out.println("Is player: " + authService.isPlayer());

        authService.logout();

        Person wrong = authService.login("admin", "wrongpassword");
        System.out.println("Wrong password login success: " + (wrong != null));
    }
}