import service.GameDataManager;

public class Main {
    public static void main(String[] args) {
        GameDataManager manager = new GameDataManager();

        System.out.println("Honor of Kings Information Management System");
        System.out.println("GameDataManager test started.");
        System.out.println();

        System.out.println("Players: " + manager.getPlayers().size());
        System.out.println("Heroes: " + manager.getHeroes().size());
        System.out.println("Equipment: " + manager.getEquipmentList().size());
        System.out.println("Teams: " + manager.getTeams().size());
        System.out.println("Match records: " + manager.getMatchRecords().size());

        System.out.println();
        System.out.println("Test search player: " + manager.findPlayerByName("Li Bai"));
        System.out.println("Test search hero: " + manager.findHeroByName("Diao Chan"));
    }
}