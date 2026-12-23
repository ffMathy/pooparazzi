# BreastFeed · logging a breast feed with no side

✅ **Holds.** With both sides unticked and the order reading "No side", tapping Log feed closed the sheet, and the Lamp reads "Last fed" over "just now" with "7:02 PM · Breast". The screen reader line agrees: "Last feed, breast, just now, at 7:02 PM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging a breast feed with no side
Given the Breast step with nothing ticked
When the parent taps Log feed
Then the Lamp reads "Last fed" over the clock minutes since the feed ("just now" within its minute) with the feed's time and "Breast"
```

**Test data**

- a breast feed logged at 7:02 PM with no side ticked
- an earlier feed at 6:41 PM, Left → Right, already in the app from a previous scenario

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 85,553<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 85,553">

3. after: click at 159,431<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,431">

4. 👁 watched, 1.1 s after click at 234,648<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 234,648">

5. 👁 watched, 2.1 s after click at 234,648<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 2.1 s after click at 234,648">

6. 👁 watched, 3.1 s after click at 234,648<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 3.1 s after click at 234,648">

**The screen it ended on**, after: click at 234,648

<img src="final.png" width="512" alt="logging a breast feed with no side: the final screen">
