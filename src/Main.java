import service.GameDataManager;
import service.EquipmentService;

public class Main {
    public static void main(String[] args) {
        GameDataManager manager = new GameDataManager();
        EquipmentService equipmentService = new EquipmentService(manager);

        System.out.println("Honor of Kings Information Management System");
        System.out.println("EquipmentService test started.");
        System.out.println();

        System.out.println(equipmentService.getEquipmentStatisticsReport());
    }
}