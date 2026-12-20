# AddBaby · adding a second baby

✅ **Holds.** After adding "Ida", Settings' reader list showed the section called "Babies" with Noa's and Ida's Name fields and the buttons "Remove Noa" and "Remove Ida". Back on Home, the reader reads the top bar as "Noa. Switch baby · button" and the bar shows "Noa", so Noa is still the current baby.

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
- a second baby named "Ida", added next to the existing baby "Noa"

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “Ida” at 159,89<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “Ida” at 159,89">

3. after: click at 275,288<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 275,288">

4. after: click at 26,26<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 26,26">

**The screen it ended on**, after: wait 1 s

<img src="final.png" width="512" alt="adding a second baby: the final screen">
