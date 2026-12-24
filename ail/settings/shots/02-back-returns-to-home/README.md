# Settings · back returns to home

✅ **Holds.** After one tap on Back in Settings (opened from Home), Home shows again: the "Baby" title with the History, Statistics and Settings buttons, "Last fed" with "No feeds yet", the Today summary, and the Feed, Diaper and Start sleep buttons. Nothing of Settings remains on the screen or in the screen reader list.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: back returns to home
Given Settings opened from Home
When the parent taps Back
Then Home shows again
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 26,27<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 26,27">

3. after: click at 289,27<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 289,27">

4. after: wait 1.5 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1.5 s">

5. 👁 watched, 0.6 s after click at 26,27<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 26,27">

6. 👁 watched, 1.1 s after click at 26,27<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 26,27">

7. 👁 watched, 1.7 s after click at 26,27<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.7 s after click at 26,27">

8. 👁 watched, 2.2 s after click at 26,27<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.2 s after click at 26,27">

**The screen it ended on**, after: click at 26,27

<img src="final.png" width="512" alt="back returns to home: the final screen">
