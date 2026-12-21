# Introduction · skipping the introduction

✅ **Holds.** After tapping Skip on page 3 of the first run's introduction, Home shows: the Baby header with History, Statistics and Settings, "Last fed" with "No feeds yet", the Today summary, and the Feed, Diaper and Start sleep buttons.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: skipping the introduction
Given the first run's introduction on its third page
When the parent taps Skip
Then Home shows
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 159,605<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 159,605">

3. after: click at 159,605<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,605">

4. after: click at 363,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 363,712">

5. after: click at 159,429<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,429">

6. after: click at 159,605<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,605">

7. after: click at 159,605<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,605">

**The screen it ended on**, after: click at 288,22

<img src="final.png" width="512" alt="skipping the introduction: the final screen">
