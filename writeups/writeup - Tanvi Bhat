# Individual Writeup - Tanvi Bhat

---

## What changed from the spec, and why?

From the spec we changed the layout of where the champion waits. Originally everyone was in one queue, but since the champion isn't actually waiting we moved them outside it. 
We also changed match times to a match number since a timer is hard to test, added the observer pattern so the model never has to print anything, and started passing Random
in through the constructor so our tests could use a fixed seed.

## What does "separation of concerns" mean to you after this project?

Separation of concerns to me after this project means it's about each 
class having their own separate function/job and none of the other classes 
know what each of the other ones are doing. Before, I thought it was 
separating the classes by physical file only.

## Where did keeping the model and view apart pay off?

Mainly at the testing stage since we could actually verify that our model and classes were working and weren't going wrong. 
All of our tests called the model directly, so we never had to open a console or read printed output just to check that a 
match or the queue did the right thing.

## What did adding your D4 feature reveal about your design — and what would you draw differently?

Adding the leaderboard showed us that the model side was fine since it didn't have to learn anything new, but the view ended up needing a whole new type. 
We were going to hand it Player objects until we realized that it also hands over recordWin and recordLoss, which would let the view change the model by 
accident, so we wrote PlayerRecord instead. Our diagram only showed what the model pushes out and nothing about what the view pulls in, which is why we 
didn't see it coming. If I started over I would draw the read only classes first so the process becomes easier.

## Where did MVC feel like overhead, and how did you handle it?

It felt like overhead with the menu numbers since they live in two different files, one in ConsoleView and one in the controller. 
When we added the leaderboard it pushed Quit from 5 to 6 and that broke every controller test that ended in 5. We fixed them all 
in one pass and then wrote testQuitIsSix so if someone renumbers again it fails right away instead of quietly.

## How did your approach to using GenAI shift across all three projects?

In Project 1 we mainly used it for consistency, making sure we were all using the same variable names and that our files actually fit together. 
In Project 2 we used it more for checking whether our ideas were feasible before we started building. In Project 3 we used it for brainstorming 
how to reach more of our stretch goals and for the GUI. The thing that stuck across all three is reading everything it gives back, since it drafted
getLeaderboard for us and never mentioned that the list it returns is a snapshot, so we wrote testLeaderboardIsSnapshot to cover it.
