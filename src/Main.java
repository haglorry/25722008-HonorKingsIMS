import service.GameDataManager;
import service.PlayerService;

public class Main {
    public static void main(String[] args) {
        GameDataManager manager = new GameDataManager();
        PlayerService playerService = new PlayerService(manager);

        System.out.println("Honor of Kings Information Management System");
        System.out.println("PlayerService test started.");
        System.out.println();

        System.out.println(playerService.getPlayerReport(playerService.findPlayerByName("Liu Yan")));
    }
}