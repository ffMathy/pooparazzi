# SinceRows · a diaper shows in the second row

✅ **Holds.** After logging a pee diaper now, the second row (under Awake) reads "Pee" over "just now · 10:14 PM", the diaper's time, and the screen reader list speaks it as "Last diaper, pee, just now, at 10:14 PM".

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
- a sleep from 2 hours ago to 1 hour ago (20:13 to 21:13), so the first row shows Awake
- a first pee diaper at 10:13 PM, saved as the minute turned
- a second pee diaper logged now at 10:14 PM, the one checked

**Steps** (15)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 2h to 1h” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 2h to 1h” at 630,490">

3. after: click at 956,498<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,498">

4. after: type “sleep 2h to 1h” at 630,490<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 2h to 1h” at 630,490">

5. 👁 watched, 4.2 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 4.2 s after click at 359,712">

6. 👁 watched, click at 233,553<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 233,553">

7. 👁 watched, 1.1 s after click at 233,553<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 233,553">

8. 👁 watched, click at 87,566<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 87,566">

9. after: click at 359,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 359,712">

10. 👁 watched, 1.1 s after click at 233,647<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 233,647">

11. 👁 watched, 2.1 s after click at 233,647<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 233,647">

12. 👁 watched, click at 710,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 710,712">

13. after: click at 233,647<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 233,647">

14. after: click at 830,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 830,712">

15. after: click at 830,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 830,712">

**The screen it ended on**, after: click at 830,712

<img src="final.png" width="512" alt="a diaper shows in the second row: the final screen">
