# Fernando – Individual Writeup

## What changed from the spec, and why?
The leaderboard needed a new class which was not on the spec so I added PlayerRecord.
That meant that the Quit option moved from 5 to 6 when the leaderboard was added.
Streak titles were added even thouguh the D4 plan said you were dropping them.

## What does "separation of concerns" mean to me now?
To me it means having an easier time with maintenance and debugging the code and being able to work with my teamates better.

## Where did keeping the model and view apart pay off?
The model does not print I could test all Tournament without  aperson typing anything.
Also because ConsoleView accepts a Scanner, you could test the controller by feeding it typed input as a string.
The leaderboard did not interfere with PlayerQueue at all.

## What did the D4 feature reveal, and what would I draw differently?
The hadling te view real Player objects would hae  let it call recordWIn() so you needed the read only PlayerRecord
The system diagram had no arrow from the view to the model, but the view does read the models getters.
One idea for doing it differently would be to keep the menu numbers in one place, since adding an option meant editing botht he view and the controller plus the tests.

## Where did MVC feel like overhead?
Showing the leaderboard took changes in three classes plus a new on just to print a list of the game.
The listener interface is extra setup for a small console program. We decided it was worth it because of testing.
## How did my use of GenAI change across the projects?
Throught the project I used GenAI for various deliverables. I went from asking for project ideas to having it loook over assignment requirements and comparing that to our drafts. It also helped look over code and draft tests that we needed. On this last check it caught a missing break.