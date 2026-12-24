# ForgotToLog · picking the expected time moves the feed there

✅ **Holds.** With the same week and Food logged an hour ago (4:42 AM, now 5:42 AM), the Feed sheet offered Expected 5:10 AM. After tapping it, the sheet's time read "5:10 AM · was 5:42 AM" and the Expected chip was filled with a check (picked). After tapping Food, the Lamp reads "Last fed", 32 m, "5:10 AM · Food".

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

- Food at 4:30 and 5:00 three days ago
- Food at 4:30, 5:00 and 5:30 on each of the two days before today
- Food logged 60 minutes ago (4:42 AM, with the time now 5:42 AM)
- Food logged through the Feed sheet at the expected time, 5:10 AM

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 85,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,553">

4. after: click at 98,372<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 98,372">

**The screen it ended on**, after: click at 159,576

<img src="final.png" width="512" alt="picking the expected time moves the feed there: the final screen">
