# BreastFeed · the Breast step

✅ **Holds.** After tapping Breast the sheet's title reads "Breast" over "10:22 PM · was 10:42 PM": the same time, 20 minutes back, with "was" the time now. The nudges −15m, −10m, −5m and +5m are still there. Under them it reads "Tick the sides in the order you fed. Optional." over the Left and Right tiles, whose checkboxes are both unticked. Below the tiles the order reads "No side", with the Log feed button beside it.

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

- a Feed sheet opened at 10:42 PM and nudged back 20 minutes (−15m, then −5m) to 10:22 PM

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 85,553<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 85,553">

3. after: click at 52,371<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 52,371">

4. after: click at 196,371<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 196,371">

**The screen it ended on**, after: click at 159,431

<img src="final.png" width="512" alt="the Breast step: the final screen">
