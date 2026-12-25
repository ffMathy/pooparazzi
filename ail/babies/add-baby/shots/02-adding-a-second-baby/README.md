# AddBaby · adding a second baby

✅ **Holds.** After adding "Ida", Settings showed the section "Babies" with the Name fields of Noa and Ida, and the screen reader list had "Remove Noa · button" and "Remove Ida · button". Back on Home the top bar shows "Noa" with a chevron and is read as "Noa. Switch baby · button", so Noa stays the current baby.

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

- typed “Ida”
- a first baby named Noa, the only baby in Settings
- a second baby named Ida, added through the Add a baby dialog without a birth date

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 220,289<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 220,289">

3. after: click at 73,317<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 73,317">

4. after: type “Ida” at 159,89<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “Ida” at 159,89">

5. after: click at 275,288<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 275,288">

6. after: scroll down at 600,130<br>
   <img src="step-06.png" width="512" alt="step 6: after: scroll down at 600,130">

7. after: click at 26,27<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 26,27">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="adding a second baby: the final screen">
