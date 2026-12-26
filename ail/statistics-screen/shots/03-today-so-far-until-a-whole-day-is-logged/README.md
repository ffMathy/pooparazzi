# StatisticsScreen · today so far until a whole day is logged

✅ **Holds.** With one feed logged now with Just the time on a fresh install, Statistics shows Feeds "1.0" and the footnote reads "No whole day has been logged yet, so these averages count today so far. From the first whole day on, they count whole days up to yesterday."

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: today so far until a whole day is logged
Given a feed logged now with Just the time, and nothing before it
When the parent opens Statistics
Then Feeds reads "1.0" and the footnote reads "No whole day has been logged yet, so these averages count today so far. From the first whole day on, they count whole days up to yesterday."
```

**Test data**

- a fresh US install with one feed logged now with Just the time, and nothing before it

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 956,498<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 956,498">

3. 👁 watched, 3.6 s after click at 358,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.6 s after click at 358,712">

4. 👁 watched, click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 160,429">

5. after: click at 358,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 358,712">

6. after: click at 288,23<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 288,23">

7. after: click at 85,553<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 85,553">

8. after: wait 1.5 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 1.5 s">

**The screen it ended on**, after: click at 247,26

<img src="final.png" width="512" alt="today so far until a whole day is logged: the final screen">
