# SinceRows · a diaper shows in the second row

✅ **Holds.** The diaper row reads "Pee" over "just now · 6:41 AM", and the log message says the pee was logged at Mon 21 Dec 06:41. The screen reader reads it as "Last diaper, pee, just now, at 6:41 AM · button". No sleep has ended, so there is no first row.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a diaper shows in the second row
Given a pee diaper logged now
Then the second row reads "Pee" over "just now ·" and the diaper's time
And it is spoken "Last diaper, pee, just now, at" the diaper's time
```

**Test data**

- typed “pee”
- typed “pee now”
- a fresh US install with one pee diaper logged now (Mon 21 Dec 06:41)

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “pee” at 640,519<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “pee” at 640,519">

3. after: click at 956,527<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,527">

4. after: type “pee” at 640,527<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “pee” at 640,527">

5. after: click at 363,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 363,712">

6. after: type “pee now” at 640,527<br>
   <img src="step-06.png" width="512" alt="step 6: after: type “pee now” at 640,527">

7. after: click at 363,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 363,712">

8. after: click at 956,527<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 956,527">

9. after: type “pee now”<br>
   <img src="step-09.png" width="512" alt="step 9: after: type “pee now”">

**The screen it ended on**, after: click at 363,712

<img src="final.png" width="512" alt="a diaper shows in the second row: the final screen">
