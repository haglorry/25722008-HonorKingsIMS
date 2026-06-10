import service.GameDataManager;
import service.LeaderboardService;

public class Main {
    public static void main(String[] args) {
        GameDataManager manager = new GameDataManager();
        LeaderboardService leaderboardService = new LeaderboardService(manager);

        System.out.println("Honor of Kings Information Management System");
        System.out.println("LeaderboardService test started.");
        System.out.println();

        System.out.println(leaderboardService.getPlayerLeaderboardReport());
        System.out.println();
        System.out.println(leaderboardService.getTeamLeaderboardReport());
    }
}