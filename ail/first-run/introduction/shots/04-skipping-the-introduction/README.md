# Introduction · skipping the introduction

✅ **Holds.** On a fresh install, tapping Skip once on the introduction's third page ("Feeds and diapers") led to Home: it shows "Baby", "Last fed" with "No feeds yet", Today's totals, and the Feed, Diaper and Start sleep buttons, with no introduction left on screen.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: skipping the introduction
Given the first run's introduction on its third page
When the parent taps Skip
Then Home shows
```

**Test data**

- a fresh US install with nothing logged, Your baby skipped, and the introduction stepped to its third page with Next twice

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.1 s after click at 359,712">

3. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 6.1 s after click at 359,712">

4. 👁 watched, click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 160,429">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. after: click at 160,605<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 160,605">

7. after: click at 160,605<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 160,605">

8. 👁 watched, 1.2 s after click at 288,23<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.2 s after click at 288,23">

9. 👁 watched, 2.1 s after click at 288,23<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 288,23">

**The screen it ended on**, after: click at 288,23

<img src="final.png" width="512" alt="skipping the introduction: the final screen">
