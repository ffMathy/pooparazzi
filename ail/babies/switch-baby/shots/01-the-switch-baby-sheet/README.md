# SwitchBaby · the switch baby sheet

✅ **Holds.** After tapping the top bar's "Noa. Switch baby" button, a bottom sheet titled "Switch baby" shows Cancel at the end of the title row, and lists Noa (its radio filled, read "Noa · selected · radiobutton") and Ida (radio empty).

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
- a second baby "Ida" added in Settings, with Noa kept as the current baby

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 289,27<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 289,27">

3. after: click at 73,317<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 73,317">

4. after: type “Ida” at 159,89<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “Ida” at 159,89">

5. after: click at 275,287<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 275,287">

6. after: click at 26,26<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 26,26">

**The screen it ended on**, after: click at 40,26

<img src="final.png" width="512" alt="the switch baby sheet: the final screen">
