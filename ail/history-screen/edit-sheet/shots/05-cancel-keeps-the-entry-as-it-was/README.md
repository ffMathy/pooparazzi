# EditSheet · Cancel keeps the entry as it was

✅ **Holds.** After Fell asleep was nudged −5m and Cancel was tapped, the edit sheet closed and History on Yesterday · Thu 24 Dec shows the row still reading "Sleep · 1h 00m" over "1:00 PM – 2:00 PM", with the day's sleep total still 1h 00m.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Cancel keeps the entry as it was
Given the edit sheet of a sleep yesterday from 1:00 PM to 2:00 PM, Fell asleep nudged −5m
When the parent taps Cancel
Then the sheet closes and the row still reads "Sleep · 1h 00m" over "1:00 PM – 2:00 PM"
```

**Test data**

- a sleep yesterday (Thu 24 Dec) from 1:00 PM to 2:00 PM, already in the app from an earlier scenario
- an unsaved −5m nudge of Fell asleep in its edit sheet, discarded by Cancel

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 60,615<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 60,615">

3. after: click at 160,298<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,298">

4. after: click at 52,235<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 52,235">

**The screen it ended on**, after: click at 60,615

<img src="final.png" width="512" alt="Cancel keeps the entry as it was: the final screen">
