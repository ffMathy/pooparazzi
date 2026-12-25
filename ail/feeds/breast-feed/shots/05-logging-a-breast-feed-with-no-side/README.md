# BreastFeed · logging a breast feed with no side

✅ **Holds.** After tapping Log feed on the Breast step with nothing ticked ("No side"), the sheet closed and the Lamp reads "Last fed" over "just now", with "1:54 AM · Breast" beneath it. The screen reader list agrees: "Last feed, breast, just now, at 1:54 AM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging a breast feed with no side
Given the Breast step with nothing ticked
When the parent taps Log feed
Then the Lamp reads "Last fed" over the clock minutes since the feed ("just now" within its minute) with the feed's time and "Breast"
```

**Test data**

- a breast feed logged at 1:54 AM with no side ticked
- an earlier breast feed at 1:34 AM, Left → Right, already in the app

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1.5 s">

3. after: wait 1.5 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1.5 s">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="logging a breast feed with no side: the final screen">
