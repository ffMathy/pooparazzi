# TopBar · the top bar of a new install

❌ **Does not hold.** On a new install with the first run skipped without a name, the top bar reads "Baby" with the buttons History, Statistics and Settings, as the spec says. But the watch icon is spoken "Synced with watch · 1:36 PM" (a watch with a check mark), in both watched screens from 1.1 s after Home opened and on the screen now; the scenario says it is spoken "Syncing with watch…".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the top bar of a new install
Given a new install, its first run skipped without a name
Then the top bar reads "Baby" with the buttons History, Statistics and Settings
And the watch icon is spoken "Syncing with watch…", though no watch was ever paired
```

**Test data**

- a new US install with no logs, the first run skipped without a name and the intro tour skipped

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 956,497<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 956,497">

3. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.1 s after click at 359,712">

4. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.1 s after click at 359,712">

5. 👁 watched, click at 160,429<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 160,429">

6. after: click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 359,712">

7. 👁 watched, 1.1 s after click at 288,23<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 288,23">

8. 👁 watched, 2.2 s after click at 288,23<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.2 s after click at 288,23">

**The screen it ended on**, after: click at 288,23

<img src="final.png" width="512" alt="the top bar of a new install: the final screen">
