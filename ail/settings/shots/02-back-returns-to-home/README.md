# Settings · back returns to home

✅ **Holds.** After tapping Back once in Settings (opened from Home), Home shows again: the "Baby" title with the History, Statistics and Settings icons, "Last fed – No feeds yet", the Today counts, and the Feed, Diaper and Start sleep buttons. The screen reader list also reads only Home's items, with nothing of Settings left.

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

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 26,27<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 26,27">

3. after: wait 1.5 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1.5 s">

4. after: click at 289,27<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 289,27">

5. after: wait 1.5 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 1.5 s">

6. after: click at 26,27<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 26,27">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="back returns to home: the final screen">
