# TopBar · the top bar opens History, Statistics and Settings

✅ **Holds.** On a new install, tapping History opened the screen titled "History", Statistics opened "Statistics" and Settings opened "Settings". Back from each one returned to Home, which now shows "Baby" with the History, Statistics and Settings buttons, the Lamp, Today, Feed, Diaper and Start sleep.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the top bar opens History, Statistics and Settings
Given a new install
When the parent taps History, goes back, taps Statistics, goes back and taps Settings
Then each opens its screen ("History", "Statistics", "Settings"), and back returns to Home
```

**Test data**

- a new install (US region) with the first run skipped without a name, the welcome tour skipped and nothing logged

**Steps** (16)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,23">

5. after: click at 204,26<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 204,26">

6. after: wait 1.5 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1.5 s">

7. after: click at 52,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 52,712">

8. after: click at 247,26<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 247,26">

9. after: click at 52,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 52,712">

10. after: wait 1.5 s<br>
   <img src="step-10.png" width="512" alt="step 10: after: wait 1.5 s">

11. after: click at 289,26<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 289,26">

12. after: wait 1.5 s<br>
   <img src="step-12.png" width="512" alt="step 12: after: wait 1.5 s">

13. 👁 watched, 0.6 s after click at 52,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 52,712">

14. 👁 watched, 1.1 s after click at 52,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 52,712">

15. 👁 watched, 1.7 s after click at 52,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.7 s after click at 52,712">

16. 👁 watched, 2.2 s after click at 52,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.2 s after click at 52,712">

**The screen it ended on**, after: click at 52,712

<img src="final.png" width="512" alt="the top bar opens History, Statistics and Settings: the final screen">
