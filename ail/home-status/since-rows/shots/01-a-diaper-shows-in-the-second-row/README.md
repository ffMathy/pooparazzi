# SinceRows · a diaper shows in the second row

✅ **Holds.** After logging a pee diaper at 1:25 PM, the second row (under "Awake") reads "Pee" over "just now · 1:25 PM", and the screen reader list says "Last diaper, pee, just now, at 1:25 PM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a diaper shows in the second row
Given a pee diaper logged now
Then the second row reads "Pee" over "just now ·" and the diaper's time
And it is spoken "Last diaper, pee, just now, at" the diaper's time
```

**Test data**

- typed “sleep 3h to 2h; feed 1h”
- a sleep from 10:25 AM to 11:25 AM, so the first row is Awake
- a feed at 12:25 PM
- a pee diaper logged now (1:25 PM) through the Diaper button

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 3h to 2h; feed 1h” at 630,489<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 3h to 2h; feed 1h” at 630,489">

3. after: click at 956,498<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,498">

4. after: type “sleep 3h to 2h; feed 1h” at 630,489<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 3h to 2h; feed 1h” at 630,489">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. after: click at 233,553<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 233,553">

7. after: click at 87,566<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 87,566">

8. 👁 watched, 1.1 s after click at 233,647<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 233,647">

9. 👁 watched, 2.1 s after click at 233,647<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 233,647">

10. 👁 watched, 3.1 s after click at 233,647<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 3.1 s after click at 233,647">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="a diaper shows in the second row: the final screen">
