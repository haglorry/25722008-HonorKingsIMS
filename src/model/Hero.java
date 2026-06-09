package model;

import java.util.ArrayList;

public class Hero {
    private String id;
    private String name;
    private HeroType type;
    private int attackPower;
    private int defensePower;
    private ArrayList<Equipment> compatibleEquipment;

    public Hero(String id, String name, HeroType type, int attackPower, int defensePower) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.attackPower = attackPower;
        this.defensePower = defensePower;
        this.compatibleEquipment = new ArrayList<Equipment>();
    }

    public Hero(String id, String name, HeroType type, int attackPower, int defensePower,
            ArrayList<Equipment> compatibleEquipment) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.attackPower = attackPower;
        this.defensePower = defensePower;
        this.compatibleEquipment = compatibleEquipment;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public HeroType getType() {
        return type;
    }

    public void setType(HeroType type) {
        this.type = type;
    }

    public int getAttackPower() {
        return attackPower;
    }

    public void setAttackPower(int attackPower) {
        this.attackPower = attackPower;
    }

    public int getDefensePower() {
        return defensePower;
    }

    public void setDefensePower(int defensePower) {
        this.defensePower = defensePower;
    }

    public ArrayList<Equipment> getCompatibleEquipment() {
        return compatibleEquipment;
    }

    public void setCompatibleEquipment(ArrayList<Equipment> compatibleEquipment) {
        this.compatibleEquipment = compatibleEquipment;
    }

    public void addCompatibleEquipment(Equipment equipment) {
        compatibleEquipment.add(equipment);
    }

    @Override
    public String toString() {
        return "Hero{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", type=" + type +
                ", attackPower=" + attackPower +
                ", defensePower=" + defensePower +
                ", compatibleEquipment=" + compatibleEquipment +
                '}';
    }
}
