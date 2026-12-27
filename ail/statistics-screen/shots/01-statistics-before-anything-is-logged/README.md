# StatisticsScreen · Statistics before anything is logged

✅ **Holds.** On a new install with nothing logged, tapping Statistics on Home opened a screen titled "Statistics" with a Back button and a History button (the screen reader lists "Back · button" and "History · button"), and it reads "Statistics start as soon as something is logged."

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Statistics before anything is logged
Given a new install
When the parent taps Statistics on Home
Then "Statistics" opens with Back and a History button, and reads "Statistics start as soon as something is logged."
```

**Test data**

- a new US install with nothing logged, first run and welcome intro skipped

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 956,453<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 956,453">

3. 👁 watched, 3.1 s after click at 356,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.1 s after click at 356,712">

4. 👁 watched, 6.1 s after click at 356,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.1 s after click at 356,712">

5. 👁 watched, click at 160,429<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 160,429">

6. after: click at 356,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 356,712">

7. after: click at 288,23<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 288,23">

**The screen it ended on**, after: click at 247,27

<img src="final.png" width="512" alt="Statistics before anything is logged: the final screen">
