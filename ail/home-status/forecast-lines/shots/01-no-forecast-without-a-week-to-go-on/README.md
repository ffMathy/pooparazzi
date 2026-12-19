# ForecastLines · no forecast without a week to go on

✅ **Holds.** After a new install and one feed logged with Just the time (Last fed 1m, 4:07 PM; Today 1 feed), the Feed, Diaper and Start sleep buttons each show only their label with no second line, and TalkBack reads just "Feed · button", "Diaper · button", "Start sleep · button" with no forecast.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: no forecast without a week to go on
Given a new install, and a feed logged now with Just the time
Then Feed, Diaper and Start sleep have no second line
```

**Test data**

- one feed logged with Just the time at 4:07 PM on a new US install

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 382,711<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 382,711">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 85,552<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 85,552">

**The screen it ended on**, after: click at 159,642

<img src="final.png" width="512" alt="no forecast without a week to go on: the final screen">
