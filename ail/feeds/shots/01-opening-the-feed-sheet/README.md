# Feeds · opening the Feed sheet

✅ **Holds.** After tapping Feed, a bottom sheet titled "Feed" opened over Home, showing "10:58 AM" on its own line under the title and Cancel at the end; its pane is read as "Feed · 10:58 AM". It shows one row of nudges, −15m, −10m, −5m and +5m, and +5m is disabled (dimmed, read as "5 minutes later · button, disabled"). Below them are the rows Breast "Then the sides, if you like", Bottle "Then milk or formula and the amount, if you like", Food, and the outlined Just the time. Two things outside the scenario: Home showed a "Couldn't save · Tap to retry" indicator, and Today read "0 feeds, 0 pee, 0 poop, less than a minute sleep".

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

- a 22-minute sleep, left by an earlier scenario, deleted from History so nothing was logged

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 159,641<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 159,641">

3. after: click at 233,647<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 233,647">

4. after: click at 204,26<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 204,26">

5. after: click at 159,298<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,298">

6. after: click at 263,59<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 263,59">

7. after: click at 26,26<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 26,26">

**The screen it ended on**, after: click at 85,552

<img src="final.png" width="512" alt="opening the Feed sheet: the final screen">
