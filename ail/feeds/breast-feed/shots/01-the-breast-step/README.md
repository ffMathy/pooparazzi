# BreastFeed · the Breast step

✅ **Holds.** After tapping Breast, the sheet's title reads "Breast" over "5:34 AM · was 5:54 AM" (20 minutes before now), and the −15m, −10m, −5m and +5m nudges are still there. Under them it reads "Tick the sides in the order you fed. Optional." over the Left and Right tiles, both unticked (TalkBack: "not checked"). The order reads "No side", next to the "Log feed" button.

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

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 85,553<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 85,553">

3. after: click at 52,562<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 52,562">

4. after: click at 85,553<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 85,553">

5. after: click at 52,371<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 52,371">

6. after: click at 196,371<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 196,371">

**The screen it ended on**, after: click at 160,430

<img src="final.png" width="512" alt="the Breast step: the final screen">
