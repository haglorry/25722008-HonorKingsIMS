package model;

import java.util.ArrayList;

public class Team {
    private String id;
    private String name;
    private double winRate;
    private ArrayList<Player> members;

    public Team(String id, String name) {
        this.id = id;
        this.name = name;
        this.winRate = 0;
        this.members = new ArrayList<Player>();
    }

    public Team(String id, String name, ArrayList<Player> members) {
        this.id = id;
        this.name = name;
        this.winRate = 0;
        this.members = members;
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

    public double getWinRate() {
        return winRate;
    }

    public void setWinRate(double winRate) {
        this.winRate = winRate;
    }

    public ArrayList<Player> getMembers() {
        return members;
    }

    public void setMembers(ArrayList<Player> members) {
        this.members = members;
    }

    public void addMember(Player player) {
        members.add(player);
    }

    @Override
    public String toString() {
        return "Team{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", winRate=" + winRate +
                ", members=" + members +
                '}';
    }
}
