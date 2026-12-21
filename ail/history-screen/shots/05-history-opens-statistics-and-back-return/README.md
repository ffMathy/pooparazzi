# HistoryScreen · History opens Statistics, and Back returns

✅ **Holds.** After a new install (New: US), tapping History opened History. Tapping its Statistics pill opened Statistics, and Back returned to History. Back again now shows Home: the "Baby" header with the History, Statistics and Settings icons and the Feed, Diaper and Start sleep buttons.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: History opens Statistics, and Back returns
Given a new install, on History
When the parent taps Statistics, then Back, then Back
Then Statistics opens, Back returns to History, and Back again to Home
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 956,527<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 956,527">

3. after: click at 364,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 364,712">

4. after: click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,429">

5. after: click at 288,22<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 288,22">

6. after: click at 204,26<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 204,26">

7. after: click at 264,26<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 264,26">

8. after: wait 1.5 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 1.5 s">

9. after: click at 26,26<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 26,26">

10. after: wait 1.5 s<br>
   <img src="step-10.png" width="512" alt="step 10: after: wait 1.5 s">

11. after: click at 26,26<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 26,26">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="History opens Statistics, and Back returns: the final screen">
