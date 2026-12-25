# SwitchBaby · cancelling keeps the baby

✅ **Holds.** After tapping Cancel on the Switch baby sheet with Noa chosen, the sheet is closed, Home is shown, and the top bar is still spoken "Noa. Switch baby" (screen reader list: "Noa. Switch baby · button").

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: cancelling keeps the baby
Given the Switch baby sheet with Noa chosen
When the parent taps Cancel
Then the sheet closes and the top bar is still spoken "Noa. Switch baby"
```

**Test data**

- two babies, Noa and Ida (already in the app from an earlier scenario), with Noa chosen as the current baby through the Switch baby sheet

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 37,27<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 37,27">

3. after: click at 158,600<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 158,600">

4. after: click at 40,27<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 40,27">

**The screen it ended on**, after: click at 265,548

<img src="final.png" width="512" alt="cancelling keeps the baby: the final screen">
