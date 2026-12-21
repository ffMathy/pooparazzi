# ForgotToLog · picking the expected time moves the feed there

✅ **Holds.** After tapping Expected, the Feed sheet's time read "6:00 AM" followed by "was 6:30 AM", and the Expected chip was picked. That is 30 minutes after the 5:29 feed, rounded to 6:00. After tapping Food the sheet closed and the Lamp reads "Last fed", "31 m", "6:00 AM · Food".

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

- a week of feeds 30 minutes apart around 05:30–06:30: three on each of Sat 19 and Sun 20 Dec, two on Fri 18 Dec, logged with New: US + a week
- Food logged an hour ago (5:29 AM, now 6:29 AM)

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
