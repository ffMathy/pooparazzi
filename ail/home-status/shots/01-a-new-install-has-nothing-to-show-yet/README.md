# HomeStatus · a new install has nothing to show yet

✅ **Holds.** On a new install with its first run skipped, the top bar reads "Baby" with the History, Statistics and Settings buttons. The Lamp reads "Last fed" over "–" and "No feeds yet". There is nothing between the Lamp and Today, so no since-rows, and the screen reader list has none either. Today reads 0 feeds, 0 pee, 0 poop and "&lt;1m" sleep. Feed, Diaper and Start sleep show only their labels, with no forecast line.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a new install has nothing to show yet
Given a new install, its first run skipped
Then the top bar reads "Baby" with History, Statistics and Settings
And the Lamp reads "Last fed" over "–" and "No feeds yet"
And there are no since-rows
And Today reads 0 feeds, 0 pee, 0 poop and "<1m" sleep
And Feed, Diaper and Start sleep have no forecast line
```

**Test data**

- a new US install with no logs, its first run skipped with "Skip for now" and the welcome tour skipped

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 956,497<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 956,497">

3. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 2.1 s after click at 359,712">

4. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 4.1 s after click at 359,712">

5. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 6.1 s after click at 359,712">

6. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 8.1 s after click at 359,712">

7. 👁 watched, click at 160,429<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 160,429">

8. 👁 watched, 1.1 s after click at 160,429<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 160,429">

9. 👁 watched, 2.1 s after click at 160,429<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 160,429">

10. 👁 watched, click at 288,23<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 288,23">

11. 👁 watched, 1.2 s after click at 288,23<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.2 s after click at 288,23">

12. 👁 watched, 2.2 s after click at 288,23<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.2 s after click at 288,23">

13. 👁 watched, 3.2 s after click at 288,23<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 3.2 s after click at 288,23">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="a new install has nothing to show yet: the final screen">
