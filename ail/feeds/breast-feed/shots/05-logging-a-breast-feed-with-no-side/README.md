# BreastFeed · logging a breast feed with no side

✅ **Holds.** After tapping Log feed once with nothing ticked, the sheet closed and the Lamp reads "Last fed" over "20 m" with "4:56 AM · Breast". That matches the clock minutes from the 4:56 AM feed to 5:16 AM now, and no side order is shown.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging a breast feed with no side
Given the Breast step with nothing ticked
When the parent taps Log feed
Then the Lamp reads "Last fed" over the clock minutes since the feed ("just now" within its minute) with the feed's time and "Breast"
```

**Test data**

- a breast feed with no side ticked, logged at 4:56 AM (nudged back 20 minutes from 5:16 AM)

**Steps** (1)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

**The screen it ended on**, after: wait 2 s

<img src="final.png" width="512" alt="logging a breast feed with no side: the final screen">
