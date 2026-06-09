package model;

import java.util.ArrayList;

public class Player extends Person {
    private int level;
    private ArrayList<Hero> ownedHeroes;

    public Player(String id, String name, int level) {
        super(id, name, Role.PLAYER);
        this.level = level;
        this.ownedHeroes = new ArrayList<Hero>();
    }

    public Player(String id, String name, int level, ArrayList<Hero> ownedHeroes) {
        super(id, name, Role.PLAYER);
        this.level = level;
        this.ownedHeroes = ownedHeroes;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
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
                ", ownedHeroes=" + ownedHeroes +
                '}';
    }
}
