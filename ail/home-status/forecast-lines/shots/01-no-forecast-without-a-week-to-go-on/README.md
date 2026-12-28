# ForecastLines · no forecast without a week to go on

✅ **Holds.** On a new install with one feed logged now with Just the time (Home reads "Last fed just now, 2:46 AM" and Today shows 1 feed), the Feed, Diaper and Start sleep buttons each show only their icon and label, with no second line.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: no forecast without a week to go on
Given a new install, and a feed logged now with Just the time
Then Feed, Diaper and Start sleep have no second line
```

**Test data**

- a new install with the first run skipped
- one feed logged now (2:46 AM) with Just the time

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,429<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,429">

3. after: click at 288,23<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 288,23">

4. after: click at 85,553<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 85,553">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="no forecast without a week to go on: the final screen">
