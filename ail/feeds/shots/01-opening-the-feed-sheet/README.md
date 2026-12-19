# Feeds · opening the Feed sheet

✅ **Holds.** After a fresh install and skipping onboarding, Home showed 'No feeds yet' and 'Start sleep', so the baby was awake with nothing logged. Tapping Feed opened a bottom sheet titled "Feed" with the time line "11:52 AM" under it and Cancel at the end; the screen reader lists its window as "Feed · 11:52 AM". Under them are the nudges −15m, −10m, −5m and +5m, and +5m is greyed and read as "5 minutes later · button, disabled". The rows are Breast "Then the sides, if you like", Bottle "Then milk or formula and the amount, if you like", Food, and an outlined Just the time.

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

2. after: click at 394,711<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 394,711">

3. after: click at 159,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

**The screen it ended on**, after: click at 85,552

<img src="final.png" width="512" alt="opening the Feed sheet: the final screen">
