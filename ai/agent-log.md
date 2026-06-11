# Agent Log

## Implementation Agent

Main contribution:
Codex implemented the basic model layer, the initial sample dataset, and `GameDataManager`.
For the model layer, Codex created `Person`, `Player`, `Admin`, `Hero`, `Equipment`, `Team`, `MatchRecord`, and the required enums.
For the initial dataset, Codex implemented `DataInitializer.java` and created 20 equipment items, 16 heroes, 12 players, 3 teams, and 10 match records.
For data management, Codex implemented `GameDataManager.java` as a central data manager. It stores players, admins, heroes, equipment, teams, and match records, and provides getters, add methods, duplicate ID checks, and simple find methods.
For player lookup, Codex implemented `PlayerService.java` with methods to find players by ID or name and generate a simple player report.
For team overview, Codex implemented `TeamService.java` with methods to find teams by ID or name, calculate average level, find the top player, and generate a team report.
For hero details, Codex implemented `HeroService.java` with methods to find heroes by name, list players who own the hero, and generate a hero details report.
For equipment statistics, Codex implemented `EquipmentService.java` with methods to calculate equipment usage count, rank equipment by usage count, and generate an equipment statistics report.
For match history, Codex implemented `MatchService.java` with methods to find matches by player or team and generate player/team match history reports.
For leaderboard features, Codex implemented `LeaderboardService.java` and added simple `winRate` support to `Player.java` and `Team.java`.
For authentication, Codex implemented `AuthenticationService.java` with Admin and Player login, logout, current user tracking, and role checking.
For Admin data management, Codex implemented ManagementService.java with Admin-only add and delete methods for players, heroes, equipment, teams, and match records. It also added getLastMessage() for beginner-friendly success and failure messages.
For final integration, Codex replaced `Main.java` with a console menu controller that connects all completed services and keeps business logic inside service classes.
For dataset compliance, Codex updated `DataInitializer.java` so that each team has 5 players and each player owns at least 3 heroes.
For Java interface evidence, Codex added `Reportable<T>` and connected it to player, team, hero, and equipment report services.
For file I/O evidence, Codex implemented `FileStorageService.java` with methods to save a system summary, save players to CSV, and load players from CSV using standard Java file I/O.


Human decision:
I limited Codex to small implementation tasks instead of asking it to write the full project.

First, I asked Codex to implement only the model classes. I did not allow Codex to implement menu, login, file I/O, search, ranking, or advanced features at that stage.

Second, I asked Codex to implement only the initial sample dataset in `DataInitializer.java`.

Third, I asked Codex to implement only `GameDataManager.java`.

I reviewed the changed files and compiled the code after each Codex task.

For `GameDataManager`, I found during compilation that `Main.java` called `getEquipmentList()`, but `GameDataManager` did not include that getter. I manually added `getEquipmentList()` and recompiled successfully.

Related commits:
- 18af803 [AI-Implementation] implement basic model classes
- 70863a4 [AI-Implementation] implement initial sample data
- e9c5fa0 [AI-Implementation] implement GameDataManager
- fc92a83 [AI-Implementation] implement PlayerService for player lookup
- 53a78a8 [AI-Implementation] implement TeamService for team overview
- 909646d [AI-Implementation] implement HeroService for hero details
- 5e462f9 [AI-Implementation] implement EquipmentService Statistics
- 731be91 [AI-Implementation] implement MatchService for match history
- 70559ca [AI-Implementation] implement LeaderboardService
- 3b235f7 [AI-Implementation] implement AuthenticationService
- 545c56d [AI-Implementation] implement ManagementService admin data management
- a51a8ea [AI-Implementation] integrate final console menu in Main
- 4c8ffc4 [Fix] update initial dataset
- 6f9499b [AI-Implementation] add Reportable interface to service reports
- d489371 [AI-Implementation] implement basic FileStorageService
- 1a52ad4 [AI-Implementation] integrate FileStorageService into Main menu

## Testing / Reviewer Agent

Main contribution:
Manual testing found an `IndexOutOfBoundsException` in `DataInitializer`.
Additional review:
The Testing / Reviewer Agent reviewed the final project for OOP design, runtime risks, invalid input handling, duplicate ID handling, Admin-only management, and whether the project matched the coursework requirements.

The reviewer found no high severity issues blocking submission.

Medium severity issues included:

* `GameDataManager` needed stronger null and blank ID checks.
* Some find methods should guard against null list elements.
* Delete operations are shallow and may leave related references in teams or match records.
* Username uniqueness should be enforced or documented.

Low severity issues included:

* some report methods use reflection
* `Main.java` is long but still works as a controller
* `GameDataManager` exposes mutable lists
* console input does not handle unexpected EOF

Human decision:
I accepted the review and decided to fix small runtime-risk issues, such as validation and null checks.

I decided to document larger design limitations, such as shallow deletes, in-memory storage, plain-text passwords, and mutable lists, instead of over-engineering the project before submission.

Related commits:

* ac8672b [Fix] fix equipment index out of bounds in DataInitializer
* 3ae47c2 [Test] record initial data loading test
* 641ac02 [Test] record PlayerService lookup tests
* 5a4b214 [AI-Review] review final project for OOP and runtime issues



## Architect Agent

Main contribution:
The Architect Agent reviewed the project structure before service implementation and later reviewed the final menu and service architecture before submission.

In the first review, the Architect Agent confirmed that the order `model classes -> DataInitializer -> GameDataManager -> service classes -> Main menu` was reasonable.

It suggested implementing `PlayerService` next because player lookup was one of the simplest required features and `GameDataManager` already provided player find methods.

It also suggested that feature logic should not be placed directly in `Main.java`.

In the final architecture review, the Architect Agent confirmed that the project uses a clear layered structure:

In the final OOP design review, the Architect Agent checked whether the project clearly demonstrated Java OOP concepts, service separation, and beginner-friendly design before submission.

* model classes store entity data
* service classes contain business logic
* `DataInitializer` creates sample data
* `GameDataManager` stores shared in-memory data
* `Main.java` acts as the console menu controller

It also confirmed that the required features are covered by the service classes and that Admin access is checked both in `Main.java` and `ManagementService`.

Human decision:
I accepted the advice to keep `Main.java` as a menu controller only.

I decided to place search, report, ranking, authentication, and data management logic inside service classes.

After the final architecture review, I decided to document known limitations instead of over-engineering the project.

Known limitations to document:

* data is stored in memory only
* passwords are stored as plain text for coursework simplicity
* delete operations are shallow and may not clean all related references
* `GameDataManager` returns mutable lists
* `Main.java` uses static service fields, which is acceptable for this small console project but not ideal for a larger system

Related commits:

* 4d179d2 [AI-Architect] review project structure before service implementation
* e1bc099 [Human] change plan after architect review
* 54f657 [AI-Architect] review final menu and service architecture
* 7198056 [AI-Architect] review final OOP design before submission
