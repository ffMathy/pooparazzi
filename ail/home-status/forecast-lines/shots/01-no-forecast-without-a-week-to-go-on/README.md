# ForecastLines · no forecast without a week to go on

✅ **Holds.** On a new install with one feed logged now via Just the time (Home shows "Last fed just now, 7:55 PM", Today 1 feed), the Feed, Diaper and Start sleep buttons show only their icon and label, with no second line. The screen reader list also reads just "Feed", "Diaper" and "Start sleep", with no forecast.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: no forecast without a week to go on
Given a new install, and a feed logged now with Just the time
Then Feed, Diaper and Start sleep have no second line
```

**Test data**

- a new US install with onboarding and the tour skipped
- one feed logged now (7:55 PM) with Just the time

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

5. after: click at 85,553<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 85,553">

**The screen it ended on**, after: click at 160,641

<img src="final.png" width="512" alt="no forecast without a week to go on: the final screen">
