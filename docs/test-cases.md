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
