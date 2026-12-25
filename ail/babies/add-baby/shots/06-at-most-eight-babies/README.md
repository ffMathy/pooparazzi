# AddBaby · at most eight babies

✅ **Holds.** After adding the eighth baby, "Add a baby" is gone: on the phone and in the screen reader list, the last baby's "Add birth date" is followed directly by "The birth date is optional...". Each baby has one Name field with its own remove button, and the list ends at "Name · text field", "Remove Baby 8 · button", so there are eight Name fields.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: at most eight babies
Given Settings with seven babies
When the parent adds an eighth
Then "Add a baby" is gone, and there are eight Name fields
```

**Test data**

- seven unnamed babies in Settings: two left from an earlier scenario, five added through Add a baby &gt; Add
- an eighth unnamed baby, added through Add a baby &gt; Add

**Steps** (21)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 289,27<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 289,27">

3. after: wait 1.5 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1.5 s">

4. after: click at 73,427<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 73,427">

5. after: click at 275,289<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 275,289">

6. after: click at 73,535<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 73,535">

7. after: click at 275,289<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 275,289">

8. after: click at 73,643<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 73,643">

9. after: click at 275,289<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 275,289">

10. after: scroll down at 160,500<br>
   <img src="step-10.png" width="512" alt="step 10: after: scroll down at 160,500">

11. after: scroll up at 160,400<br>
   <img src="step-11.png" width="512" alt="step 11: after: scroll up at 160,400">

12. after: scroll up at 160,400<br>
   <img src="step-12.png" width="512" alt="step 12: after: scroll up at 160,400">

13. after: click at 73,202<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 73,202">

14. after: click at 275,289<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 275,289">

15. after: click at 73,310<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 73,310">

16. after: click at 275,289<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 275,289">

17. after: scroll down at 600,130<br>
   <img src="step-17.png" width="512" alt="step 17: after: scroll down at 600,130">

18. after: scroll down at 600,130<br>
   <img src="step-18.png" width="512" alt="step 18: after: scroll down at 600,130">

19. after: click at 73,418<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 73,418">

20. after: click at 275,289<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 275,289">

21. after: scroll down at 600,130<br>
   <img src="step-21.png" width="512" alt="step 21: after: scroll down at 600,130">

**The screen it ended on**, after: scroll down at 600,130

<img src="final.png" width="512" alt="at most eight babies: the final screen">
