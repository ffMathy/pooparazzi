# Settings · back returns to home

✅ **Holds.** Settings had been opened from Home with the Settings button. After one tap on Back, Home shows again: the "Baby" title with the History, Statistics and Settings buttons, "Last fed" with "No feeds yet", Today's counts, and the Feed, Diaper and Start sleep buttons.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: back returns to home
Given Settings opened from Home
When the parent taps Back
Then Home shows again
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 26,26<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 26,26">

3. after: click at 289,26<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 289,26">

**The screen it ended on**, after: click at 26,26

<img src="final.png" width="512" alt="back returns to home: the final screen">
