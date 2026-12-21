# RemoveBaby · removing the current baby

✅ **Holds.** After Ida, the current baby, was removed in Settings, Home's top bar reads "Noa", with no switcher. The screen reader lists "Noa" as text, not a button, so Home shows Noa.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: removing the current baby
Given two babies, "Noa" and "Ida", with Ida the current baby on Home
When the parent removes Ida in Settings
Then Home shows Noa, its top bar reading "Noa"
```

**Test data**

- typed “Ida”
- a second baby "Ida", added in Settings and made the current baby through Home's switcher, then removed in Settings

**Steps** (16)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 289,27<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 289,27">

3. after: wait 1 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1 s">

4. after: click at 73,317<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 73,317">

5. after: type “Ida” at 159,89<br>
   <img src="step-05.png" width="512" alt="step 5: after: type “Ida” at 159,89">

6. after: click at 275,288<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 275,288">

7. after: click at 26,26<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 26,26">

8. after: wait 1 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 1 s">

9. after: click at 40,26<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 40,26">

10. after: wait 1 s<br>
   <img src="step-10.png" width="512" alt="step 10: after: wait 1 s">

11. after: click at 272,647<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 272,647">

12. after: click at 233,647<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 233,647">

13. after: click at 289,27<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 289,27">

14. after: click at 282,332<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 282,332">

15. after: click at 263,134<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 263,134">

16. after: click at 26,26<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 26,26">

**The screen it ended on**, after: wait 1 s

<img src="final.png" width="512" alt="removing the current baby: the final screen">
