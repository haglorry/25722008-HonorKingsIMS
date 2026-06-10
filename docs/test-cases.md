# Test Cases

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