# Test Cases

## Test 01: Initial Data Loading

Function tested:
`DataInitializer` sample data creation.

Input:
Run the program using:

```powershell
java -cp out Main
```

Expected output:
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

Actual output before fix:
The program crashed with `IndexOutOfBoundsException` because equipment index 20 was used.

Actual output after fix:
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

Result:
Pass.

Notes:
The bug was caused by Java `ArrayList` indexes starting from 0.

Since there were 20 equipment items, the valid indexes were 0 to 19.

I fixed the invalid index 20 manually.