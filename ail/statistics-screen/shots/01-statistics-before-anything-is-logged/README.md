# StatisticsScreen · Statistics before anything is logged

✅ **Holds.** After a fresh install (New: US) and tapping Statistics on Home, the screen reads "Statistics" with a Back button and a "History" button, and shows "Statistics start as soon as something is logged."

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Statistics before anything is logged
Given a new install
When the parent taps Statistics on Home
Then "Statistics" opens with Back and a History button, and reads "Statistics start as soon as something is logged."
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 956,527<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 956,527">

3. after: click at 363,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 363,712">

4. after: click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,429">

5. after: click at 288,23<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 288,23">

6. after: click at 246,27<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 246,27">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="Statistics before anything is logged: the final screen">
