# BreastFeed · logging a breast feed with no side

✅ **Holds.** After one tap on Log feed with neither side ticked (order "No side", stamp 12:22 AM), the sheet closed and the Lamp reads "Last fed" over "1 m" with "12:22 AM · Breast". The phone's clock is at 12:23 AM, so 1 minute is the clock minutes since the feed; the screen reader also reads "Last feed, breast, 1 minute ago, at 12:22 AM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging a breast feed with no side
Given the Breast step with nothing ticked
When the parent taps Log feed
Then the Lamp reads "Last fed" over the clock minutes since the feed ("just now" within its minute) with the feed's time and "Breast"
```

**Test data**

- a breast feed logged at 12:22 AM with no side ticked
- an earlier breast feed at 12:02 AM, Left → Right, already in the app before this scenario

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 830,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 830,712">

3. after: click at 830,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 830,712">

4. after: click at 234,648<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 234,648">

**The screen it ended on**, after: click at 830,712

<img src="final.png" width="512" alt="logging a breast feed with no side: the final screen">
