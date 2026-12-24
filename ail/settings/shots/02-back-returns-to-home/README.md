# Settings · back returns to home

✅ **Holds.** After tapping the Back arrow once in Settings (opened from Home), Home shows again: "Baby" with the History, Statistics and Settings icons, "Last fed" with "No feeds yet", the Today summary, and the Feed, Diaper and Start sleep buttons. The screen reader list also reads only Home's items, and Settings is gone.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: back returns to home
Given Settings opened from Home
When the parent taps Back
Then Home shows again
```

**Test data**

- a new US install with its first run and welcome tour skipped, nothing logged

**Steps** (7)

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

6. after: wait 2 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 2 s">

7. after: click at 26,27<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 26,27">

**The screen it ended on**, after: wait 2 s

<img src="final.png" width="512" alt="back returns to home: the final screen">
