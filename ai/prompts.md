# Prompt Records

## Prompt 01

**Time:** 2026-06-09 21:30
**Tool/Model:** Codex
**Agent Role:** Implementation Agent
**Related Commit:** 18af803 [AI-Implementation] implement basic model classes

### My Prompt

You are my Implementation Agent.

Please only implement the basic model classes in `src/model`:

* `Person`
* `Player`
* `Admin`
* `Hero`
* `Equipment`
* `Team`
* `MatchRecord`
* `Role`
* `HeroType`
* `EquipmentType`
* `MatchResult`

Do not implement menu, login, file I/O, search, ranking, or advanced features yet.

Requirements:

* `Person` should be an abstract superclass.
* `Player` and `Admin` should extend `Person`.
* All fields should be private.
* Use constructors, getters, setters, and `toString()` methods.
* `Player` should store owned heroes using `ArrayList<Hero>`.
* `Hero` should store compatible equipment using `ArrayList<Equipment>`.
* `Team` should store members using `ArrayList<Player>`.
* Use beginner-friendly Java code.
* Explain what you changed.

### AI Response Summary

Codex implemented the basic model layer in `src/model`.

It created `Person.java` as an abstract superclass. It also created `Player.java` and `Admin.java` extending `Person`.

Codex also implemented the model classes `Hero`, `Equipment`, `Team`, and `MatchRecord`, and created the enums `Role`, `HeroType`, `EquipmentType`, and `MatchResult`.

Codex said the model classes compiled successfully.

### My Decision

I accepted this implementation because it matched the required OOP structure for the coursework.

Before committing, I checked the changed files and compiled the model classes myself.

I did not ask Codex to implement menu, login, file I/O, search, ranking, or advanced features at this stage.

---

## Prompt 02

**Time:** 2026-06-09 8:35
**Tool/Model:** Codex
**Agent Role:** Implementation Agent
**Related Commit:** 70863a4 [AI-Implementation] implement initial sample data

### My Prompt

You are my Implementation Agent.

Please only implement `src/util/DataInitializer.java`.

Goal:

Create initial sample data for the Honor of Kings information management system.

Requirements:

* Create at least 3 teams.
* Create at least 10 players.
* Create at least 15 heroes.
* Create at least 20 equipment items.
* Create at least 10 match records.
* Use the existing model classes in `src/model`.
* Do not implement menu, login, search, ranking, file I/O, or advanced features.
* Keep the code beginner-friendly.
* Add simple methods such as `createSamplePlayers()`, `createSampleHeroes()`, `createSampleEquipment()`, `createSampleTeams()`, and `createSampleMatches()`.
* Explain what you changed.

### AI Response Summary

Codex implemented `DataInitializer.java`.

It created 20 equipment items, 16 heroes, 12 players, 3 teams, and 10 match records using the existing model classes.

It also added helper methods to connect heroes to players and players to teams.

Codex said the code compiled successfully.

### My Decision

I accepted the general idea because the dataset meets the coursework minimum requirements.

However, when I ran the program, I found a runtime error caused by an invalid equipment index.

The equipment list has 20 items, so the valid indexes are 0 to 19, but Codex used index 20.

I decided to fix this bug myself instead of asking Codex to rewrite the whole file.
