# StatisticsScreen · today so far until a whole day is logged

✅ **Holds.** On a fresh install with one feed logged now with Just the time, Statistics shows Feeds "1.0" (spoken "Feeds. Last 30 days: 1.0 a day.") and the footnote reads "No whole day has been logged yet, so these averages count today so far. From the first whole day on, they count whole days up to yesterday."

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: today so far until a whole day is logged
Given a feed logged now with Just the time, and nothing before it
When the parent opens Statistics
Then Feeds reads "1.0" and the footnote reads "No whole day has been logged yet, so these averages count today so far. From the first whole day on, they count whole days up to yesterday."
```

**Test data**

- a new US install with nothing logged before
- one feed logged now with Just the time

**Steps** (15)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 956,498<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 956,498">

3. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.1 s after click at 359,712">

4. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.1 s after click at 359,712">

5. 👁 watched, click at 160,429<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 160,429">

6. 👁 watched, 1.1 s after click at 160,429<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 160,429">

7. 👁 watched, click at 288,23<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 288,23">

8. 👁 watched, 1.2 s after click at 288,23<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.2 s after click at 288,23">

9. 👁 watched, click at 85,553<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 85,553">

10. 👁 watched, 1.1 s after click at 85,553<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 85,553">

11. 👁 watched, click at 136,641<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 136,641">

12. 👁 watched, 1.1 s after click at 136,641<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 136,641">

13. 👁 watched, click at 247,26<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 247,26">

14. 👁 watched, 1.1 s after click at 247,26<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 247,26">

15. 👁 watched, 2.1 s after click at 247,26<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.1 s after click at 247,26">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="today so far until a whole day is logged: the final screen">
