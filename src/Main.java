import service.GameDataManager;
import service.HeroService;

public class Main {
    public static void main(String[] args) {
        GameDataManager manager = new GameDataManager();
        HeroService heroService = new HeroService(manager);

        System.out.println("Honor of Kings Information Management System");
        System.out.println("HeroService test started.");
        System.out.println();

        System.out.println(heroService.getHeroReport(heroService.findHeroByName("Diao Chan")));
        System.out.println();
        System.out.println(heroService.getHeroReport(heroService.findHeroByName("Arthur")));
    }
}