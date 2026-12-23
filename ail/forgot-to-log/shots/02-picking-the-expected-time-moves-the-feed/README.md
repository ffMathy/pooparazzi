# ForgotToLog · picking the expected time moves the feed there

✅ **Holds.** After tapping Expected 12:45 PM, the sheet's time read "12:45 PM · was 1:16 PM" and the Expected chip was picked (filled, with a check). After tapping Food, the Lamp reads "Last fed", 31 m, "12:45 PM · Food", which is the expected time.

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

- Food feeds at 12:30 and 13:00 three days ago (Sun 20 Dec)
- Food feeds at 12:30, 13:00 and 13:30 on each of the two days before today (Mon 21 and Tue 22 Dec)
- Food logged an hour ago today, at 12:16 PM (now 1:16 PM)
- The feed saved through the sheet: Food at the expected 12:45 PM

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 86,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 86,553">

4. after: click at 102,372<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 102,372">

**The screen it ended on**, after: click at 159,576

<img src="final.png" width="512" alt="picking the expected time moves the feed there: the final screen">
