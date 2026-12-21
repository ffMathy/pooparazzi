# AddBaby · at most eight babies

✅ **Holds.** After adding the eighth baby, Settings shows the last Name field (Remove Baby 8) followed directly by its "Add birth date" pill and then the birth-date hint. There is no "Add a baby" button on screen. The TalkBack list reads "Remove Baby 4" through "Remove Baby 8", each with its own "Name · text field", and goes straight from Baby 8's "Add birth date" to the hint, again with no "Add a baby". With the seven babies confirmed before the When, that makes eight Name fields.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: at most eight babies
Given Settings with seven babies
When the parent adds an eighth
Then "Add a baby" is gone, and there are eight Name fields
```

**Test data**

- seven unnamed babies (Baby 1–7) added through Settings › Add a baby, then an eighth (Baby 8) as the When

**Steps** (15)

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

7. after: click at 73,642<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 73,642">

8. after: click at 275,289<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 275,289">

9. after: scroll down at 160,500<br>
   <img src="step-09.png" width="512" alt="step 9: after: scroll down at 160,500">

10. after: click at 73,285<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 73,285">

11. after: click at 275,289<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 275,289">

12. after: click at 73,393<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 73,393">

13. after: click at 275,289<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 275,289">

14. after: click at 73,501<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 73,501">

15. after: click at 275,289<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 275,289">

**The screen it ended on**, after: scroll down at 650,300

<img src="final.png" width="512" alt="at most eight babies: the final screen">
