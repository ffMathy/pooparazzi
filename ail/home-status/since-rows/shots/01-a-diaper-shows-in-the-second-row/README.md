# SinceRows · a diaper shows in the second row

✅ **Holds.** With a pee diaper logged now (04:36), Home's diaper row reads "Pee" over "just now · 4:36 AM", and the screen reader list says "Last diaper, pee, just now, at 4:36 AM · button". No sleep has ended yet, so there is no row 1, as the spec decides, and the diaper row is the only since-row shown.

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
- a fresh US install with one pee diaper logged now (Sat 26 Dec 04:36)

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “pee now” at 600,489<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “pee now” at 600,489">

3. after: click at 957,497<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 957,497">

4. after: type “pee now”<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “pee now”">

5. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 2.1 s after click at 359,712">

6. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 4.1 s after click at 359,712">

7. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 6.1 s after click at 359,712">

8. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 8.1 s after click at 359,712">

9. 👁 watched, 10.1 s after click at 359,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 10.1 s after click at 359,712">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="a diaper shows in the second row: the final screen">
