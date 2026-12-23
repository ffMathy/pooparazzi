# SinceRows · a diaper shows in the second row

✅ **Holds.** After saving a pee diaper at 7:37 PM, the second row (below "Awake") reads "Pee" over "just now · 7:37 PM", and the screen reader list reads "Last diaper, pee, just now, at 7:37 PM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a diaper shows in the second row
Given a pee diaper logged now
Then the second row reads "Pee" over "just now ·" and the diaper's time
And it is spoken "Last diaper, pee, just now, at" the diaper's time
```

**Test data**

- typed “sleep 2h to 1h”
- a sleep from 2 hours ago to 1 hour ago (5:36 PM to 6:36 PM), so the first row shows Awake
- a pee diaper logged now (7:37 PM) through Home's Diaper button

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 2h to 1h” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 2h to 1h” at 630,490">

3. after: click at 957,497<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 957,497">

4. after: type “sleep 2h to 1h” at 630,490<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 2h to 1h” at 630,490">

5. 👁 watched, 3.2 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.2 s after click at 359,712">

6. 👁 watched, 6.2 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 6.2 s after click at 359,712">

7. 👁 watched, click at 233,553<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 233,553">

8. 👁 watched, 1.1 s after click at 233,553<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 233,553">

9. 👁 watched, click at 87,566<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 87,566">

10. after: click at 359,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 359,712">

11. 👁 watched, 1.1 s after click at 233,647<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 233,647">

12. 👁 watched, 2.1 s after click at 233,647<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.1 s after click at 233,647">

13. 👁 watched, 3.1 s after click at 233,647<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 3.1 s after click at 233,647">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="a diaper shows in the second row: the final screen">
