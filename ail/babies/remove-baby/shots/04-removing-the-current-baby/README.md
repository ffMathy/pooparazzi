# RemoveBaby · removing the current baby

✅ **Holds.** After removing Ida (the current baby) in Settings and going back, Home's top bar reads "Noa" with no switcher, and the screen reader lists "Noa": Home shows Noa.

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
- a second baby "Ida" added in Settings next to "Noa", made the current baby through Home's switcher, then removed in Settings

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1.5 s">

3. after: click at 73,317<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 73,317">

4. after: type “Ida” at 159,89<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “Ida” at 159,89">

5. after: click at 275,288<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 275,288">

6. after: click at 26,26<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 26,26">

7. after: wait 1 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1 s">

8. after: click at 40,26<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 40,26">

9. after: click at 159,647<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 159,647">

10. after: click at 289,27<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 289,27">

11. after: click at 282,332<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 282,332">

12. after: click at 263,134<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 263,134">

13. after: click at 26,26<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 26,26">

**The screen it ended on**, after: wait 1 s

<img src="final.png" width="512" alt="removing the current baby: the final screen">
