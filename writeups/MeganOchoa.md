# Individual Writeup - Megan Ochoa

---

## What changed from the spec, and why?

From the spec we changed a few details for each match. We have a button for the user to time each match to happen manually instead of automatically as well as adding the whole GUI from the stretch goal.

## What does "separation of concerns" mean to you after this project?

Seperation of concerns is about each class or group of classes having seperate
functions to combine into a network for the final product. Each reading from another
similar to the seperation of work between each team member

## Where did keeping the model and view apart pay off?

Testing, so every test to reference back to the model since it never prints or reads input, just checks results. Along with the GUI.

## What did adding your D4 feature reveal about your design — and what would you draw differently?

The leaderboard has to show each player's wins, losses and streak. Handing the view Player objects would also give it recordWin() and recordLoss(), which breaks the rule that the view never changes state. So we added PlayerRecord, a read-only snapshot. It also showed that the menu numbers live in two files (ConsoleView and the controller), so renumbering one without the other breaks things.Adding the leaderboard showed us that the model side was fine since it didn't have to learn anything new, but the view ended up needing a whole new type.
This was added by team member Fernando.
Our diagram only showed what the model pushes out (listener callbacks) and nothing about what the view pulls in (the read-only getters). Next time we'd show both directions, and draw the read-only classes like PlayerRecord from the start.

## Where did MVC feel like overhead, and how did you handle it?
The menu numbers are in two files, ConsoleView and the controller, so changing one means changing the other. Adding the leaderboard moved Quit from 5 to 6, and every controller test that ended with 5 broke. We fixed them all at once, then wrote testQuitIsSix so that if the menu is renumbered again, a test fails right away.

## How did your approach to using GenAI shift across all three projects?

In Project 1 I had not used GenAI at all unless it was for final checking our work or if a small bug came up 
In Project 2 One team member used it for the entirety of the project, to check and brainstorm the structure and logic behind each file, I had used it when double checking this logic and ensuring each test was complete and thorough.
For Project 3 it was used how to reach more of our stretch goals and for the GUI. It helped me structure a whole new window, buttons that worked! Scrolling moving them around as if it were like an actual mini-game inside the eclipse swing package. The only thing I did not have time to incorporate were the addition of some characters or giving them unique skills sets randomly assigned to them. Giving the tournament a slightly less random feel to it.
