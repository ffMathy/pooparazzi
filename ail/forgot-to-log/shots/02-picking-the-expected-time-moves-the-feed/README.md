# ForgotToLog · picking the expected time moves the feed there

✅ **Holds.** After tapping Expected, the Feed sheet's time read "2:10 PM" followed by "was 2:41 PM" (the time now), and the Expected chip was picked, with a check in place of its icon. After tapping Food, the Lamp reads "Last fed" "31 m" with "2:10 PM · Food", which is the expected time 30 minutes after the 1:41 PM feed.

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

- a week of feeds 30 minutes apart around 1:30–2:30 PM: three on each of the two days before today and two on the day before those
- Food logged an hour ago (1:41 PM on Mon 21 Dec)

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 85,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,553">

4. after: click at 97,371<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 97,371">

**The screen it ended on**, after: click at 159,575

<img src="final.png" width="512" alt="picking the expected time moves the feed there: the final screen">
