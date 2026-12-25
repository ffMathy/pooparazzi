# Settings · back returns to home

✅ **Holds.** With Settings opened from Home, one tap on its Back icon brought Home back: the screen shows "Baby" with History, Statistics and Settings, "Last fed" with "No feeds yet", Today's totals, and the Feed, Diaper and Start sleep buttons. It stayed on Home in the screens watched afterwards.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: back returns to home
Given Settings opened from Home
When the parent taps Back
Then Home shows again
```

**Test data**

- a fresh US install with its first run and tour skipped, nothing logged

**Steps** (14)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.1 s after click at 359,712">

3. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 6.1 s after click at 359,712">

4. 👁 watched, click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 160,429">

5. 👁 watched, 1.1 s after click at 160,429<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 160,429">

6. 👁 watched, 2.1 s after click at 160,429<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.1 s after click at 160,429">

7. 👁 watched, click at 288,23<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 288,23">

8. 👁 watched, 1.2 s after click at 288,23<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.2 s after click at 288,23">

9. 👁 watched, 2.2 s after click at 288,23<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.2 s after click at 288,23">

10. 👁 watched, click at 289,27<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 289,27">

11. 👁 watched, 1.1 s after click at 289,27<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 289,27">

12. 👁 watched, click at 26,27<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 26,27">

13. 👁 watched, 1.2 s after click at 26,27<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.2 s after click at 26,27">

14. 👁 watched, 2.2 s after click at 26,27<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.2 s after click at 26,27">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="back returns to home: the final screen">
