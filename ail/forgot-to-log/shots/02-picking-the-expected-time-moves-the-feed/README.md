# ForgotToLog · picking the expected time moves the feed there

✅ **Holds.** After tapping Expected, the sheet's time read 5:10 AM followed by "was" 5:39 AM, and the Expected chip was picked (seen on step 4's screen). After tapping Food, the Lamp reads "Last fed" 29 m, "5:10 AM · Food": the expected time, 30 minutes after the feed logged at 4:39, rounded to 5 minutes.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: picking the expected time moves the feed there
Given the same week, Food logged an hour ago, and the Feed sheet offering Expected
When the parent taps Expected and then Food
Then the sheet's time reads the expected time, followed by "was" and the time now, and Expected is picked
And the Lamp reads "Last fed" at the expected time, with "Food"
```

**Test data**

- a fresh US install with feeds at 3d 05:00 and 05:30, 2d 04:30, 05:00 and 05:30, and 1d 04:30, 05:00 and 05:30, plus Food logged 1h ago (now Sun 20 Dec 05:39)

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 364,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 364,712">

3. after: click at 85,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,553">

4. after: click at 98,372<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 98,372">

**The screen it ended on**, after: click at 159,576

<img src="final.png" width="512" alt="picking the expected time moves the feed there: the final screen">
