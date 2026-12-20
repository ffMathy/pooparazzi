# BreastFeed · the Breast step

✅ **Holds.** After tapping Breast, the sheet's title reads "Breast" over "11:41 PM · was 12:01 AM" (20 minutes before now), and the nudges −15m, −10m, −5m and +5m are still there. Under them it reads "Tick the sides in the order you fed. Optional." over the Left and Right tiles, both with empty checkboxes; the screen reader also reads both as "not checked". Below the tiles the order reads "No side", with a "Log feed" button.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the Breast step
Given the Feed sheet opened now and nudged back 20 minutes
When the parent taps Breast
Then the sheet's title reads "Breast" over the same time, 20 minutes ago with "was" the time now, and the nudges stay
And it reads "Tick the sides in the order you fed. Optional." over Left and Right, both unticked
And the order reads "No side", with Log feed
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 85,553<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 85,553">

6. after: click at 52,371<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 52,371">

7. after: click at 195,371<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 195,371">

**The screen it ended on**, after: click at 159,430

<img src="final.png" width="512" alt="the Breast step: the final screen">
