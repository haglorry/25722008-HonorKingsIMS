# Test Cases
The first is the final test, and after that is the test for each service feature.
## Test: final version 
(base) PS C:\BJTU\Java\coursework\HonorKingsIMS> javac -encoding UTF-8 -d out src\Main.java src\model\*.java src\util\*.java src\service\*.java
(base) PS C:\BJTU\Java\coursework\HonorKingsIMS> java -cp out Main

Honor of Kings Information Management System
Current user: Not logged in
1. Login
2. Player Lookup
3. Team Overview
4. Hero Details
5. Equipment Statistics
6. Match History
7. Leaderboard
8. Admin Data Management
9. File Storage
10. Logout
11. Exit
    Choose an option: 1
    Username: admin
    Password: admin123
    Login successful. Welcome, System Admin (ADMIN).

Press Enter to return to the menu...

Honor of Kings Information Management System
Current user: System Admin (ADMIN)
1. Login
2. Player Lookup
3. Team Overview
4. Hero Details
5. Equipment Statistics
6. Match History
7. Leaderboard
8. Admin Data Management
9. File Storage
10. Logout
11. Exit
    Choose an option: 2

Player Lookup
1. Search by player ID
2. Search by player name
   Choose an option: 2
   Player name: Diao Chan

Player not found.

Press Enter to return to the menu...

Honor of Kings Information Management System
Current user: System Admin (ADMIN)
1. Login
2. Player Lookup
3. Team Overview
4. Hero Details
5. Equipment Statistics
6. Match History
7. Leaderboard
8. Admin Data Management
9. File Storage
10. Logout
11. Exit
    Choose an option: 4
    Hero name: Diao chan

Hero Report
ID: H002
Name: Diao Chan
Type: MAGE
Base stats:
- Attack: 90
- Defense: 40
  Compatible equipment:
- E004 - Magic Staff (MAGIC, price: 450)
- E005 - Arcane Wand (MAGIC, price: 680)
- E010 - Jungle Knife (JUNGLE, price: 350)
- E014 - Ice Scepter (MAGIC, price: 840)
  Players who own this hero:
- P002 - Lin Hao (level: 18)
- P012 - Ma Jun (level: 14)


Press Enter to return to the menu...5

Honor of Kings Information Management System
Current user: System Admin (ADMIN)
1. Login
2. Player Lookup
3. Team Overview
4. Hero Details
5. Equipment Statistics
6. Match History
7. Leaderboard
8. Admin Data Management
9. File Storage
10. Logout
11. Exit
    Choose an option: 5

Equipment Statistics Report
Equipment list ranked by usage count:
- ID: E002, Name: Battle Axe, Type: ATTACK, Price: 400, Usage count: 6
- ID: E003, Name: Hunter Bow, Type: ATTACK, Price: 520, Usage count: 6
- ID: E001, Name: Iron Sword, Type: ATTACK, Price: 250, Usage count: 6
- ID: E018, Name: Phantom Dagger, Type: ATTACK, Price: 650, Usage count: 6
- ID: E007, Name: Guardian Armor, Type: DEFENSE, Price: 720, Usage count: 4
- ID: E010, Name: Jungle Knife, Type: JUNGLE, Price: 350, Usage count: 4
- ID: E017, Name: Sun Amulet, Type: SUPPORT, Price: 460, Usage count: 4
- ID: E020, Name: Wind Treads, Type: MOVEMENT, Price: 380, Usage count: 4
- ID: E011, Name: Healing Pendant, Type: SUPPORT, Price: 280, Usage count: 3
- ID: E019, Name: Stone Plate, Type: DEFENSE, Price: 950, Usage count: 3
- ID: E008, Name: Swift Boots, Type: MOVEMENT, Price: 300, Usage count: 3
- ID: E005, Name: Arcane Wand, Type: MAGIC, Price: 680, Usage count: 2
- ID: E014, Name: Ice Scepter, Type: MAGIC, Price: 840, Usage count: 2
- ID: E004, Name: Magic Staff, Type: MAGIC, Price: 450, Usage count: 2
- ID: E009, Name: Mystic Boots, Type: MOVEMENT, Price: 320, Usage count: 2
- ID: E016, Name: Nature Cloak, Type: DEFENSE, Price: 780, Usage count: 2
- ID: E006, Name: Steel Shield, Type: DEFENSE, Price: 500, Usage count: 2
- ID: E012, Name: Thunder Blade, Type: ATTACK, Price: 800, Usage count: 2
- ID: E015, Name: Blood Spear, Type: ATTACK, Price: 900, Usage count: 1
- ID: E013, Name: Fire Tome, Type: MAGIC, Price: 760, Usage count: 0


Press Enter to return to the menu...

Honor of Kings Information Management System
Current user: System Admin (ADMIN)
1. Login
2. Player Lookup
3. Team Overview
4. Hero Details
5. Equipment Statistics
6. Match History
7. Leaderboard
8. Admin Data Management
9. File Storage
10. Logout
11. Exit
    Choose an option: 6

Match History
1. Search by player ID
2. Search by team ID
   Choose an option:

Invalid option.

Press Enter to return to the menu...

Honor of Kings Information Management System
Current user: System Admin (ADMIN)
1. Login
2. Player Lookup
3. Team Overview
4. Hero Details
5. Equipment Statistics
6. Match History
7. Leaderboard
8. Admin Data Management
9. File Storage
10. Logout
11. Exit
    Choose an option: 7

Player Leaderboard Report

Ranking by Level
Rank | Player ID | Player Name | Level | Win Rate | Match Count
1 | P011 | Zhou Ning | 23 | 50.00% | 6
2 | P003 | Wang Lei | 22 | 33.33% | 6
3 | P009 | Guo Chen | 21 | 50.00% | 6
4 | P005 | Liu Yan | 20 | 50.00% | 6
5 | P015 | Song Yi | 19 | 50.00% | 6
6 | P007 | Xu Feng | 19 | 50.00% | 6
7 | P002 | Lin Hao | 18 | 33.33% | 6
8 | P014 | Fang Kai | 17 | 50.00% | 6
9 | P006 | Sun Jie | 17 | 50.00% | 6
10 | P010 | Tang Rui | 16 | 50.00% | 6
11 | P004 | Zhao Ming | 15 | 33.33% | 6
12 | P012 | Ma Jun | 14 | 50.00% | 6
13 | P008 | He Tao | 13 | 50.00% | 6
14 | P001 | Chen Yu | 12 | 33.33% | 6
15 | P013 | Qin Yue | 11 | 33.33% | 6

Ranking by Win Rate
Rank | Player ID | Player Name | Level | Win Rate | Match Count
1 | P014 | Fang Kai | 17 | 50.00% | 6
2 | P009 | Guo Chen | 21 | 50.00% | 6
3 | P008 | He Tao | 13 | 50.00% | 6
4 | P005 | Liu Yan | 20 | 50.00% | 6
5 | P012 | Ma Jun | 14 | 50.00% | 6
6 | P015 | Song Yi | 19 | 50.00% | 6
7 | P006 | Sun Jie | 17 | 50.00% | 6
8 | P010 | Tang Rui | 16 | 50.00% | 6
9 | P007 | Xu Feng | 19 | 50.00% | 6
10 | P011 | Zhou Ning | 23 | 50.00% | 6
11 | P001 | Chen Yu | 12 | 33.33% | 6
12 | P002 | Lin Hao | 18 | 33.33% | 6
13 | P013 | Qin Yue | 11 | 33.33% | 6
14 | P003 | Wang Lei | 22 | 33.33% | 6
15 | P004 | Zhao Ming | 15 | 33.33% | 6

Ranking by Match Count
Rank | Player ID | Player Name | Level | Win Rate | Match Count
1 | P001 | Chen Yu | 12 | 33.33% | 6
2 | P014 | Fang Kai | 17 | 50.00% | 6
3 | P009 | Guo Chen | 21 | 50.00% | 6
4 | P008 | He Tao | 13 | 50.00% | 6
5 | P002 | Lin Hao | 18 | 33.33% | 6
6 | P005 | Liu Yan | 20 | 50.00% | 6
7 | P012 | Ma Jun | 14 | 50.00% | 6
8 | P013 | Qin Yue | 11 | 33.33% | 6
9 | P015 | Song Yi | 19 | 50.00% | 6
10 | P006 | Sun Jie | 17 | 50.00% | 6
11 | P010 | Tang Rui | 16 | 50.00% | 6
12 | P003 | Wang Lei | 22 | 33.33% | 6
13 | P007 | Xu Feng | 19 | 50.00% | 6
14 | P004 | Zhao Ming | 15 | 33.33% | 6
15 | P011 | Zhou Ning | 23 | 50.00% | 6


Team Leaderboard Report

Ranking by Average Level
Rank | Team ID | Team Name | Average Level | Win Rate | Match Count
1 | T003 | Tiger Force | 18.60 | 50.00% | 6
2 | T002 | Phoenix Guard | 17.20 | 50.00% | 6
3 | T001 | Dragon Squad | 15.60 | 33.33% | 6

Ranking by Win Rate
Rank | Team ID | Team Name | Average Level | Win Rate | Match Count
1 | T002 | Phoenix Guard | 17.20 | 50.00% | 6
2 | T003 | Tiger Force | 18.60 | 50.00% | 6
3 | T001 | Dragon Squad | 15.60 | 33.33% | 6

Ranking by Match Count
Rank | Team ID | Team Name | Average Level | Win Rate | Match Count
1 | T001 | Dragon Squad | 15.60 | 33.33% | 6
2 | T002 | Phoenix Guard | 17.20 | 50.00% | 6
3 | T003 | Tiger Force | 18.60 | 50.00% | 6



Press Enter to return to the menu...

Honor of Kings Information Management System
Current user: System Admin (ADMIN)
1. Login
2. Player Lookup
3. Team Overview
4. Hero Details
5. Equipment Statistics
6. Match History
7. Leaderboard
8. Admin Data Management
9. File Storage
10. Logout
11. Exit
    Choose an option: 8

Admin Data Management
1. Manage Players
2. Manage Heroes
3. Manage Equipment
4. Manage Teams
5. Manage Match Records
6. Back to Main Menu
   Choose an option: 1

Player Management
1. Add
2. Delete
3. Update
4. Back
   Choose an option: 1
   Player ID: 12001
   Name: Tom
   Level: 12
   Username (optional): smoggy
   Password (optional): 1234
   Player added successfully.

Press Enter to return to the menu...

Player Management
1. Add
2. Delete
3. Update
4. Back
   Choose an option: 4

Admin Data Management
1. Manage Players
2. Manage Heroes
3. Manage Equipment
4. Manage Teams
5. Manage Match Records
6. Back to Main Menu
   Choose an option: 6

Press Enter to return to the menu...

Honor of Kings Information Management System
Current user: System Admin (ADMIN)
1. Login
2. Player Lookup
3. Team Overview
4. Hero Details
5. Equipment Statistics
6. Match History
7. Leaderboard
8. Admin Data Management
9. File Storage
10. Logout
11. Exit
    Choose an option: 9

File Storage
1. Save system summary
2. Save players to CSV
3. Load players from CSV
4. Back to main menu
   Choose an option: 2
   Players saved successfully. Exported 16 players.

Press Enter to return to the menu...

Honor of Kings Information Management System
Current user: System Admin (ADMIN)
1. Login
2. Player Lookup
3. Team Overview
4. Hero Details
5. Equipment Statistics
6. Match History
7. Leaderboard
8. Admin Data Management
9. File Storage
10. Logout
11. Exit
    Choose an option: 10
    Logged out successfully.

Press Enter to return to the menu...

Honor of Kings Information Management System
Current user: Not logged in
1. Login
2. Player Lookup
3. Team Overview
4. Hero Details
5. Equipment Statistics
6. Match History
7. Leaderboard
8. Admin Data Management
9. File Storage
10. Logout
11. Exit
    Choose an option: 11
    Goodbye.

## Test 01: Initial Data Loading

### Function Tested

`DataInitializer` sample data creation.

### Input

Run the program using:

```powershell
java -cp out Main
```

### Expected Output

The program should load the initial dataset and display:

```text
Honor of Kings Information Management System
Project started successfully.

Initial data loaded successfully.
Equipment count: 20
Hero count: 16
Player count: 12
Team count: 3
Match record count: 10
```

### Actual Output Before Fix

The program crashed with `IndexOutOfBoundsException` because equipment index `20` was used.

### Actual Output After Fix

The program displayed:

```text
Honor of Kings Information Management System
Project started successfully.

Initial data loaded successfully.
Equipment count: 20
Hero count: 16
Player count: 12
Team count: 3
Match record count: 10
```

### Result

Pass.

### Notes

The bug was caused by Java `ArrayList` indexes starting from `0`.

Since there were 20 equipment items, the valid indexes were `0` to `19`.

I fixed the invalid index `20` manually.

---

## Test 02: GameDataManager Data Loading

### Function Tested

`GameDataManager` loading data from `DataInitializer`.

### Input

Run the program using:

```powershell
java -cp out Main
```

### Expected Output

The program should display the number of players, heroes, equipment items, teams, and match records.

Expected data counts:

```text
Players: 12
Heroes: 16
Equipment: 20
Teams: 3
Match records: 10
```

### Actual Output

The program displayed:

```text
Honor of Kings Information Management System
GameDataManager test started.

Players: 12
Heroes: 16
Equipment: 20
Teams: 3
Match records: 10
```

### Result

Pass.

### Notes

During compilation, I found that `GameDataManager` did not have a `getEquipmentList()` method, but `Main.java` called that method.

I fixed this by adding `getEquipmentList()` to `GameDataManager.java`.

The player search test returned `null`, which means the tested player name probably did not exist in the sample dataset. This was not a crash. I need to use an existing player name for later search testing.


---

## Test 03: PlayerService Player Lookup

### Function Tested

`PlayerService` player lookup by ID and name.

### Input

Run the program using:

```powershell
java -cp out Main
```

Test data:

```text
P001
Liu Yan
```

The temporary `Main.java` file was changed to call `PlayerService` methods for testing player lookup by ID and name.

### Expected Output

The program should display player information, including:

* player ID
* player name
* team information
* level
* owned heroes
* each hero's compatible equipment

The program should not crash when generating the player report.

### Actual Output 1

The program displayed:

```text
Honor of Kings Information Management System
PlayerService test started.

Player Report
ID: P001
Name: Chen Yu
Team: T001 - Dragon Squad
Level: 12
Owned heroes:
- H001 - Arthur (WARRIOR)
  Compatible equipment:
  - E001 - Iron Sword (ATTACK, price: 250)
  - E002 - Battle Axe (ATTACK, price: 400)
  - E009 - Mystic Boots (MOVEMENT, price: 320)
  - E019 - Stone Plate (DEFENSE, price: 950)
- H004 - Hou Yi (MARKSMAN)
  Compatible equipment:
  - E002 - Battle Axe (ATTACK, price: 400)
  - E003 - Hunter Bow (ATTACK, price: 520)
  - E008 - Swift Boots (MOVEMENT, price: 300)
  - E012 - Thunder Blade (ATTACK, price: 800)
```

### Actual Output 2

The program displayed:

```text
Honor of Kings Information Management System
PlayerService test started.

Player Report
ID: P005
Name: Liu Yan
Team: T002 - Phoenix Guard
Level: 20
Owned heroes:
- H007 - Sun Shangxiang (MARKSMAN)
  Compatible equipment:
  - E002 - Battle Axe (ATTACK, price: 400)
  - E003 - Hunter Bow (ATTACK, price: 520)
  - E008 - Swift Boots (MOVEMENT, price: 300)
  - E015 - Blood Spear (ATTACK, price: 900)
- H013 - Luban No.7 (MARKSMAN)
  Compatible equipment:
  - E002 - Battle Axe (ATTACK, price: 400)
  - E003 - Hunter Bow (ATTACK, price: 520)
  - E008 - Swift Boots (MOVEMENT, price: 300)
  - E012 - Thunder Blade (ATTACK, price: 800)
```

### Result

Pass.

### Notes

`PlayerService` successfully found existing players and generated readable player reports.

The player lookup logic is inside `PlayerService`, not directly inside `Main.java`.

The temporary `Main.java` file was only used to test this feature. The final `Main.java` will be changed into a console menu controller later.

The report does not display win rate yet because the current `Player` class does not expose a win-rate field or getter. This will be improved later when refining the `Player` model and leaderboard-related features.

or win rate are not displayed, it is because the current Team model does not fully expose those values yet. This will be improved later when match history and leaderboard features are refined.

---

## Test 04: TeamService Team Overview

### Function Tested

`TeamService` team lookup and team overview report generation.

### Input

Run the program using:

```powershell
java -cp out Main
```

Test data:

```text
Search by ID: T001
Search by name: Phoenix Guard
```

The temporary `Main.java` file was changed to call `TeamService` methods for testing team lookup by ID and name.

### Expected Output

The program should display team information, including:

* team ID
* team name
* all members
* average level
* top player
* total matches if available
* win rate if available

The program should not crash when generating the team report.

### Actual Output

The program displayed:

```text
Honor of Kings Information Management System
TeamService test started.

Team Report
ID: T001
Name: Dragon Squad
Members:
- P001 - Chen Yu (level: 12)
- P002 - Lin Hao (level: 18)
- P003 - Wang Lei (level: 22)
- P004 - Zhao Ming (level: 15)
Average level: 16.75
Top player: P003 - Wang Lei (level: 22)


Team Report
ID: T002
Name: Phoenix Guard
Members:
- P005 - Liu Yan (level: 20)
- P006 - Sun Jie (level: 17)
- P007 - Xu Feng (level: 19)
- P008 - He Tao (level: 13)
Average level: 17.25
Top player: P005 - Liu Yan (level: 20)
```

### Result

Pass.

### Notes

`TeamService` successfully found teams by ID and name and generated readable team overview reports.

The report displayed team ID, team name, all members, average level, and top player.

The team overview logic is inside `TeamService`, not directly inside `Main.java`.

The temporary `Main.java` file was only used to test this feature. The final `Main.java` will be changed into a console menu controller later.

Total matches and win rate are not displayed yet because the current `Team` model does not fully expose those values. This will be improved later when match history and leaderboard features are refined.

---

## Test 05: HeroService Hero Details

### Function Tested

`HeroService` hero lookup by name and hero detail report generation.

### Input

Run the program using:

```powershell
java -cp out Main
```

Test data:

```text
Search by name: Diao Chan
Search by name: Arthur
```

The temporary `Main.java` file was changed to call `HeroService` methods for testing hero lookup by name.

### Expected Output

The program should display hero information, including:

* hero ID
* hero name
* hero type
* base stats
* compatible equipment
* players who own this hero

The program should not crash when generating the hero report.

### Actual Output

The program displayed:

```text
Honor of Kings Information Management System
HeroService test started.

Hero Report
ID: H002
Name: Diao Chan
Type: MAGE
Base stats:
- Attack: 90
- Defense: 40
Compatible equipment:
- E004 - Magic Staff (MAGIC, price: 450)
- E005 - Arcane Wand (MAGIC, price: 680)
- E010 - Jungle Knife (JUNGLE, price: 350)
- E014 - Ice Scepter (MAGIC, price: 840)
Players who own this hero:
- P002 - Lin Hao (level: 18)
- P012 - Ma Jun (level: 14)


Hero Report
ID: H001
Name: Arthur
Type: WARRIOR
Base stats:
- Attack: 78
- Defense: 72
Compatible equipment:
- E001 - Iron Sword (ATTACK, price: 250)
- E002 - Battle Axe (ATTACK, price: 400)
- E009 - Mystic Boots (MOVEMENT, price: 320)
- E019 - Stone Plate (DEFENSE, price: 950)
Players who own this hero:
- P001 - Chen Yu (level: 12)
- P011 - Zhou Ning (level: 23)
```

### Result

Pass.

### Notes

`HeroService` successfully found existing heroes by name and generated readable hero detail reports.

The report displayed hero ID, hero name, hero type, base stats, compatible equipment, and players who own the hero.

The hero detail logic is inside `HeroService`, not directly inside `Main.java`.

The temporary `Main.java` file was only used to test this feature. The final `Main.java` will be changed into a console menu controller later.

Health is not displayed yet because the current `Hero` model does not appear to expose a health getter. This can be improved later if the hero model is refined.

---

## Test 06: EquipmentService Equipment Statistics

### Function Tested

`EquipmentService` equipment statistics and ranking by usage count.

### Input

Run the program using:

```powershell
java -cp out Main
```

The temporary `Main.java` file was changed to call `EquipmentService.getEquipmentStatisticsReport()` for testing.

### Ranking Formula

Equipment usage count = number of heroes whose compatible equipment list contains this equipment.

### Ranking Rule

Equipment with a higher usage count is ranked first.

If two equipment items have the same usage count, they are sorted alphabetically by equipment name.

### Expected Output

The program should display an equipment statistics report containing:

* equipment ID
* equipment name
* equipment type
* price
* usage count

The program should not crash when generating the equipment statistics report.

### Actual Output

The program displayed:

```text
Equipment Statistics Report
Equipment list ranked by usage count:
- ID: E002, Name: Battle Axe, Type: ATTACK, Price: 400, Usage count: 6
- ID: E003, Name: Hunter Bow, Type: ATTACK, Price: 520, Usage count: 6
- ID: E001, Name: Iron Sword, Type: ATTACK, Price: 250, Usage count: 6
- ID: E018, Name: Phantom Dagger, Type: ATTACK, Price: 650, Usage count: 6
- ID: E007, Name: Guardian Armor, Type: DEFENSE, Price: 720, Usage count: 4
- ID: E010, Name: Jungle Knife, Type: JUNGLE, Price: 350, Usage count: 4
- ID: E017, Name: Sun Amulet, Type: SUPPORT, Price: 460, Usage count: 4
- ID: E020, Name: Wind Treads, Type: MOVEMENT, Price: 380, Usage count: 4
- ID: E011, Name: Healing Pendant, Type: SUPPORT, Price: 280, Usage count: 3
- ID: E019, Name: Stone Plate, Type: DEFENSE, Price: 950, Usage count: 3
- ID: E008, Name: Swift Boots, Type: MOVEMENT, Price: 300, Usage count: 3
- ID: E005, Name: Arcane Wand, Type: MAGIC, Price: 680, Usage count: 2
- ID: E014, Name: Ice Scepter, Type: MAGIC, Price: 840, Usage count: 2
- ID: E004, Name: Magic Staff, Type: MAGIC, Price: 450, Usage count: 2
- ID: E009, Name: Mystic Boots, Type: MOVEMENT, Price: 320, Usage count: 2
- ID: E016, Name: Nature Cloak, Type: DEFENSE, Price: 780, Usage count: 2
- ID: E006, Name: Steel Shield, Type: DEFENSE, Price: 500, Usage count: 2
- ID: E012, Name: Thunder Blade, Type: ATTACK, Price: 800, Usage count: 2
- ID: E015, Name: Blood Spear, Type: ATTACK, Price: 900, Usage count: 1
- ID: E013, Name: Fire Tome, Type: MAGIC, Price: 760, Usage count: 0
```

### Result

Pass.

### Notes

`EquipmentService` successfully generated an equipment statistics report.

The equipment statistics logic is inside `EquipmentService`, not directly inside `Main.java`.

The ranking formula is clearly defined as usage count based on hero-compatible equipment lists.

The temporary `Main.java` file was only used to test this feature. The final `Main.java` will be changed into a console menu controller later.

---

## Test 07: MatchService Match History

### Function Tested

`MatchService` match history lookup by player and team.

### Input

Run the program using:

```powershell
java -cp out Main
```

Test data:

```text
Player ID: P001
Team ID: T001
```

The temporary `Main.java` file was changed to call `MatchService` methods for testing player match history and team match history.

### Expected Output

The program should display match history information, including:

* match ID
* date
* teams
* opponent
* result
* participants
* hero pick information if available

The program should not crash when generating player or team match history reports.

### Actual Output

The program displayed a player match history report for `P001 - Chen Yu` and a team match history report for `T001 - Dragon Squad`.

Example output:

```text
Honor of Kings Information Management System
MatchService test started.

Player Match History Report
Player: P001 - Chen Yu
Team: T001 - Dragon Squad
Matches:
- Match ID: M001
  Date: 2026-05-31
  Teams: T001 - Dragon Squad vs T002 - Phoenix Guard
  Opponent: T002 - Phoenix Guard
  Result: TEAM_A_WIN
  Participants:
  - Team A: P001 - Chen Yu, P002 - Lin Hao, P003 - Wang Lei, P004 - Zhao Ming
  - Team B: P005 - Liu Yan, P006 - Sun Jie, P007 - Xu Feng, P008 - He Tao
  Heroes picked: Not available in the current match model.
  Player owned heroes (not match picks):
  - Team A: P001 - Chen Yu: H001 - Arthur, H004 - Hou Yi; P002 - Lin Hao: H002 - Diao Chan, H011 - Lian Po
  - Team B: P005 - Liu Yan: H007 - Sun Shangxiang, H013 - Luban No.7; P006 - Sun Jie: H008 - Zhao Yun, H016 - Lu Bu
```

The report also displayed more matches for `P001`, including `M003`, `M004`, `M005`, `M007`, `M009`, and `M010`.

The team match history report for `T001 - Dragon Squad` also displayed the related matches and their opponents, results, participants, and available hero information.

### Result

Pass.

### Notes

`MatchService` successfully generated match history reports for both a player and a team.

The match history logic is inside `MatchService`, not directly inside `Main.java`.

The temporary `Main.java` file was only used to test this feature. The final `Main.java` will be changed into a console menu controller later.

The current `MatchRecord` model does not store actual hero picks. Therefore, the report clearly states that hero picks are not available and shows player-owned heroes separately as “not match picks.”

This is acceptable at this stage because the program should not invent match pick data that is not stored in the model.

---

## Test 08: LeaderboardService Ranking

### Function Tested

`LeaderboardService` player and team leaderboard ranking.

### Input

Run the program using:

```powershell
java -cp out Main
```

The temporary `Main.java` file was changed to call `LeaderboardService` methods for testing player and team leaderboard reports.

### Ranking Rules

Player leaderboard supports:

* ranking by level
* ranking by win rate
* ranking by match count

Team leaderboard supports:

* ranking by average level
* ranking by win rate
* ranking by match count

Tie handling:

If two players or two teams have the same ranking value, they are sorted by name in alphabetical order.

### Expected Output

The program should display:

* player leaderboard report
* team leaderboard report
* ranking by level or average level
* ranking by win rate
* ranking by match count
* player/team ID
* player/team name
* win rate
* match count

The program should not crash when generating leaderboard reports.

### Actual Output

The program displayed:

```text
Player Leaderboard Report

Ranking by Level
Rank | Player ID | Player Name | Level | Win Rate | Match Count
1 | P011 | Zhou Ning | 23 | 50.00% | 6
2 | P003 | Wang Lei | 22 | 33.33% | 6
3 | P009 | Guo Chen | 21 | 50.00% | 6
4 | P005 | Liu Yan | 20 | 50.00% | 6
5 | P007 | Xu Feng | 19 | 50.00% | 6
6 | P002 | Lin Hao | 18 | 33.33% | 6
7 | P006 | Sun Jie | 17 | 50.00% | 6
8 | P010 | Tang Rui | 16 | 50.00% | 6
9 | P004 | Zhao Ming | 15 | 33.33% | 6
10 | P012 | Ma Jun | 14 | 50.00% | 6
11 | P008 | He Tao | 13 | 50.00% | 6
12 | P001 | Chen Yu | 12 | 33.33% | 6

Ranking by Win Rate
Rank | Player ID | Player Name | Level | Win Rate | Match Count
1 | P009 | Guo Chen | 21 | 50.00% | 6
2 | P008 | He Tao | 13 | 50.00% | 6
3 | P005 | Liu Yan | 20 | 50.00% | 6
4 | P012 | Ma Jun | 14 | 50.00% | 6
5 | P006 | Sun Jie | 17 | 50.00% | 6
6 | P010 | Tang Rui | 16 | 50.00% | 6
7 | P007 | Xu Feng | 19 | 50.00% | 6
8 | P011 | Zhou Ning | 23 | 50.00% | 6
9 | P001 | Chen Yu | 12 | 33.33% | 6
10 | P002 | Lin Hao | 18 | 33.33% | 6
11 | P003 | Wang Lei | 22 | 33.33% | 6
12 | P004 | Zhao Ming | 15 | 33.33% | 6

Ranking by Match Count
Rank | Player ID | Player Name | Level | Win Rate | Match Count
1 | P001 | Chen Yu | 12 | 33.33% | 6
2 | P009 | Guo Chen | 21 | 50.00% | 6
3 | P008 | He Tao | 13 | 50.00% | 6
4 | P002 | Lin Hao | 18 | 33.33% | 6
5 | P005 | Liu Yan | 20 | 50.00% | 6
6 | P012 | Ma Jun | 14 | 50.00% | 6
7 | P006 | Sun Jie | 17 | 50.00% | 6
8 | P010 | Tang Rui | 16 | 50.00% | 6
9 | P003 | Wang Lei | 22 | 33.33% | 6
10 | P007 | Xu Feng | 19 | 50.00% | 6
11 | P004 | Zhao Ming | 15 | 33.33% | 6
12 | P011 | Zhou Ning | 23 | 50.00% | 6


Team Leaderboard Report

Ranking by Average Level
Rank | Team ID | Team Name | Average Level | Win Rate | Match Count
1 | T003 | Tiger Force | 18.50 | 50.00% | 6
2 | T002 | Phoenix Guard | 17.25 | 50.00% | 6
3 | T001 | Dragon Squad | 16.75 | 33.33% | 6

Ranking by Win Rate
Rank | Team ID | Team Name | Average Level | Win Rate | Match Count
1 | T002 | Phoenix Guard | 17.25 | 50.00% | 6
2 | T003 | Tiger Force | 18.50 | 50.00% | 6
3 | T001 | Dragon Squad | 16.75 | 33.33% | 6

Ranking by Match Count
Rank | Team ID | Team Name | Average Level | Win Rate | Match Count
1 | T001 | Dragon Squad | 16.75 | 33.33% | 6
2 | T002 | Phoenix Guard | 17.25 | 50.00% | 6
3 | T003 | Tiger Force | 18.50 | 50.00% | 6
```

### Result

Pass.

### Notes

`LeaderboardService` successfully generated player and team leaderboard reports.

The player leaderboard supports ranking by level, win rate, and match count.

The team leaderboard supports ranking by average level, win rate, and match count.

The tie handling rule is alphabetical order by player or team name when the ranking value is the same.

The leaderboard logic is inside `LeaderboardService`, not directly inside `Main.java`.

The temporary `Main.java` file was only used to test this feature. The final `Main.java` will be changed into a console menu controller later.

---

## Test 09: AuthenticationService Login and Role Checking

### Function Tested

`AuthenticationService` Admin login, Player login, logout, and role checking.

### Input

Run the program using:

```powershell
java -cp out Main
```

Test accounts:

```text
Admin username: admin
Admin password: admin123

Player username: player001
Player password: player123

Wrong password test:
username: admin
password: wrongpassword
```

The temporary `Main.java` file was changed to call `AuthenticationService` methods for testing login and role checking.

### Expected Output

The program should show:

* Admin login succeeds with the correct Admin username and password.
* `isAdmin()` returns `true` for Admin.
* `isPlayer()` returns `false` for Admin.
* After logout, `isLoggedIn()` returns `false`.
* Player login succeeds with the correct Player username and password.
* `isAdmin()` returns `false` for Player.
* `isPlayer()` returns `true` for Player.
* Login fails when the password is wrong.

### Actual Output

The program displayed:

```text
Honor of Kings Information Management System
AuthenticationService test started.

Admin login success: true
Is admin: true
Is player: false
After logout, logged in: false
Player login success: true
Is admin: false
Is player: true
Wrong password login success: false
```

### Result

Pass.

### Notes

`AuthenticationService` successfully handled Admin login, Player login, logout, and role checking.

The login validation logic is inside `AuthenticationService`, not directly inside `Main.java`.

The temporary `Main.java` file was only used to test this feature. The final `Main.java` will be changed into a console menu controller later.

The current login system uses simple sample usernames and passwords for coursework testing. It is not intended to be a secure real-world authentication system.

---

## Test 10: ManagementService Admin Data Management

### Function Tested

`ManagementService` Admin-only data management permission checking and player deletion.

### Input

Run the program using:

```powershell
java -cp out Main
```

Test actions:

```text
1. Try to delete player P001 without login.
2. Login as Player using player001 / player123 and try to delete player P001.
3. Login as Admin using admin / admin123 and delete player P012.
```

The temporary `Main.java` file was changed to call `ManagementService` methods for testing Admin-only permissions.

### Expected Output

The program should show:

* Deleting a player without login should fail.
* Deleting a player as a Player user should fail.
* Deleting a player as an Admin user should succeed.
* The player count should decrease after successful Admin deletion.
* The program should not crash.

### Actual Output

The program displayed:

```text
Honor of Kings Information Management System
ManagementService test started.

Try delete player without login:
false
Message: Access denied. Admin only.

Try delete player as Player:
false
Message: Access denied. Admin only.

Try delete player as Admin:
true
Message: Player deleted successfully.
Remaining players: 11
```

### Result

Pass.

### Notes

`ManagementService` successfully restricted data management functions to Admin users.

The permission check is inside `ManagementService`, not directly inside `Main.java`.

The temporary `Main.java` file was only used to test this feature. The final `Main.java` will be changed into a console menu controller later.

This test confirms that Admin data management rules work for player deletion. Other add/delete methods follow the same Admin-only structure.


---

## Test 11: Final Main Menu Integration

### Function Tested

Final `Main.java` console menu integration.

### Input

Run the program using:

```powershell
java -cp out Main
```

Tested menu flows:

```text
1. Login with wrong username/password.
2. Player Lookup by player ID.
3. Player Lookup with wrong input type.
4. Team Overview by team ID.
5. Equipment Statistics menu option.
6. Return to main menu after each feature.
```

### Expected Output

The program should:

* Display the main menu.
* Show current user status.
* Handle failed login without crashing.
* Allow player lookup through `PlayerService`.
* Show a friendly message when a player is not found.
* Allow team overview through `TeamService`.
* Allow access to equipment statistics through `EquipmentService`.
* Return to the main menu after each feature.
* Keep business logic inside service classes instead of directly inside `Main.java`.

### Actual Output

The program displayed the main menu:

```text
Honor of Kings Information Management System
Current user: Not logged in
1. Login
2. Player Lookup
3. Team Overview
4. Hero Details
5. Equipment Statistics
6. Match History
7. Leaderboard
8. Admin Data Management
9. Logout
10. Exit
Choose an option:
```

Failed login test:

```text
Choose an option: 1
Username: Harry
Password: harry0505hhr
Login failed. Please check your username and password.
```

Player lookup with wrong ID input:

```text
Choose an option: 2

Player Lookup
1. Search by player ID
2. Search by player name
Choose an option: 1
Player ID: Lin Hao

Player not found.
```

Player lookup with valid player ID:

```text
Choose an option: 2

Player Lookup
1. Search by player ID
2. Search by player name
Choose an option: 1
Player ID: P002

Player Report
ID: P002
Name: Lin Hao
Team: T001 - Dragon Squad
Level: 18
Owned heroes:
- H002 - Diao Chan (MAGE)
  Compatible equipment:
  - E004 - Magic Staff (MAGIC, price: 450)
  - E005 - Arcane Wand (MAGIC, price: 680)
  - E010 - Jungle Knife (JUNGLE, price: 350)
  - E014 - Ice Scepter (MAGIC, price: 840)
- H011 - Lian Po (TANK)
  Compatible equipment:
  - E006 - Steel Shield (DEFENSE, price: 500)
  - E007 - Guardian Armor (DEFENSE, price: 720)
  - E016 - Nature Cloak (DEFENSE, price: 780)
  - E019 - Stone Plate (DEFENSE, price: 950)
```

Team overview test:

```text
Choose an option: 3

Team Overview
1. Search by team ID
2. Search by team name
Choose an option: 1
Team ID: T002

Team Report
ID: T002
Name: Phoenix Guard
Members:
- P005 - Liu Yan (level: 20)
- P006 - Sun Jie (level: 17)
- P007 - Xu Feng (level: 19)
- P008 - He Tao (level: 13)
Average level: 17.25
Win rate: 50.0
Top player: P005 - Liu Yan (level: 20)
```

### Result

Pass.

### Notes

The final `Main.java` successfully works as a console menu controller.

It calls existing service classes instead of directly implementing business logic.

The menu can return after each feature using the “Press Enter to return to the menu” flow.

The failed login and player-not-found cases were handled without crashing.

This test only records selected representative menu flows. Individual service features were already tested in earlier test cases.



## Test 12: Updated Dataset Minimum Requirements

### Function Tested

Initial dataset compliance with coursework minimum dataset requirements.

### Input

Compile and run the project after updating `DataInitializer.java`.

```powershell
javac -d out src\Main.java src\model\*.java src\util\*.java src\service\*.java
java -cp out Main
Expected Output
```

The dataset should meet the coursework minimum requirements:

At least 3 teams.
Each team should have at least 5 players.
At least 10 players.
Each player should own at least 3 heroes.
At least 15 heroes.
Each hero should have at least 2 compatible equipment items.
At least 20 equipment items.
At least 10 match records.
Actual Output

After updating DataInitializer.java, the verified dataset counts were:
```
Teams: 3
Players: 15
Team members: 5 per team
Heroes: 16
Hero equipment links: 4 per hero
Equipment: 20
Match records: 10
Result
```

Pass.

Notes

The dataset was updated because the earlier version had 12 players, 3 teams with 4 members each, and players owned only 2 heroes.

The updated version satisfies the coursework minimum dataset requirements.

Only DataInitializer.java was changed. No service logic, menu code, model classes, file I/O, or database code was changed.

---

## Test 13: File Storage Menu Integration

### Function Tested

Final `Main.java` menu integration for `FileStorageService`.

### Input

Run the program using:

```powershell
java -cp out Main
```

Tested menu flow:

```text
9  -> File Storage
1  -> Save system summary

9  -> File Storage
2  -> Save players to CSV

9  -> File Storage
3  -> Load players from CSV

11 -> Exit
```

### Expected Output

The program should:

* display the final main menu
* open the File Storage submenu
* save the system summary successfully
* save player data to CSV successfully
* load player data from CSV without crashing
* skip duplicate player IDs when loading the same CSV file
* return to the main menu after each operation
* exit successfully when option `11` is selected

### Actual Output

The program displayed:

```text
Honor of Kings Information Management System
Current user: Not logged in
1. Login
2. Player Lookup
3. Team Overview
4. Hero Details
5. Equipment Statistics
6. Match History
7. Leaderboard
8. Admin Data Management
9. File Storage
10. Logout
11. Exit
Choose an option: 9

File Storage
1. Save system summary
2. Save players to CSV
3. Load players from CSV
4. Back to main menu
Choose an option: 1
System summary saved successfully.

Press Enter to return to the menu...

Honor of Kings Information Management System
Current user: Not logged in
1. Login
2. Player Lookup
3. Team Overview
4. Hero Details
5. Equipment Statistics
6. Match History
7. Leaderboard
8. Admin Data Management
9. File Storage
10. Logout
11. Exit
Choose an option: 9

File Storage
1. Save system summary
2. Save players to CSV
3. Load players from CSV
4. Back to main menu
Choose an option: 2
Players saved successfully. Exported 15 players.

Press Enter to return to the menu...

Honor of Kings Information Management System
Current user: Not logged in
1. Login
2. Player Lookup
3. Team Overview
4. Hero Details
5. Equipment Statistics
6. Match History
7. Leaderboard
8. Admin Data Management
9. File Storage
10. Logout
11. Exit
Choose an option: 9

File Storage
1. Save system summary
2. Save players to CSV
3. Load players from CSV
4. Back to main menu
Choose an option: 3
Loaded 0 players from CSV. Skipped 15 rows.

Press Enter to return to the menu...

Honor of Kings Information Management System
Current user: Not logged in
1. Login
2. Player Lookup
3. Team Overview
4. Hero Details
5. Equipment Statistics
6. Match History
7. Leaderboard
8. Admin Data Management
9. File Storage
10. Logout
11. Exit
Choose an option: 11
Goodbye.
```

### Result

Pass.

### Notes

The final menu successfully integrates `FileStorageService`.

The File Storage submenu can save a system summary, save players to CSV, and load players from CSV.

Loading the same CSV file back into the current in-memory data skipped 15 duplicate player rows. This is expected because the 15 players already existed in `GameDataManager`.

`Main.java` only handles menu flow, user input, and printed messages. The file reading and writing logic remains inside `FileStorageService`.

The generated files are stored in the `data` folder.
