# AddBaby · at most eight babies

✅ **Holds.** After adding the eighth baby, the TalkBack list runs through 'Remove Baby 8 · button' and 'Add birth date · button', then goes straight to the note 'The birth date is optional…', 'Names and birth dates stay on this phone and your watch.' and 'Appearance'. There is no 'Add a baby' button anywhere. Every baby from Baby 1 to Baby 8 has its own 'Name · text field' and 'Remove Baby N' button, so there are eight Name fields. The screen's left side also shows no 'Add a baby' below the last Name field.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: at most eight babies
Given Settings with seven babies
When the parent adds an eighth
Then "Add a baby" is gone, and there are eight Name fields
```

**Test data**

- seven unnamed babies added through Settings › Add a baby, each with no name or birth date, then an eighth added the same way

**Steps** (17)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 289,26<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 289,26">

3. after: click at 73,427<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 73,427">

4. after: click at 275,289<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 275,289">

5. after: click at 73,535<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 73,535">

6. after: click at 275,289<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 275,289">

7. after: click at 73,642<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 73,642">

8. after: click at 275,289<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 275,289">

9. after: scroll down at 160,500<br>
   <img src="step-09.png" width="512" alt="step 9: after: scroll down at 160,500">

10. after: click at 73,286<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 73,286">

11. after: click at 275,289<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 275,289">

12. after: click at 73,394<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 73,394">

13. after: click at 275,289<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 275,289">

14. after: click at 73,501<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 73,501">

15. after: click at 275,289<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 275,289">

16. after: scroll up at 160,300<br>
   <img src="step-16.png" width="512" alt="step 16: after: scroll up at 160,300">

17. after: scroll down at 640,150<br>
   <img src="step-17.png" width="512" alt="step 17: after: scroll down at 640,150">

**The screen it ended on**, after: scroll down at 640,150

<img src="final.png" width="512" alt="at most eight babies: the final screen">
