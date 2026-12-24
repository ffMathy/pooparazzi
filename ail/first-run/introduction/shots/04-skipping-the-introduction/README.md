# Introduction · skipping the introduction

✅ **Holds.** After tapping Skip once on the third page of the first run's introduction, Home shows: "Baby" at the top with History, Statistics and Settings, "Last fed – No feeds yet", the Today summary, and the Feed, Diaper and Start sleep buttons. The introduction is gone.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: skipping the introduction
Given the first run's introduction on its third page
When the parent taps Skip
Then Home shows
```

**Test data**

- a fresh US install with nothing logged, Your baby skipped, and the introduction stepped to its third page with Next

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.6 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.6 s after click at 359,712">

3. 👁 watched, click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, click at 160,429">

4. 👁 watched, 1.1 s after click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 160,429">

5. 👁 watched, click at 160,605<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 160,605">

6. 👁 watched, 0.8 s after click at 160,605<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.8 s after click at 160,605">

7. 👁 watched, click at 160,605<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 160,605">

8. 👁 watched, 0.9 s after click at 160,605<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.9 s after click at 160,605">

9. 👁 watched, click at 288,23<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 288,23">

10. 👁 watched, 0.9 s after click at 288,23<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.9 s after click at 288,23">

11. 👁 watched, 1.8 s after click at 288,23<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.8 s after click at 288,23">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="skipping the introduction: the final screen">
