# ForecastLines · no forecast without a week to go on

✅ **Holds.** On a new install with one feed logged just now ("Last fed just now, 1:58 PM", Today: 1 feed), the Feed, Diaper and Start sleep buttons each show only their label, with no second line. The screen reader list also reads just "Feed", "Diaper" and "Start sleep", with no forecast.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: no forecast without a week to go on
Given a new install, and a feed logged now with Just the time
Then Feed, Diaper and Start sleep have no second line
```

**Test data**

- a fresh US install with no earlier logs
- one feed logged now (1:58 PM) with Just the time

**Steps** (11)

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

6. after: click at 288,23<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 288,23">

7. after: click at 85,553<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 85,553">

8. after: scroll down at 160,640<br>
   <img src="step-08.png" width="512" alt="step 8: after: scroll down at 160,640">

9. 👁 watched, 1.1 s after click at 160,641<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 160,641">

10. 👁 watched, 2.1 s after click at 160,641<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 160,641">

11. 👁 watched, 3.1 s after click at 160,641<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 3.1 s after click at 160,641">

**The screen it ended on**, after: click at 160,641

<img src="final.png" width="512" alt="no forecast without a week to go on: the final screen">
