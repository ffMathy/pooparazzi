# Settings · back returns to home

✅ **Holds.** Settings was opened from Home with the settings icon. After one tap on its Back arrow, Settings faded out and Home shows again: the title "Baby" with the History, Statistics and Settings icons, "Last fed" with "No feeds yet", the Today summary, and the Feed, Diaper and Start sleep buttons. Nothing of Settings is left on the screen or in the screen reader's list.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: back returns to home
Given Settings opened from Home
When the parent taps Back
Then Home shows again
```

**Test data**

- a fresh US install with its first run and welcome tour skipped, and nothing logged

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,23">

5. after: click at 289,27<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 289,27">

6. after: wait 1.5 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1.5 s">

7. 👁 watched, 0.6 s after click at 26,27<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 26,27">

8. 👁 watched, 1.2 s after click at 26,27<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.2 s after click at 26,27">

9. 👁 watched, 1.7 s after click at 26,27<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.7 s after click at 26,27">

10. 👁 watched, 2.2 s after click at 26,27<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.2 s after click at 26,27">

**The screen it ended on**, after: click at 26,27

<img src="final.png" width="512" alt="back returns to home: the final screen">
