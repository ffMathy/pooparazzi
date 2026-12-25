# SinceRows · a diaper shows in the second row

✅ **Holds.** The diaper row reads "Pee" over "just now · 7:48 PM", matching the pee logged at 19:48, and the screen reader list reads "Last diaper, pee, just now, at 7:48 PM · button". No sleep has ended, so there is no row 1, as the spec says, and the diaper row (row 2) stands alone.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a diaper shows in the second row
Given a pee diaper logged now
Then the second row reads "Pee" over "just now ·" and the diaper's time
And it is spoken "Last diaper, pee, just now, at" the diaper's time
```

**Test data**

- typed “pee now”
- a fresh US install with one pee diaper logged now (Fri 25 Dec 19:48)

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “pee now” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “pee now” at 630,490">

3. after: click at 956,498<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,498">

4. after: type “pee now” at 630,490<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “pee now” at 630,490">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="a diaper shows in the second row: the final screen">
