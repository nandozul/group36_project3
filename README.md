# group36_project3
Group 36 Project 3
# King of the Ring (Group 36, Project 3)

A "king of the hill" tournament simulator. One champion faces one challenger at a
time. The loser goes to the back of a singly linked queue and the next challenger
steps up. Players earn titles for win streaks, and a leaderboard ranks everyone by
record.

The program uses an MVC split: the model holds all state and logic and never prints,
the view only displays, and the controller connects them.

## How to compile and run

**Requirements:** Java 8 or later, and the CS 2114 `CS2-Support` library (it provides
`student.TestCase` for the tests).

**In Eclipse (recommended):**
1. Import the project (File > Import > Existing Projects into Workspace).
2. Make sure `CS2-Support` is on the build path. Our `.classpath` points to the
   course library projects; if Eclipse shows build path errors, add them through
   Project > Properties > Java Build Path.
3. Run the program: right-click `Main.java` > Run As > Java Application.
4. Run the tests: right-click the project > Run As > JUnit Test.

**From the command line** (replace the jar path with where your copy of the
CS2-Support jar lives):
```
javac -cp .:student.jar *.java
java Main
```
On Windows, use `;` instead of `:` in the classpath.

## Using the program

Menu: 1) Add challenger, 2) Start tournament, 3) Play next match, 4) Show champion
and queue, 5) Show leaderboard, 6) Quit.

Bad input it handles: blank names, names over 50 characters, duplicate names (any
capitalization), starting with fewer than 2 players, starting twice, playing before
starting, non-numeric or out-of-range menu choices, and end of input (Ctrl+D or
Ctrl+Z), which quits cleanly.

## Classes

**Model:** `Player`, `PlayerQueue` (with private inner `Node`), `MatchResult`,
`PlayerRecord`, `Tournament`, `TournamentListener` (interface)

**View:** `ConsoleView`

**Controller:** `TournamentController`, `Main`

**Tests:** `PlayerQueueTest`, `PlayerTest`, `TournamentTest`,
`TournamentControllerTest` (59 tests)

**Features beyond the MVP:** leaderboard (D4 change feature) and streak titles
(stretch goal: a champion with 2 or more straight wins earns a title such as
"2- Time Champion", shown in the final summary).

## Attribution

| File | Team member(s) | Contribution (how) |
|---|---|---|
| `Player.java` | Megan | Wrote; added streak titles |
| `PlayerQueue.java` | Tanvi | Drafted with GenAI assistance; reviewed by group |
| `MatchResult.java` | Megan | Drafted with GenAI assistance; reviewed by group |
| `PlayerRecord.java` | Fernando | GenAI-drafted for the leaderboard; reviewed by Fernando |
| `Tournament.java` | Megan; [Name] | Megan drafted with GenAI assistance; leaderboard and champion title methods [who and how] |
| `TournamentListener.java` | Megan | Drafted with GenAI assistance; reviewed by group |
| `ConsoleView.java` | Megan | Drafted with GenAI assistance; leaderboard display and title in summary added; reviewed by group |
| `TournamentController.java` | Fernando | Drafted with GenAI assistance; leaderboard case, quit fix, and add-player fix; reviewed by Fernando |
| `Main.java` | Megan | Drafted with GenAI assistance; reviewed by group |
| `PlayerQueueTest.java` | Tanvi | Drafted with GenAI assistance; reviewed by group |
| `PlayerTest.java` | Zachias; Fernando | Zachias drafted with GenAI assistance; title tests GenAI-drafted, reviewed by Fernando |
| `TournamentTest.java` | Zachias; Fernando | Zachias drafted with GenAI assistance; stress, listener, leaderboard, and title tests GenAI-drafted, reviewed by Fernando |
| `TournamentControllerTest.java` | Fernando | Drafted with GenAI assistance; reviewed by group |
| `README.md` | Fernando; | reviewed by group |

## GenAI note (since D4)

We used Claude to check our final code against the Deliverable 5 requirements. It
found that choosing Quit (6) also printed an error because `case 6` was missing a
`break`, and that our D4 test updates and `handleAddPlayer` fix had not been merged
into the repository.
[Add what your group reviewed, changed, or wrote yourselves, for example the streak
titles feature and any other work done since D4.]