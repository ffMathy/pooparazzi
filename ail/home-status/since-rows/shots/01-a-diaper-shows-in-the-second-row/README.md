# SinceRows · a diaper shows in the second row

✅ **Holds.** With a pee diaper logged now (Wed 23 Dec 17:20), Home's second row, under "Awake", reads "Pee" over "just now · 5:20 PM", and the screen reader list reads "Last diaper, pee, just now, at 5:20 PM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a diaper shows in the second row
Given a pee diaper logged now
Then the second row reads "Pee" over "just now ·" and the diaper's time
And it is spoken "Last diaper, pee, just now, at" the diaper's time
```

**Test data**

- typed “sleep 2h to 1h; pee now”
- a sleep from 2 hours ago to 1 hour ago (3:20 PM to 4:20 PM), so the first row shows Awake
- a pee diaper logged now (5:20 PM)

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 2h to 1h; pee now” at 600,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 2h to 1h; pee now” at 600,490">

3. after: click at 956,498<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,498">

4. after: type “sleep 2h to 1h; pee now” at 600,490<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 2h to 1h; pee now” at 600,490">

5. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.1 s after click at 359,712">

6. 👁 watched, 6.2 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 6.2 s after click at 359,712">

7. 👁 watched, 9.2 s after click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 9.2 s after click at 359,712">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="a diaper shows in the second row: the final screen">
