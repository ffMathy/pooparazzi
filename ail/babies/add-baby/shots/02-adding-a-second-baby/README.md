# AddBaby · adding a second baby

✅ **Holds.** After adding Ida, Settings called the section "Babies", with fields for Noa and Ida and buttons spoken "Remove Noa" and "Remove Ida". Back on Home, the top bar shows "Noa" and TalkBack reads it as "Noa. Switch baby · button", so Noa stays the current baby.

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
- a fresh US install whose only baby was named "Noa" during onboarding
- a second baby named "Ida", added from Settings with no birth date

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 364,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 364,712">

3. after: type “Noa” at 159,150<br>
   <img src="step-03.png" width="512" alt="step 3: after: type “Noa” at 159,150">

4. after: click at 159,375<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 159,375">

5. after: click at 159,605<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,605">

6. after: click at 288,23<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 288,23">

7. after: click at 289,26<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 289,26">

8. after: click at 72,317<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 72,317">

9. after: type “Ida” at 159,89<br>
   <img src="step-09.png" width="512" alt="step 9: after: type “Ida” at 159,89">

10. after: click at 275,288<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 275,288">

11. after: click at 26,26<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 26,26">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="adding a second baby: the final screen">
