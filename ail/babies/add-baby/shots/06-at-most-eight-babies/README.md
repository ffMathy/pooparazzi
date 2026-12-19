# AddBaby · at most eight babies

✅ **Holds.** After adding the 8th baby, the Babies section has eight Name fields (the reader reached "Remove Baby 8"). The last field and its "Add birth date" are followed directly by the birth-date hint and the Appearance section. No "Add a baby" button shows anywhere in the section, and the reader's list has none either.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: at most eight babies
Given Settings with seven babies
When the parent adds an eighth
Then "Add a baby" is gone, and there are eight Name fields
```

**Test data**

- seven unnamed babies added through Add a baby → Add after the first, then an eighth unnamed baby

**Steps** (19)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 289,26<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 289,26">

3. after: wait 1 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1 s">

4. after: click at 72,426<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 72,426">

5. after: click at 275,289<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 275,289">

6. after: click at 72,535<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 72,535">

7. after: click at 275,289<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 275,289">

8. after: click at 72,642<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 72,642">

9. after: click at 275,289<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 275,289">

10. after: scroll down at 160,450<br>
   <img src="step-10.png" width="512" alt="step 10: after: scroll down at 160,450">

11. after: click at 72,299<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 72,299">

12. after: click at 275,289<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 275,289">

13. after: click at 72,407<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 72,407">

14. after: click at 275,289<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 275,289">

15. after: click at 72,514<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 72,514">

16. after: click at 275,289<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 275,289">

17. after: scroll up at 160,400<br>
   <img src="step-17.png" width="512" alt="step 17: after: scroll up at 160,400">

18. after: scroll up at 160,400<br>
   <img src="step-18.png" width="512" alt="step 18: after: scroll up at 160,400">

19. after: scroll down at 160,450<br>
   <img src="step-19.png" width="512" alt="step 19: after: scroll down at 160,450">

**The screen it ended on**, after: scroll down at 160,450

<img src="final.png" width="512" alt="at most eight babies: the final screen">
