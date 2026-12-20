# SwitchBaby · cancelling keeps the baby

✅ **Holds.** After tapping Cancel the Switch baby sheet is gone: Home shows with 'Noa' in the top bar, and the screen reader list's first item reads 'Noa. Switch baby · button', so the baby is unchanged.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: cancelling keeps the baby
Given the Switch baby sheet with Noa chosen
When the parent taps Cancel
Then the sheet closes and the top bar is still spoken "Noa. Switch baby"
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 36,26<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 36,26">

3. after: click at 150,600<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 150,600">

4. after: click at 36,26<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 36,26">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="cancelling keeps the baby: the final screen">
