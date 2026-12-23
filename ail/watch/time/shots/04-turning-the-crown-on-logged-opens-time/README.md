# WatchTime · turning the crown on logged opens time

✅ **Holds.** Logged read "Diaper at 9:08 PM"; after one turn of the crown, Time opened with the heading "Diaper" over "9:08 PM", the diaper's own time with no offset, and with −5m, +5m and Done (the screen reader reads "Diaper, 9:08 PM").

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: turning the crown on logged opens time
Given Logged for a plain diaper change logged just now
When the parent turns the crown
Then Time reads "Diaper" over the diaper's time
```

**Test data**

- a new watch, just installed, with one plain diaper change (nothing checked) logged at 9:08 PM

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,376<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,376">

4. after: click at 695,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 695,712">

5. after: click at 227,497<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,497">

6. after: click at 825,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 825,712">

**The screen it ended on**, after: scroll down at 227,345

<img src="final.png" width="512" alt="turning the crown on logged opens time: the final screen">
