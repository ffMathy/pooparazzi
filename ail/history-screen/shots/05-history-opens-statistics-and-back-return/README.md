# HistoryScreen · History opens Statistics, and Back returns

✅ **Holds.** On a new install I opened History and tapped Statistics, which opened the screen titled 'Statistics'. Back returned to History. Back again shows Home: Baby, Last fed, No feeds yet, the Today counts, and Feed, Diaper and Start sleep.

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

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 956,527<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 956,527">

3. after: click at 363,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 363,712">

4. after: click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,429">

5. after: click at 288,22<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 288,22">

6. after: click at 204,27<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 204,27">

7. after: click at 263,27<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 263,27">

8. after: click at 26,27<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 26,27">

9. after: wait 1 s<br>
   <img src="step-09.png" width="512" alt="step 9: after: wait 1 s">

**The screen it ended on**, after: click at 26,27

<img src="final.png" width="512" alt="History opens Statistics, and Back returns: the final screen">
