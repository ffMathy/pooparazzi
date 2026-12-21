# AddBaby · adding a second baby

✅ **Holds.** After adding Ida, Settings showed the section called "Babies" with Name fields for Noa and Ida and buttons "Remove Noa" and "Remove Ida". Back on Home, the screen reader reads the top bar as "Noa. Switch baby · button" and it shows Noa, so Noa stays the current baby.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: adding a second baby
Given Settings with one baby, "Noa"
When the parent adds a baby named "Ida"
Then the section is called "Babies", with the fields of Noa and Ida and buttons spoken "Remove Noa" and "Remove Ida"
And back on Home the top bar is a button spoken "Noa. Switch baby": Noa stays the current baby
```

**Test data**

- typed “Noa”
- typed “Ida”
- a fresh US install with the one baby named "Noa"; then a second baby "Ida" added in Settings

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: type “Noa” at 159,151<br>
   <img src="step-03.png" width="512" alt="step 3: after: type “Noa” at 159,151">

4. after: click at 159,375<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 159,375">

5. after: click at 159,605<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,605">

6. after: click at 288,22<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 288,22">

7. after: click at 289,26<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 289,26">

8. after: wait 1 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 1 s">

9. after: click at 73,317<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 73,317">

10. after: type “Ida” at 159,89<br>
   <img src="step-10.png" width="512" alt="step 10: after: type “Ida” at 159,89">

11. after: click at 275,288<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 275,288">

**The screen it ended on**, after: click at 26,26

<img src="final.png" width="512" alt="adding a second baby: the final screen">
