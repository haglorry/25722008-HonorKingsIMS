package service;

import model.Equipment;
import model.Hero;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class EquipmentService implements Reportable<Equipment> {
    private GameDataManager manager;

    public EquipmentService(GameDataManager manager) {
        this.manager = manager;
    }

    public int getEquipmentUsageCount(Equipment equipment) {
        if (equipment == null || manager == null || manager.getHeroes() == null) {
            return 0;
        }

        int usageCount = 0;

        for (Hero hero : manager.getHeroes()) {
            if (heroUsesEquipment(hero, equipment)) {
                usageCount++;
            }
        }

        return usageCount;
    }

    public int getEquipmentUsageCountById(String equipmentId) {
        if (manager == null || isEmpty(equipmentId)) {
            return 0;
        }

        Equipment equipment = manager.findEquipmentById(equipmentId.trim());

        if (equipment == null) {
            return 0;
        }

        return getEquipmentUsageCount(equipment);
    }

    public String getEquipmentStatisticsReport() {
        if (manager == null || manager.getEquipmentList() == null || manager.getEquipmentList().isEmpty()) {
            return "No equipment data is available.";
        }

        StringBuilder report = new StringBuilder();

        report.append("Equipment Statistics Report\n");
        report.append("Equipment list ranked by usage count:\n");

        for (Equipment equipment : rankEquipmentByUsageCount()) {
            appendEquipmentSummary(report, equipment);
        }

        return report.toString();
    }

    public String getEquipmentReport(Equipment equipment) {
        if (equipment == null) {
            return "Equipment not found. Please check the equipment ID or name.";
        }

        StringBuilder report = new StringBuilder();

        report.append("Equipment Report\n");
        report.append("ID: ").append(formatText(equipment.getId())).append("\n");
        report.append("Name: ").append(formatText(equipment.getName())).append("\n");
        report.append("Type: ").append(formatText(equipment.getType())).append("\n");
        report.append("Price: ").append(formatPrice(equipment)).append("\n");
        report.append("Usage count: ").append(getEquipmentUsageCount(equipment)).append("\n");

        return report.toString();
    }

    @Override
    public String getReport(Equipment equipment) {
        return getEquipmentReport(equipment);
    }

    public ArrayList<Equipment> rankEquipmentByUsageCount() {
        ArrayList<Equipment> rankedEquipment = new ArrayList<Equipment>();

        if (manager == null || manager.getEquipmentList() == null) {
            return rankedEquipment;
        }

        rankedEquipment.addAll(manager.getEquipmentList());

        Collections.sort(rankedEquipment, new Comparator<Equipment>() {
            public int compare(Equipment firstEquipment, Equipment secondEquipment) {
                if (firstEquipment == null && secondEquipment == null) {
                    return 0;
                }

                if (firstEquipment == null) {
                    return 1;
                }

                if (secondEquipment == null) {
                    return -1;
                }

                int firstUsageCount = getEquipmentUsageCount(firstEquipment);
                int secondUsageCount = getEquipmentUsageCount(secondEquipment);

                if (firstUsageCount != secondUsageCount) {
                    return secondUsageCount - firstUsageCount;
                }

                return formatText(firstEquipment.getName()).compareToIgnoreCase(formatText(secondEquipment.getName()));
            }
        });

        return rankedEquipment;
    }

    private boolean heroUsesEquipment(Hero hero, Equipment equipment) {
        if (hero == null || hero.getCompatibleEquipment() == null) {
            return false;
        }

        for (Equipment compatibleEquipment : hero.getCompatibleEquipment()) {
            if (isSameEquipment(compatibleEquipment, equipment)) {
                return true;
            }
        }

        return false;
    }

    private boolean isSameEquipment(Equipment firstEquipment, Equipment secondEquipment) {
        if (firstEquipment == null || secondEquipment == null) {
            return false;
        }

        if (!isEmpty(firstEquipment.getId()) && !isEmpty(secondEquipment.getId())) {
            return firstEquipment.getId().equalsIgnoreCase(secondEquipment.getId());
        }

        if (!isEmpty(firstEquipment.getName()) && !isEmpty(secondEquipment.getName())) {
            return firstEquipment.getName().equalsIgnoreCase(secondEquipment.getName());
        }

        return firstEquipment == secondEquipment;
    }

    private void appendEquipmentSummary(StringBuilder report, Equipment equipment) {
        if (equipment == null) {
            report.append("- Unknown equipment\n");
            return;
        }

        report.append("- ID: ")
                .append(formatText(equipment.getId()))
                .append(", Name: ")
                .append(formatText(equipment.getName()))
                .append(", Type: ")
                .append(formatText(equipment.getType()))
                .append(", Price: ")
                .append(formatPrice(equipment))
                .append(", Usage count: ")
                .append(getEquipmentUsageCount(equipment))
                .append("\n");
    }

    private String formatPrice(Equipment equipment) {
        if (equipment == null || equipment.getPrice() <= 0) {
            return "Not available";
        }

        return String.valueOf(equipment.getPrice());
    }

    private String formatText(Object value) {
        if (value == null || isEmpty(String.valueOf(value))) {
            return "Unknown";
        }

        return String.valueOf(value);
    }

    private boolean isEmpty(String text) {
        return text == null || text.trim().isEmpty();
    }
}
