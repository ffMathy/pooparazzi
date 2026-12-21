# Feeds · opening the Feed sheet

✅ **Holds.** After one tap on Feed from Home, which showed "Last fed" and "No feeds yet", a bottom sheet opened. It shows the title "Feed" over the time line "6:32 PM" (the stamp from the tap; the pane is read as "Feed · 6:32 PM"), with "Cancel" at the end. Under them are the nudges −15m, −10m, −5m and +5m; +5m is greyed out and the screen reader reads it as "5 minutes later · button, disabled". The rows are Breast "Then the sides, if you like", Bottle "Then milk or formula and the amount, if you like" (on two lines), Food, and Just the time, which is outlined.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: opening the Feed sheet
Given the baby is awake on Home with nothing logged
When the parent taps Feed
Then the sheet "Feed" opens over the time now, with Cancel
And it offers the nudges −15m, −10m, −5m and +5m, of which +5m can't be tapped
And it offers Breast "Then the sides, if you like", Bottle "Then milk or formula and the amount, if you like", Food and Just the time
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

**The screen it ended on**, after: click at 85,553

<img src="final.png" width="512" alt="opening the Feed sheet: the final screen">
