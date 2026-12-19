# SinceRows · a diaper shows in the second row

✅ **Holds.** After logging a pee diaper, the diaper row on Home reads "Pee" over "just now · 4:00 PM". There is no first row, because no sleep has ended. The TalkBack list reads "Last diaper, pee, just now, at 4:00 PM · button".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a diaper shows in the second row
Given a pee diaper logged now
Then the second row reads "Pee" over "just now ·" and the diaper's time
And it is spoken "Last diaper, pee, just now, at" the diaper's time
```

**Test data**

- a pee diaper logged now (4:00 PM) on a fresh US install, with onboarding skipped

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 382,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 382,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 233,553<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 233,553">

6. after: click at 87,565<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 87,565">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="a diaper shows in the second row: the final screen">
