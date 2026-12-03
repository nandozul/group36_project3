# Individual Writeup - Zachias Noble

---

## What changed from the spec, and why?

From the spec, we added particular modifications to the leaderboard. Also added multiple new tests to cover every test regarding inputting of duplicate and all-caps names.

## What does "separation of concerns" mean to you after this project?

Seperation of concerns means we all partition the work in our group so that one person is responsible for their section and then it all coalesces into one good project.

## Where did keeping the model and view apart pay off?

It paid off at the testing stage particularly; we were able to test the tournament logic, player records, queue behavior, and input validation independently without interacting with the GUI.

## What did adding your D4 feature reveal about your design — and what would you draw differently?

Adding the leaderboard demonstrated that our design was extensible, but it also revealed potential weaknesses in encapsulation. We introduced the PlayerRecord class to allow the view to access player statistics without directly modifying player objects.

## Where did MVC feel like overhead, and how did you handle it?

MVC felt like overhead when implementing relatively simple features that required coordination across multiple classes, such as when I was doing the input validation and error handling.

## How did your approach to using GenAI shift across all three projects?

I feel like my prompting skills became better across each project because I knew exactly what to ask for without it giving me the direct answer to either a bug or a test that I missed. In Project 3, I found myself using it mostly to make sure it fit our assignment criteria exactly and that nothing was missing.