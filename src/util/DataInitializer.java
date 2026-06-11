package util;

import model.Admin;
import model.Equipment;
import model.EquipmentType;
import model.Hero;
import model.HeroType;
import model.MatchRecord;
import model.MatchResult;
import model.Player;
import model.Team;

import java.util.ArrayList;

public class DataInitializer {

    private DataInitializer() {
    }

    public static ArrayList<Equipment> createSampleEquipment() {
        ArrayList<Equipment> equipmentList = new ArrayList<Equipment>();

        equipmentList.add(new Equipment("E001", "Iron Sword", EquipmentType.ATTACK, 250,
                "Basic physical attack item."));
        equipmentList.add(new Equipment("E002", "Battle Axe", EquipmentType.ATTACK, 400,
                "Improves attack power and damage output."));
        equipmentList.add(new Equipment("E003", "Hunter Bow", EquipmentType.ATTACK, 520,
                "Increases attack speed for physical heroes."));
        equipmentList.add(new Equipment("E004", "Magic Staff", EquipmentType.MAGIC, 450,
                "Basic magical damage equipment."));
        equipmentList.add(new Equipment("E005", "Arcane Wand", EquipmentType.MAGIC, 680,
                "Boosts magic power and skill damage."));
        equipmentList.add(new Equipment("E006", "Steel Shield", EquipmentType.DEFENSE, 500,
                "Adds basic physical defense."));
        equipmentList.add(new Equipment("E007", "Guardian Armor", EquipmentType.DEFENSE, 720,
                "Provides strong protection for frontline heroes."));
        equipmentList.add(new Equipment("E008", "Swift Boots", EquipmentType.MOVEMENT, 300,
                "Increases movement speed."));
        equipmentList.add(new Equipment("E009", "Mystic Boots", EquipmentType.MOVEMENT, 320,
                "Improves movement speed and spell support."));
        equipmentList.add(new Equipment("E010", "Jungle Knife", EquipmentType.JUNGLE, 350,
                "Useful for jungle heroes."));
        equipmentList.add(new Equipment("E011", "Healing Pendant", EquipmentType.SUPPORT, 280,
                "Supports recovery and team utility."));
        equipmentList.add(new Equipment("E012", "Thunder Blade", EquipmentType.ATTACK, 800,
                "Strong attack item with burst damage."));
        equipmentList.add(new Equipment("E013", "Fire Tome", EquipmentType.MAGIC, 760,
                "Adds magic power and burning damage."));
        equipmentList.add(new Equipment("E014", "Ice Scepter", EquipmentType.MAGIC, 840,
                "Boosts magic power and control effects."));
        equipmentList.add(new Equipment("E015", "Blood Spear", EquipmentType.ATTACK, 900,
                "High attack item for aggressive heroes."));
        equipmentList.add(new Equipment("E016", "Nature Cloak", EquipmentType.DEFENSE, 780,
                "Adds magical defense and survivability."));
        equipmentList.add(new Equipment("E017", "Sun Amulet", EquipmentType.SUPPORT, 460,
                "Support item that helps the whole team."));
        equipmentList.add(new Equipment("E018", "Phantom Dagger", EquipmentType.ATTACK, 650,
                "Fast attack item for assassins."));
        equipmentList.add(new Equipment("E019", "Stone Plate", EquipmentType.DEFENSE, 950,
                "Heavy armor for tanks and frontliners."));
        equipmentList.add(new Equipment("E020", "Wind Treads", EquipmentType.MOVEMENT, 380,
                "Light boots for quick movement."));

        return equipmentList;
    }

    public static ArrayList<Hero> createSampleHeroes() {
        return createSampleHeroes(createSampleEquipment());
    }

    public static ArrayList<Hero> createSampleHeroes(ArrayList<Equipment> equipmentList) {
        ArrayList<Hero> heroList = new ArrayList<Hero>();

        Hero hero1 = new Hero("H001", "Arthur", HeroType.WARRIOR, 78, 72);
        addEquipment(hero1, equipmentList, 0, 1, 8, 18);
        heroList.add(hero1);

        Hero hero2 = new Hero("H002", "Diao Chan", HeroType.MAGE, 90, 40);
        addEquipment(hero2, equipmentList, 3, 4, 9, 13);
        heroList.add(hero2);

        Hero hero3 = new Hero("H003", "Han Xin", HeroType.ASSASSIN, 95, 45);
        addEquipment(hero3, equipmentList, 0, 2, 9, 17);
        heroList.add(hero3);

        Hero hero4 = new Hero("H004", "Hou Yi", HeroType.MARKSMAN, 88, 35);
        addEquipment(hero4, equipmentList, 1, 2, 7, 11);
        heroList.add(hero4);

        Hero hero5 = new Hero("H005", "Zhang Fei", HeroType.TANK, 55, 92);
        addEquipment(hero5, equipmentList, 5, 6, 16, 18);
        heroList.add(hero5);

        Hero hero6 = new Hero("H006", "Zhuang Zhou", HeroType.SUPPORT, 40, 88);
        addEquipment(hero6, equipmentList, 8, 10, 16, 17);
        heroList.add(hero6);

        Hero hero7 = new Hero("H007", "Sun Shangxiang", HeroType.MARKSMAN, 92, 38);
        addEquipment(hero7, equipmentList, 1, 2, 7, 14);
        heroList.add(hero7);

        Hero hero8 = new Hero("H008", "Zhao Yun", HeroType.WARRIOR, 85, 65);
        addEquipment(hero8, equipmentList, 0, 1, 6, 19);
        heroList.add(hero8);

        Hero hero9 = new Hero("H009", "Li Bai", HeroType.ASSASSIN, 97, 42);
        addEquipment(hero9, equipmentList, 0, 2, 9, 17);
        heroList.add(hero9);

        Hero hero10 = new Hero("H010", "Mozi", HeroType.MAGE, 86, 50);
        addEquipment(hero10, equipmentList, 3, 4, 13, 15);
        heroList.add(hero10);

        Hero hero11 = new Hero("H011", "Lian Po", HeroType.TANK, 60, 95);
        addEquipment(hero11, equipmentList, 5, 6, 15, 18);
        heroList.add(hero11);

        Hero hero12 = new Hero("H012", "Cai Wenji", HeroType.SUPPORT, 45, 80);
        addEquipment(hero12, equipmentList, 10, 16, 17, 19);
        heroList.add(hero12);

        Hero hero13 = new Hero("H013", "Luban No.7", HeroType.MARKSMAN, 89, 30);
        addEquipment(hero13, equipmentList, 1, 2, 7, 11);
        heroList.add(hero13);

        Hero hero14 = new Hero("H014", "Yao", HeroType.SUPPORT, 42, 86);
        addEquipment(hero14, equipmentList, 10, 16, 17, 19);
        heroList.add(hero14);

        Hero hero15 = new Hero("H015", "Wukong", HeroType.ASSASSIN, 94, 48);
        addEquipment(hero15, equipmentList, 0, 2, 9, 17);
        heroList.add(hero15);

        Hero hero16 = new Hero("H016", "Lu Bu", HeroType.WARRIOR, 93, 70);
        addEquipment(hero16, equipmentList, 0, 1, 6, 19);
        heroList.add(hero16);

        return heroList;
    }

    public static ArrayList<Player> createSamplePlayers() {
        return createSamplePlayers(createSampleHeroes());
    }

    public static ArrayList<Player> createSamplePlayers(ArrayList<Hero> heroList) {
        ArrayList<Player> playerList = new ArrayList<Player>();

        Player player1 = new Player("P001", "Chen Yu", 12);
        player1.setUsername("player001");
        player1.setPassword("player123");
        addHeroes(player1, heroList, 0, 3, 7);
        playerList.add(player1);

        Player player2 = new Player("P002", "Lin Hao", 18);
        addHeroes(player2, heroList, 1, 10, 13);
        playerList.add(player2);

        Player player3 = new Player("P003", "Wang Lei", 22);
        addHeroes(player3, heroList, 2, 8, 14);
        playerList.add(player3);

        Player player4 = new Player("P004", "Zhao Ming", 15);
        addHeroes(player4, heroList, 4, 5, 11);
        playerList.add(player4);

        Player player5 = new Player("P005", "Liu Yan", 20);
        addHeroes(player5, heroList, 6, 12, 15);
        playerList.add(player5);

        Player player6 = new Player("P006", "Sun Jie", 17);
        addHeroes(player6, heroList, 7, 15, 0);
        playerList.add(player6);

        Player player7 = new Player("P007", "Xu Feng", 19);
        addHeroes(player7, heroList, 8, 13, 2);
        playerList.add(player7);

        Player player8 = new Player("P008", "He Tao", 13);
        addHeroes(player8, heroList, 9, 11, 3);
        playerList.add(player8);

        Player player9 = new Player("P009", "Guo Chen", 21);
        addHeroes(player9, heroList, 14, 2, 6);
        playerList.add(player9);

        Player player10 = new Player("P010", "Tang Rui", 16);
        addHeroes(player10, heroList, 5, 3, 10);
        playerList.add(player10);

        Player player11 = new Player("P011", "Zhou Ning", 23);
        addHeroes(player11, heroList, 0, 6, 12);
        playerList.add(player11);

        Player player12 = new Player("P012", "Ma Jun", 14);
        addHeroes(player12, heroList, 1, 4, 15);
        playerList.add(player12);

        Player player13 = new Player("P013", "Qin Yue", 11);
        addHeroes(player13, heroList, 2, 5, 9);
        playerList.add(player13);

        Player player14 = new Player("P014", "Fang Kai", 17);
        addHeroes(player14, heroList, 4, 7, 13);
        playerList.add(player14);

        Player player15 = new Player("P015", "Song Yi", 19);
        addHeroes(player15, heroList, 8, 10, 14);
        playerList.add(player15);

        return playerList;
    }

    public static ArrayList<Admin> createSampleAdmins() {
        ArrayList<Admin> adminList = new ArrayList<Admin>();

        Admin admin = new Admin("A001", "System Admin", "Management");
        admin.setUsername("admin");
        admin.setPassword("admin123");
        adminList.add(admin);

        return adminList;
    }

    public static ArrayList<Team> createSampleTeams() {
        return createSampleTeams(createSamplePlayers());
    }

    public static ArrayList<Team> createSampleTeams(ArrayList<Player> playerList) {
        ArrayList<Team> teamList = new ArrayList<Team>();

        Team team1 = new Team("T001", "Dragon Squad");
        addPlayers(team1, playerList, 0, 1, 2, 3, 12);
        teamList.add(team1);

        Team team2 = new Team("T002", "Phoenix Guard");
        addPlayers(team2, playerList, 4, 5, 6, 7, 13);
        teamList.add(team2);

        Team team3 = new Team("T003", "Tiger Force");
        addPlayers(team3, playerList, 8, 9, 10, 11, 14);
        teamList.add(team3);

        return teamList;
    }

    public static ArrayList<MatchRecord> createSampleMatches() {
        return createSampleMatches(createSampleTeams());
    }

    public static ArrayList<MatchRecord> createSampleMatches(ArrayList<Team> teamList) {
        ArrayList<MatchRecord> matchList = new ArrayList<MatchRecord>();

        if (teamList == null || teamList.size() < 3) {
            return matchList;
        }

        matchList.add(new MatchRecord("M001", teamList.get(0), teamList.get(1),
                MatchResult.TEAM_A_WIN, "2026-05-31"));
        matchList.add(new MatchRecord("M002", teamList.get(1), teamList.get(2),
                MatchResult.TEAM_B_WIN, "2026-06-01"));
        matchList.add(new MatchRecord("M003", teamList.get(0), teamList.get(2),
                MatchResult.DRAW, "2026-06-02"));
        matchList.add(new MatchRecord("M004", teamList.get(2), teamList.get(0),
                MatchResult.TEAM_B_WIN, "2026-06-03"));
        matchList.add(new MatchRecord("M005", teamList.get(1), teamList.get(0),
                MatchResult.TEAM_A_WIN, "2026-06-04"));
        matchList.add(new MatchRecord("M006", teamList.get(2), teamList.get(1),
                MatchResult.TEAM_A_WIN, "2026-06-05"));
        matchList.add(new MatchRecord("M007", teamList.get(0), teamList.get(1),
                MatchResult.TEAM_B_WIN, "2026-06-06"));
        matchList.add(new MatchRecord("M008", teamList.get(1), teamList.get(2),
                MatchResult.TEAM_A_WIN, "2026-06-07"));
        matchList.add(new MatchRecord("M009", teamList.get(0), teamList.get(2),
                MatchResult.NOT_PLAYED, "2026-06-08"));
        matchList.add(new MatchRecord("M010", teamList.get(2), teamList.get(0),
                MatchResult.TEAM_A_WIN, "2026-06-09"));

        return matchList;
    }

    private static void addEquipment(Hero hero, ArrayList<Equipment> equipmentList, int... indexes) {
        for (int index : indexes) {
            hero.addCompatibleEquipment(equipmentList.get(index));
        }
    }

    private static void addHeroes(Player player, ArrayList<Hero> heroList, int... indexes) {
        for (int index : indexes) {
            player.addHero(heroList.get(index));
        }
    }

    private static void addPlayers(Team team, ArrayList<Player> playerList, int... indexes) {
        for (int index : indexes) {
            team.addMember(playerList.get(index));
        }
    }
}
