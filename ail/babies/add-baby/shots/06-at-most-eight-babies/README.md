# AddBaby · at most eight babies

✅ **Holds.** After adding the eighth baby, "Add a baby" is gone: in Settings and in the screen reader list, the last baby's "Add birth date" is followed directly by the hint "The birth date is optional...". With seven babies the button was still there. There are eight babies, each with a Name field: the last five fields are on screen, and the screen reader list runs up to "Name · text field", "Remove Baby 8".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: at most eight babies
Given Settings with seven babies
When the parent adds an eighth
Then "Add a baby" is gone, and there are eight Name fields
```

**Test data**

- eight unnamed babies without birth dates (Baby 1 to Baby 8): two were already there, five were added for the Given, and the eighth was added as the When

**Steps** (18)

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

10. after: click at 73,282<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 73,282">

11. after: click at 275,289<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 275,289">

12. after: click at 73,390<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 73,390">

13. after: click at 275,289<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 275,289">

14. after: scroll down at 600,120<br>
   <img src="step-14.png" width="512" alt="step 14: after: scroll down at 600,120">

15. after: scroll down at 600,120<br>
   <img src="step-15.png" width="512" alt="step 15: after: scroll down at 600,120">

16. after: click at 73,498<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 73,498">

17. after: click at 275,289<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 275,289">

18. after: scroll down at 600,120<br>
   <img src="step-18.png" width="512" alt="step 18: after: scroll down at 600,120">

**The screen it ended on**, after: scroll down at 600,120

<img src="final.png" width="512" alt="at most eight babies: the final screen">
