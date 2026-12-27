# Settings · back returns to home

✅ **Holds.** With Settings opened from Home, one tap on the Back arrow returned to Home: it shows "Baby" with the History, Statistics and Settings buttons, "Last fed" with "No feeds yet", the Today summary, and the Feed, Diaper and Start sleep buttons. Nothing of Settings remains on screen.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: back returns to home
Given Settings opened from Home
When the parent taps Back
Then Home shows again
```

**Test data**

- a fresh US install with its first run skipped: default baby "Baby", nothing logged

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,23">

5. after: click at 289,27<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 289,27">

**The screen it ended on**, after: click at 26,27

<img src="final.png" width="512" alt="back returns to home: the final screen">
