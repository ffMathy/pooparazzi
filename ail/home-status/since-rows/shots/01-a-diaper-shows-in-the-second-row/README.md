# SinceRows · a diaper shows in the second row

✅ **Holds.** The second row, under Awake, reads "Pee" over "just now · 10:04 AM", the time the diaper was logged, and the screen reader list says "Last diaper, pee, just now, at 10:04 AM".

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
- a sleep from 8:04 AM to 9:04 AM today, so the first row (Awake) shows
- a pee diaper logged now, at 10:04 AM

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 2h to 1h; pee now” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 2h to 1h; pee now” at 630,490">

3. after: click at 957,498<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 957,498">

4. after: type “sleep 2h to 1h; pee now” at 630,490<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 2h to 1h; pee now” at 630,490">

5. 👁 watched, 2.2 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 2.2 s after click at 359,712">

6. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 4.1 s after click at 359,712">

7. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 6.1 s after click at 359,712">

8. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 8.1 s after click at 359,712">

9. 👁 watched, 10.2 s after click at 359,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 10.2 s after click at 359,712">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="a diaper shows in the second row: the final screen">
