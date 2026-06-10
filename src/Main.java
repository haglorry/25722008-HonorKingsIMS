import service.GameDataManager;
import service.TeamService;

public class Main {
    public static void main(String[] args) {
        GameDataManager manager = new GameDataManager();
        TeamService teamService = new TeamService(manager);

        System.out.println("Honor of Kings Information Management System");
        System.out.println("TeamService test started.");
        System.out.println();

        System.out.println(teamService.getTeamReport(teamService.findTeamById("T001")));
        System.out.println();
        System.out.println(teamService.getTeamReport(teamService.findTeamByName("Phoenix Guard")));
    }
}