# AI-Assisted Honor of Kings Information Management System

## 1. Project Overview

This project is a Java console-based information management system for Honor of Kings.

The system manages:

* players
* admins
* heroes
* equipment
* teams
* match records

It supports:

* player lookup
* team overview
* hero details
* equipment statistics
* match history
* leaderboard ranking
* admin/player authentication
* admin data management
* basic file storage

The project was developed as an AI-assisted Java OOP coursework project. AI tools were used for selected planning, implementation, review, and documentation tasks, but I manually checked, tested, and committed the final work step by step.

The final program uses a simple layered structure:

```text
src/
  Main.java
  model/
  service/
  util/
docs/
ai/
data/
```

`Main.java` works as the console menu controller. Business logic is placed in service classes.

---

## 2. How to Run

### 2.1 Requirements

You need:

* Java JDK installed
* PowerShell or another terminal
* The project folder opened at the repository root

Example project path:

```powershell
C:\BJTU\Java\coursework\HonorKingsIMS
```

### 2.2 Compile

Run this command from the project root:

```powershell
javac -d out src\Main.java src\model\*.java src\util\*.java src\service\*.java
```

### 2.3 Run

Run:

```powershell
java -cp out Main
```

The program will show the main console menu:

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
```
```test
If you want to test the function of admin management, you can use "admmin" as a username, and the password is "admin123", 
then, you can change the data, add, delete and update.
```

### 2.4 File Storage Output

The File Storage menu uses these default file paths:

```text
data/system-summary.txt
data/players.csv
```

If these files do not exist, the program can create them when saving.

---

## 3. Default Login Accounts

### Admin Account

```text
Username: admin
Password: admin123
```

Admin users can access Admin Data Management features.

### Player Account

```text
Username: player001
Password: player123
```

Player users can log in and access public information features.

This login system is simple and is used for coursework demonstration only.

---

## 4. Implemented Features

### 4.1 Player Lookup

Users can search players by ID or name.

The player report displays:

* player ID
* player name
* team
* level
* owned heroes
* compatible equipment for each owned hero

Example test data:

```text
P002
Lin Hao
```

### 4.2 Team Overview

Users can search teams by ID or name.

The team report displays:

* team ID
* team name
* team members
* average level
* win rate
* top player

Example test data:

```text
T002
Phoenix Guard
```

### 4.3 Hero Details

Users can search heroes by name.

The hero report displays:

* hero ID
* hero name
* hero type
* base stats
* compatible equipment
* players who own the hero

Example test data:

```text
Diao Chan
Arthur
```

### 4.4 Equipment Statistics

The system ranks equipment by usage count.

Formula:

```text
Equipment usage count = number of heroes whose compatible equipment list contains this equipment
```

Ranking rule:

```text
Higher usage count comes first.
If usage count is the same, equipment is sorted alphabetically by name.
```

### 4.5 Match History

The system can show match history for players and teams.

The match history report displays available information such as:

* match ID
* date
* teams
* opponent
* result
* participants

The current `MatchRecord` model does not store true hero picks. The report clearly states this instead of inventing data.

### 4.6 Leaderboard

The system supports player and team leaderboard reports.

Player leaderboard supports ranking by:

* level
* win rate
* match count

Team leaderboard supports ranking by:

* average level
* win rate
* match count

Tie handling:

```text
If two players or teams have the same ranking value, sort by name alphabetically.
```

### 4.7 Authentication

The system supports:

* Admin login
* Player login
* logout
* current user tracking
* Admin role checking
* Player role checking

### 4.8 Admin Data Management

Admin users can perform data management operations through `ManagementService`.

The service supports add and delete methods for:

* players
* heroes
* equipment
* teams
* match records

The final console menu includes Admin Data Management delete actions.

Admin protection is checked in two places:

1. `Main.java` checks whether the current user is Admin before opening the Admin menu.
2. `ManagementService` checks `AuthenticationService.isAdmin()` before each management method.

### 4.9 File Storage

The system includes basic file I/O through `FileStorageService`.

It can:

* save a system summary to a text file
* save players to CSV
* load players from CSV

This feature demonstrates standard Java File I/O.

### 4.10 Extra Credit Feature

The extra credit feature implemented is:

```text
Data Persistence
```

The system supports basic file persistence using text and CSV files.

It does not fully persist every object relationship yet, but it demonstrates saving and loading structured data using standard Java file I/O.

---

## 5. Initial Dataset

The initial dataset is created in `DataInitializer.java`.

Current dataset:

* 3 teams
* 15 players
* 5 players per team
* each player owns at least 3 heroes
* 16 heroes
* each hero has compatible equipment
* 20 equipment items
* 10 match records

This satisfies the coursework minimum dataset requirements.

---

## 6. Java Concepts Used

### 6.1 Inheritance

`Player` and `Admin` extend the abstract superclass `Person`.

### 6.2 Encapsulation

Model fields are private and accessed through constructors, getters, and setters.

### 6.3 Association

Examples:

* A `Player` owns multiple `Hero` objects.
* A `Hero` can use multiple `Equipment` objects.
* A `MatchRecord` connects teams.

### 6.4 Aggregation / Composition

A `Team` contains multiple `Player` objects.

### 6.5 Interface

The project includes a meaningful generic interface:

```java
public interface Reportable<T> {
    String getReport(T item);
}
```

Implemented by:

* `PlayerService`
* `TeamService`
* `HeroService`
* `EquipmentService`

### 6.6 Polymorphism

The system uses `Person` references for authentication and current user tracking.

The `Reportable<T>` interface also demonstrates polymorphic report behavior.

### 6.7 Collections

The project uses `ArrayList` for:

* players
* admins
* heroes
* equipment
* teams
* match records
* owned heroes
* compatible equipment
* team members

### 6.8 Exception Handling

The project handles:

* invalid menu input
* missing records
* duplicate IDs
* file I/O errors

`FileStorageService` uses `try/catch` to handle `IOException`.

### 6.9 File I/O

`FileStorageService` saves and loads structured data through:

* text file output
* CSV file output
* CSV file loading

### 6.10 Enums

The project uses enums such as:

* `Role`
* `HeroType`
* `EquipmentType`
* `MatchResult`

---

## 7. AI Usage Summary

AI tools were used in a controlled and documented way.

The project uses at least three agent roles:

### Architect Agent

Used for:

* class design review
* service architecture review
* OOP design review
* final architecture advice

### Implementation Agent

Used for selected implementation tasks, such as:

* model classes
* initial data
* services
* final menu integration
* file storage
* interface support

The Implementation Agent was not asked to write the whole project in one step. Each prompt focused on a selected class, selected service, or selected feature.

### Testing / Reviewer Agent

Used for:

* bug finding
* runtime risk review
* documentation review
* evidence checking
* final submission review

AI outputs were manually checked before being accepted. When problems were found, I compiled, ran, tested, and fixed the project step by step.

More details are recorded in:

```text
ai/prompts.md
ai/agent-log.md
ai/reflection.md
```

---

## 8. Testing Summary

Manual tests are recorded in:

```text
docs/test-cases.md
```

The testing document includes tests for:

* initial data loading
* player lookup
* team overview
* hero details
* equipment statistics
* match history
* leaderboard
* authentication
* admin data management
* final main menu integration
* updated dataset requirements
* `Reportable<T>` interface compile test
* FileStorageService save/load
* File Storage menu integration

The project was compiled and run many times using:

```powershell
javac -d out src\Main.java src\model\*.java src\util\*.java src\service\*.java
java -cp out Main
```

---

## 9. Git and AI Evidence

Git was used throughout the project.

The repository includes commits for:

* human planning
* AI architecture review
* AI-assisted implementation
* testing
* reviewer feedback
* bug fixes
* documentation

The final Git history is exported to:

```text
git-history.txt
```

AI evidence is stored in:

```text
ai/prompts.md
ai/agent-log.md
ai/reflection.md
```

---

## 10. Known Limitations

1. The system mainly stores data in memory. Data resets when the program restarts unless exported through file storage.
2. File storage is basic. It saves a system summary and player CSV data, but it does not fully persist every object relationship.
3. Passwords are stored as plain text for coursework simplicity.
4. Delete operations are shallow. Deleting a player or team may not remove all related references from teams or match records.
5. `GameDataManager` exposes mutable lists directly.
6. The current `MatchRecord` model does not store true hero picks or hero pick rate.
7. The final menu is console-based. No GUI was implemented.
8. Some report formatting is inside service classes. In a larger project, report formatting could be separated further.
9. The Admin menu demonstrates basic management actions. Some advanced edit operations are simplified.

---

## 11. Important Files

```text
src/Main.java
src/model/
src/service/
src/util/DataInitializer.java
plan.md
design.md
README.md
docs/test-cases.md
ai/prompts.md
ai/agent-log.md
ai/reflection.md
git-history.txt
data/system-summary.txt
data/players.csv
```

---

## 12. Final Note

This project focuses on a clear, explainable Java OOP design rather than unnecessary complexity.

The final system demonstrates:

* Java OOP modelling
* service separation
* menu-driven interaction
* authentication
* admin management
* ranking and reports
* file I/O
* responsible AI-assisted development
* Git process evidence
* manual testing evidence
