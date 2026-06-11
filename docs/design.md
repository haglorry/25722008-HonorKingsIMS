# Design Document

## 1. Architecture Overview

This project is an AI-assisted Java OOP information management system for Honor of Kings.

The final system uses a simple layered console application structure:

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

The main layers are:

1. `model` package
   Stores entity classes such as `Player`, `Admin`, `Hero`, `Equipment`, `Team`, and `MatchRecord`.

2. `service` package
   Stores business logic, searching, reporting, ranking, authentication, management, and file I/O.

3. `util` package
   Stores `DataInitializer`, which creates the initial sample dataset.

4. `Main.java`
   Works as the final console menu controller. It displays menus, receives user input, calls service classes, and prints results.

The design keeps business logic outside `Main.java`. This avoids creating one large procedural main class and makes the project easier to explain, test, and maintain.

---

## 2. Package Structure

```text
src/
  Main.java

  model/
    Person.java
    Player.java
    Admin.java
    Hero.java
    Equipment.java
    Team.java
    MatchRecord.java
    Role.java
    HeroType.java
    EquipmentType.java
    MatchResult.java

  service/
    GameDataManager.java
    AuthenticationService.java
    PlayerService.java
    TeamService.java
    HeroService.java
    EquipmentService.java
    MatchService.java
    LeaderboardService.java
    ManagementService.java
    FileStorageService.java
    Reportable.java

  util/
    DataInitializer.java
```

---

## 3. Main Class Responsibilities

### `Main`

`Main.java` is the console menu controller.

Responsibilities:

* display the main menu
* receive user input through `Scanner`
* call service methods
* print service reports
* handle login/logout flow
* protect the Admin Data Management menu
* provide access to file storage features

`Main.java` does not contain the main business logic. Searching, reporting, ranking, authentication, data management, and file I/O are handled by service classes.

---

## 4. Model Class Responsibilities

### `Person`

`Person` is an abstract superclass for system users.

Responsibilities:

* store common user information
* provide username and password fields for login
* provide common getters and setters

OOP concept:

* inheritance
* encapsulation
* polymorphism through `Person` references

### `Player`

`Player` extends `Person`.

Responsibilities:

* represent a game player
* store player ID, name, level, win rate, and owned heroes
* support player-related lookup and leaderboard functions

OOP concept:

* inheritance from `Person`
* association with `Hero`
* collections through `ArrayList<Hero>`

### `Admin`

`Admin` extends `Person`.

Responsibilities:

* represent a system administrator
* support Admin login and data management permission

OOP concept:

* inheritance from `Person`
* role-based access control

### `Hero`

`Hero` represents a playable hero.

Responsibilities:

* store hero ID, name, type, attack power, defense power, and compatible equipment
* support hero details and equipment compatibility reports

OOP concept:

* association with `Equipment`
* enum usage through `HeroType`
* collections through `ArrayList<Equipment>`

### `Equipment`

`Equipment` represents an equipment item.

Responsibilities:

* store equipment ID, name, type, price, and description
* support equipment statistics and ranking

OOP concept:

* enum usage through `EquipmentType`
* encapsulation through private fields and getters/setters

### `Team`

`Team` represents a team containing players.

Responsibilities:

* store team ID, team name, members, and win rate
* support team overview, average level, top player, match count, and leaderboard reports

OOP concept:

* aggregation/composition with `Player`
* collections through `ArrayList<Player>`

### `MatchRecord`

`MatchRecord` represents a match between teams.

Responsibilities:

* store match ID, date, participating teams, and result
* support match history reports for players and teams

OOP concept:

* association with `Team`
* enum usage through `MatchResult`

---

## 5. Service Class Responsibilities

### `GameDataManager`

`GameDataManager` is the shared in-memory data repository.

Responsibilities:

* store all players, admins, heroes, equipment, teams, and match records
* load sample data from `DataInitializer`
* provide getter methods
* provide add methods with validation and duplicate ID checks
* provide basic search methods

All services share the same `GameDataManager` instance so that they use the same data.

### `AuthenticationService`

Responsibilities:

* login
* logout
* store current logged-in user
* check whether the current user is Admin
* check whether the current user is Player

Admin and Player login is based on sample usernames and passwords.

### `PlayerService`

Responsibilities:

* find player by ID
* find player by name
* generate player report

The player report includes player ID, name, team, level, owned heroes, and compatible equipment.

### `TeamService`

Responsibilities:

* find team by ID
* find team by name
* calculate average level
* find top player
* generate team report

### `HeroService`

Responsibilities:

* find hero by name
* find players who own a hero
* generate hero details report

### `EquipmentService`

Responsibilities:

* calculate equipment usage count
* rank equipment by usage count
* generate equipment report
* generate equipment statistics report

Ranking formula:

```text
Equipment usage count = number of heroes whose compatible equipment list contains this equipment
```

Ranking rule:

```text
Higher usage count comes first.
If usage count is the same, equipment is sorted alphabetically by name.
```

### `MatchService`

Responsibilities:

* find matches by player ID
* find matches by player name
* find matches by team ID
* find matches by team name
* generate player match history report
* generate team match history report

The current `MatchRecord` model does not store true hero picks. The report clearly documents that hero picks are not available and does not pretend that owned heroes are actual match picks.

### `LeaderboardService`

Responsibilities:

* rank players by level
* rank players by win rate
* rank players by match count
* rank teams by average level
* rank teams by win rate
* rank teams by match count

Tie handling:

```text
If two players or teams have the same ranking value, sort by name alphabetically.
```

### `ManagementService`

Responsibilities:

* provide Admin-only add/delete management functions
* check `AuthenticationService.isAdmin()` before management operations
* reject invalid data and duplicate IDs
* provide beginner-friendly operation messages

Management functions are protected in two places:

1. `Main.java` checks before opening the Admin Data Management menu.
2. `ManagementService` checks before each management operation.

### `FileStorageService`

Responsibilities:

* save system summary to a text file
* save players to CSV
* load players from CSV
* handle file I/O exceptions

File paths used in the menu:

```text
data/system-summary.txt
data/players.csv
```

This service demonstrates Java File I/O using standard Java libraries.

### `Reportable<T>`

`Reportable<T>` is a generic interface for report-generating services.

```java
public interface Reportable<T> {
    String getReport(T item);
}
```

Implemented by:

* `PlayerService implements Reportable<Player>`
* `TeamService implements Reportable<Team>`
* `HeroService implements Reportable<Hero>`
* `EquipmentService implements Reportable<Equipment>`

This demonstrates a meaningful Java interface and polymorphism.

---

## 6. Text-Based UML Class Diagram

```text
                   +----------------------+
                   |       Person         |
                   |----------------------|
                   | - id                 |
                   | - name               |
                   | - username           |
                   | - password           |
                   | - role               |
                   |----------------------|
                   | + getters/setters    |
                   +----------^-----------+
                              |
              +---------------+---------------+
              |                               |
      +-------+--------+              +-------+-------+
      |     Player     |              |     Admin     |
      |----------------|              |---------------|
      | - level        |              |               |
      | - winRate      |              |               |
      | - ownedHeroes  |              |               |
      |----------------|              |---------------|
      | + getters      |              | + getters     |
      | + setters      |              | + setters     |
      +-------+--------+              +---------------+
              |
              | owns many
              v
      +-------+--------+          compatible with many
      |      Hero      |------------------------------+
      |----------------|                              |
      | - heroId       |                              |
      | - name         |                              |
      | - type         |                              |
      | - attackPower  |                              |
      | - defensePower |                              |
      | - equipment    |                              |
      +-------+--------+                              |
              |                                       |
              v                                       |
      +-------+--------+                              |
      |   Equipment   |<-----------------------------+
      |----------------|
      | - equipmentId |
      | - name        |
      | - type        |
      | - price       |
      | - description |
      +---------------+

      +---------------+
      |     Team      |
      |---------------|
      | - teamId      |
      | - name        |
      | - members     |
      | - winRate     |
      |---------------|
      | + getters     |
      | + setters     |
      +-------+-------+
              |
              | contains many
              v
           Player

      +----------------+
      |  MatchRecord   |
      |----------------|
      | - matchId      |
      | - date         |
      | - teamA        |
      | - teamB        |
      | - result       |
      +----------------+

      +------------------------+
      |     Reportable<T>      |
      |------------------------|
      | + getReport(T item)    |
      +-----------^------------+
                  |
      +-----------+------------+----------------+----------------+
      |                        |                |                |
 PlayerService          TeamService       HeroService     EquipmentService
```

---

## 7. Service Layer UML Overview

```text
Main
 |
 | uses
 v
GameDataManager
 |
 +--> PlayerService
 +--> TeamService
 +--> HeroService
 +--> EquipmentService
 +--> MatchService
 +--> LeaderboardService
 +--> AuthenticationService
 +--> ManagementService
 +--> FileStorageService
```

`Main.java` creates and shares one `GameDataManager` instance with the service classes.

---

## 8. Java OOP Concepts Used

### Inheritance

`Player` and `Admin` extend the abstract superclass `Person`.

### Encapsulation

Model fields are private and accessed through constructors, getters, and setters.

### Association

`Player` owns multiple `Hero` objects.
`Hero` has multiple compatible `Equipment` objects.
`MatchRecord` connects teams.

### Aggregation / Composition

`Team` contains multiple `Player` objects.

### Interface

`Reportable<T>` defines shared report behavior.

### Polymorphism

The system uses `Person` references for login and current user tracking.
The `Reportable<T>` interface also supports polymorphic report generation.

### Collections

The project uses `ArrayList` for players, heroes, equipment, teams, match records, owned heroes, compatible equipment, and team members.

### Exception Handling

`FileStorageService` uses `try/catch` to handle file I/O errors.
The menu also handles invalid user input with beginner-friendly messages.

### File I/O

`FileStorageService` saves a system summary to a text file, saves players to CSV, and loads players from CSV.

### Enums

The project uses enums such as:

* `Role`
* `HeroType`
* `EquipmentType`
* `MatchResult`

---

## 9. Data Design

The initial dataset is created by `DataInitializer`.

Current dataset:

* 3 teams
* 15 players
* 5 players per team
* each player owns at least 3 heroes
* 16 heroes
* 20 equipment items
* 10 match records

The data is stored in memory through `GameDataManager`.

The file storage feature can export a system summary and player data to files in the `data` folder.

---

## 10. Known Limitations

1. Data is mainly stored in memory. Changes reset when the program restarts unless exported through file storage.
2. File storage is a basic implementation. It saves system summary and player CSV data, but it does not fully persist every object relationship.
3. Passwords are stored as plain text for coursework simplicity.
4. Delete operations are shallow. Deleting a player or team may not remove all related references from teams or match records.
5. `GameDataManager` exposes mutable lists directly.
6. The current `MatchRecord` model does not store true hero picks or hero pick rate.
7. `Main.java` is long but works as a controller and delegates business logic to service classes.
8. Some service report methods include formatting logic. In a larger project, reporting and formatting could be separated further.

---

## 11. Design Summary

The final design is suitable for a beginner Java OOP coursework project.

It demonstrates:

* object-oriented modelling
* inheritance
* interface
* polymorphism
* encapsulation
* collections
* enum usage
* service separation
* authentication
* admin data management
* file I/O
* menu-driven interaction
* AI-assisted iterative development

The system is intentionally kept simple and explainable rather than over-engineered.
