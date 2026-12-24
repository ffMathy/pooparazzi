# AddBaby · at most eight babies

✅ **Holds.** After adding the eighth baby, Settings shows the last Name field and its "Add birth date" pill followed directly by the birth date hint, with no "Add a baby" button. The screen reader list runs up to "Name · text field", "Remove Baby 8 · button", "Add birth date · button" and then the hint, so there are eight babies, each with its own Name field, and "Add a baby" is gone.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: at most eight babies
Given Settings with seven babies
When the parent adds an eighth
Then "Add a baby" is gone, and there are eight Name fields
```

**Test data**

- eight unnamed babies without birth dates: two were already in Settings, five were added to reach seven, and the eighth was added as the When

**Steps** (22)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 289,27<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 289,27">

3. after: click at 73,427<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 73,427">

4. after: click at 275,289<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 275,289">

5. after: click at 73,535<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 73,535">

6. after: click at 275,289<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 275,289">

7. after: click at 73,643<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 73,643">

8. after: click at 275,289<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 275,289">

9. after: scroll down at 160,500<br>
   <img src="step-09.png" width="512" alt="step 9: after: scroll down at 160,500">

10. after: scroll up at 160,400<br>
   <img src="step-10.png" width="512" alt="step 10: after: scroll up at 160,400">

11. after: scroll up at 160,400<br>
   <img src="step-11.png" width="512" alt="step 11: after: scroll up at 160,400">

12. after: click at 73,311<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 73,311">

13. after: click at 275,289<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 275,289">

14. after: scroll down at 600,120<br>
   <img src="step-14.png" width="512" alt="step 14: after: scroll down at 600,120">

15. after: scroll down at 600,120<br>
   <img src="step-15.png" width="512" alt="step 15: after: scroll down at 600,120">

16. after: click at 73,419<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 73,419">

17. after: click at 275,289<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 275,289">

18. after: scroll down at 600,120<br>
   <img src="step-18.png" width="512" alt="step 18: after: scroll down at 600,120">

19. after: scroll down at 600,120<br>
   <img src="step-19.png" width="512" alt="step 19: after: scroll down at 600,120">

20. after: click at 73,527<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 73,527">

21. after: click at 275,289<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 275,289">

22. after: scroll down at 600,120<br>
   <img src="step-22.png" width="512" alt="step 22: after: scroll down at 600,120">

**The screen it ended on**, after: scroll down at 600,120

<img src="final.png" width="512" alt="at most eight babies: the final screen">
