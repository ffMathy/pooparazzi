# BreastFeed · logging a breast feed with no side

✅ **Holds.** After one tap on Log feed with both sides unticked (order "No side"), the sheet closed and the Lamp reads "Last fed" over "just now" with "12:40 PM · Breast", the feed's own time. Before it, the Lamp showed the older feed: 20m, 12:20 PM, Left → Right.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging a breast feed with no side
Given the Breast step with nothing ticked
When the parent taps Log feed
Then the Lamp reads "Last fed" over the clock minutes since the feed ("just now" within its minute) with the feed's time and "Breast"
```

**Test data**

- a breast feed logged at 12:40 PM with no side ticked
- an earlier breast feed at 12:20 PM, Left → Right, already on the phone from a previous scenario

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 830,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 830,712">

3. after: click at 830,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 830,712">

**The screen it ended on**, after: click at 830,712

<img src="final.png" width="512" alt="logging a breast feed with no side: the final screen">
