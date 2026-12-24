# BreastFeed · logging a breast feed with no side

✅ **Holds.** After tapping Log feed on the Breast step with both sides unticked ("No side"), the Lamp reads "Last fed" over "just now", with "8:17 PM · Breast" beneath: the feed's time and the word Breast, within the feed's own minute.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging a breast feed with no side
Given the Breast step with nothing ticked
When the parent taps Log feed
Then the Lamp reads "Last fed" over the clock minutes since the feed ("just now" within its minute) with the feed's time and "Breast"
```

**Test data**

- a breast feed at 8:17 PM with no side ticked, logged from the Breast step
- an earlier feed at 7:56 PM, Left → Right, was already there from a previous scenario

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 85,553<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 85,553">

3. after: click at 159,431<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,431">

**The screen it ended on**, after: click at 233,648

<img src="final.png" width="512" alt="logging a breast feed with no side: the final screen">
