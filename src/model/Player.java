package model;

import java.util.ArrayList;

public class Player extends Person {
    private int level;
    private double winRate;
    private ArrayList<Hero> ownedHeroes;

    public Player(String id, String name, int level) {
        super(id, name, Role.PLAYER);
        this.level = level;
        this.winRate = 0;
        this.ownedHeroes = new ArrayList<Hero>();
    }

    public Player(String id, String name, int level, ArrayList<Hero> ownedHeroes) {
        super(id, name, Role.PLAYER);
        this.level = level;
        this.winRate = 0;
        this.ownedHeroes = ownedHeroes;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public double getWinRate() {
        return winRate;
    }

    public void setWinRate(double winRate) {
        this.winRate = winRate;
    }

    public ArrayList<Hero> getOwnedHeroes() {
        return ownedHeroes;
    }

    public void setOwnedHeroes(ArrayList<Hero> ownedHeroes) {
        this.ownedHeroes = ownedHeroes;
    }

    public void addHero(Hero hero) {
        ownedHeroes.add(hero);
    }

    @Override
    public String toString() {
        return "Player{" +
                "id='" + getId() + '\'' +
                ", name='" + getName() + '\'' +
                ", role=" + getRole() +
                ", level=" + level +
                ", winRate=" + winRate +
                ", ownedHeroes=" + ownedHeroes +
                '}';
    }
}
