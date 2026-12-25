# SwitchBaby · the switch baby sheet

✅ **Holds.** After tapping the top bar's "Noa. Switch baby" button, a bottom sheet titled "Switch baby" shows, listing Noa (radio filled, read as "Noa · selected · radiobutton") and Ida (radio empty, "Ida · radiobutton"), with a "Cancel" button beside the title.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the switch baby sheet
Given two babies, "Noa" and "Ida", with Noa the current baby on Home
When the parent taps the top bar's button spoken "Noa. Switch baby"
Then a sheet titled "Switch baby" lists Noa and Ida, with Noa chosen, and Cancel
```

**Test data**

- typed “Ida”
- a second baby named "Ida", added in Settings next to the existing baby "Noa", with Noa kept as the current baby

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 289,26<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 289,26">

3. after: wait 1.5 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1.5 s">

4. after: click at 73,317<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 73,317">

5. after: type “Ida” at 159,89<br>
   <img src="step-05.png" width="512" alt="step 5: after: type “Ida” at 159,89">

6. after: click at 275,288<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 275,288">

7. after: click at 26,27<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 26,27">

**The screen it ended on**, after: click at 40,27

<img src="final.png" width="512" alt="the switch baby sheet: the final screen">
