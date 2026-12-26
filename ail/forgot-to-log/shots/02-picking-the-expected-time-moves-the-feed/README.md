# ForgotToLog · picking the expected time moves the feed there

✅ **Holds.** After tapping Expected, the Feed sheet's time read "9:35 PM · was 10:05 PM" and the Expected 9:35 PM chip was picked (filled, with a check). After tapping Food, the Lamp reads "Last fed", 30 m, "9:35 PM · Food", which is the expected time.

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

- feeds (food) 3 days ago at 21:00 and 21:30
- feeds (food) 2 days ago at 21:00, 21:30 and 22:00
- feeds (food) 1 day ago at 21:00, 21:30 and 22:00
- Food logged an hour ago (about 9:04 PM today)
- Food logged from the Feed sheet at the expected time, 9:35 PM

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 265,441<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 265,441">

3. after: click at 85,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,553">

4. after: click at 98,372<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 98,372">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="picking the expected time moves the feed there: the final screen">
