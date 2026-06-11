##### Plan for Honor of Kings Information Management System

## 1. Project Goal
The goal is to create a management system to record the players, heroes, equipments, teams and match records for the game Honor of King. I also want to add functions like competition simulation, searching, reporting, player account and visual interface.

## 2. Requirement Analysis
player: 
account can be created, removed, and changed.
data can be accessed, including match record, win rate, rank.

hero: 
hero can be created and improved for balance competition environment.
data can be accessed, including health, energy, attack power, name.

equipment:
equipment can be created, changed, improved, and removed.
data can be searched for.
attribute value can be search for.
can be used by hero.

team:
team can be created, changed and dissolved.
including player account, winning rate and match records.

## 3. Java Concepts Used
class, inheritance, association, aggregation, composition, interface, polymorphism, encapsulation, collection, enumeration.
## 4. Class Design
Person
Player
Admin
Hero
Equipment
Team
MatchRecord
## 5. UML Draft
Person class
- id
- name
- password
- gender
+ getID()
+ getName()
+ getGender()

Player extends Person
- level
- winRate
- team
- inventory
+ addHero()
+ display()

Admin extends Person
+ display()

Hero
- heroId
- name
- heroType
- attack
- defense
- health
+ addEquipment()
+ displayHeroDetails()

Equipment
- equipmentId
- name
- equipmentType
- attackBonus
- defenseBonus
- healthBonus
- usageCount
+ increaseUsage()
+ displayEquipmentInfo()

Team
- teamId
- teamName
- totalMatches
- wins
+ addPlayer()


## 6. Data Design
3 teams
at least 10 players
at least 15 heroes
at least 20 equipment items
at least 10 match records

## 7. AI Usage Plan
I will mainly use ChatGPT and codex

## 8. Prompt Strategy
Each record will include:

time
tool/model
agent role
actual prompt
summary of AI response
my decision
related Git commit hash

## 9. Development Timeline
create project structure
make a plan


## 10. Testing Plan
test at least 10 times by human and let AI test it for at least 100 times

## 11. Risk Analysis
bugs

## 12. Final Reflection Placeholder

##### Improved Plan
After the Architect Agent reviewed the current project structure, 
I decided to replan my work
i will make a final main file as a menu.
i will make temporary main file to test the program.
based on what i have made, 
i decide to make 
PlayerService for player lookup,
TeamService for team calculation, and information service,
EquipmentService for defining equipment attribute value,
MatchService for recording match
LeaderboardService for player and team
then i want to use one or two service interface to address visual login function and admin data management.

##### Plan for leaderboard
I decide to define the leaderboard service by myself.
Having seen AI-generated plan and instruction, I will simulate the implementation.
I plan to set a few functions for the leaderboard:
for player:
1, ranking with level;
2, ranking with win rate;
3, ranking with the number of competitions.
for team:
1, ranking with average level;
2, ranking with win rate;
3, ranking with the number of competitions.

If two players or two teams have same data, then the rank will depend on letters of name in the alphabetical order.

the win rate is expected to be made as a member of class Player and class Team;


##### Plan for authentication 
I decide to define the authentication service myself.
It has two part, which are admin and player.
The admin should make an account and set password. The password is needed to access admin account, then it can get access to data management.
Player should make an account and set password. After entering password, player can log in and have access to public information.

The AI agent can not rewrite the whole project.
It can only create AuthenticationService under src directory.

##### Plan for admin service
Admin can manage:
1. Players
2. Heroes
3. Equipment
4. Teams
5. Match records
For each part, the data can be added, deleted and changed. The changing method is a combination of delete and add method.

##### Plan for after improvement
after reviewed by architecture agent, there are some limitations:
1, the system can not save data after quiting running.
2, the delete operation can only remove records from the main data list, but leaves record in teams and match records.
3, the system assumes all services share the same GameDataManager instance.

now i want to make a data saving function, and addressing the remove operation issue first.