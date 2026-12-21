# BreastFeed · logging a breast feed with no side

✅ **Holds.** After one tap on Log feed with no side ticked, the sheet closed. The Lamp reads "Last fed" over "just now" with "2:08 PM · Breast" under it, which is the feed's time and the word Breast. The screen reader reads it as "Last feed, breast, just now, at 2:08 PM". The "Couldn't save" badge is the phone's own, from having no Play services.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging a breast feed with no side
Given the Breast step with nothing ticked
When the parent taps Log feed
Then the Lamp reads "Last fed" over the clock minutes since the feed ("just now" within its minute) with the feed's time and "Breast"
```

**Test data**

- a breast feed logged now (2:08 PM) with no side ticked

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 85,553<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 85,553">

3. after: click at 160,431<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,431">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="logging a breast feed with no side: the final screen">
