import service.GameDataManager;
import service.MatchService;

public class Main {
    public static void main(String[] args) {
        GameDataManager manager = new GameDataManager();
        MatchService matchService = new MatchService(manager);

        System.out.println("Honor of Kings Information Management System");
        System.out.println("MatchService test started.");
        System.out.println();

        System.out.println(matchService.getPlayerMatchHistoryReport("P001"));
        System.out.println();
        System.out.println(matchService.getTeamMatchHistoryReport("T001"));
    }
}