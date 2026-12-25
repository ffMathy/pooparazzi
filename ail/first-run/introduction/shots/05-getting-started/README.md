# Introduction · getting started

✅ **Holds.** After tapping "Get started" on the last page of the first run's introduction, Home shows: the title "Baby", "Last fed" with "No feeds yet", the Today summary, and the Feed, Diaper and Start sleep buttons. The introduction is no longer shown.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: getting started
Given the first run's introduction on its last page
When the parent taps "Get started"
Then Home shows
```

**Test data**

- a fresh US install with no logs, with Your baby skipped and the introduction stepped to its sixth page with Next

**Steps** (15)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 2.1 s after click at 359,712">

3. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 4.1 s after click at 359,712">

4. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.1 s after click at 359,712">

5. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 8.1 s after click at 359,712">

6. 👁 watched, click at 160,429<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 160,429">

7. after: click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 359,712">

8. after: click at 159,605<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 159,605">

9. after: click at 159,605<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 159,605">

10. after: click at 159,605<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 159,605">

11. after: click at 159,605<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 159,605">

12. after: click at 159,605<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 159,605">

13. 👁 watched, 1.1 s after click at 159,605<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 159,605">

14. 👁 watched, 2.1 s after click at 159,605<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.1 s after click at 159,605">

15. 👁 watched, 3.1 s after click at 159,605<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 3.1 s after click at 159,605">

**The screen it ended on**, after: click at 159,605

<img src="final.png" width="512" alt="getting started: the final screen">
