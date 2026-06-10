import util.DataInitializer;

public class Main {
    public static void main(String[] args) {
        System.out.println("Honor of Kings Information Management System");
        System.out.println("Project started successfully.");
        System.out.println();

        System.out.println("Initial data loaded successfully.");
        System.out.println("Equipment count: " + DataInitializer.createSampleEquipment().size());
        System.out.println("Hero count: " + DataInitializer.createSampleHeroes().size());
        System.out.println("Player count: " + DataInitializer.createSamplePlayers().size());
        System.out.println("Team count: " + DataInitializer.createSampleTeams().size());
        System.out.println("Match record count: " + DataInitializer.createSampleMatches().size());
    }
}