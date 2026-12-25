# TopBar · the top bar opens History, Statistics and Settings

✅ **Holds.** On a new install ("Baby", "No feeds yet"), tapping History opened the screen titled "History", tapping Statistics opened "Statistics" and tapping Settings opened "Settings". The back arrow returned to Home each time, and Home is on the screen now with its top bar, Feed, Diaper and Start sleep.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the top bar opens History, Statistics and Settings
Given a new install
When the parent taps History, goes back, taps Statistics, goes back and taps Settings
Then each opens its screen ("History", "Statistics", "Settings"), and back returns to Home
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 204,26<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 204,26">

3. after: wait 1.5 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1.5 s">

4. after: click at 26,27<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 26,27">

5. after: wait 1.5 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 1.5 s">

6. 👁 watched, 1.1 s after click at 247,26<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 247,26">

7. 👁 watched, click at 26,27<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 26,27">

8. 👁 watched, 1.1 s after click at 26,27<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 26,27">

9. 👁 watched, click at 289,26<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 289,26">

10. 👁 watched, 1.2 s after click at 289,26<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.2 s after click at 289,26">

11. 👁 watched, click at 26,27<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 26,27">

12. 👁 watched, 1.4 s after click at 26,27<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.4 s after click at 26,27">

13. 👁 watched, 2.6 s after click at 26,27<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.6 s after click at 26,27">

**The screen it ended on**, after: click at 247,26

<img src="final.png" width="512" alt="the top bar opens History, Statistics and Settings: the final screen">
