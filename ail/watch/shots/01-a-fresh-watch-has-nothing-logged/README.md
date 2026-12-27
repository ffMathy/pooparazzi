# Watch · a fresh watch has nothing logged

✅ **Holds.** On the fresh install, Main shows the Feed row reading "No feeds yet" and the Diaper row reading "No diapers yet". The sleep edge button reads "Start sleep" with no time under it. The title line is empty: only the system time 11:11 is above the rows, and the screen reader list holds just the Feed, Diaper and Start sleep buttons.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a fresh watch has nothing logged
Given a new install of the watch app, with nothing logged
When the parent opens the app
Then Main shows the Feed row reading "No feeds yet" and the Diaper row reading "No diapers yet"
And the sleep edge button reads "Start sleep", with no time under it
And the title line says nothing
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 912,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 912,712">

3. after: click at 572,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 572,712">

4. after: click at 494,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 494,712">

5. after: click at 957,497<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 957,497">

6. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 3.1 s after click at 359,712">

7. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 6.1 s after click at 359,712">

8. 👁 watched, click at 912,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 912,712">

9. 👁 watched, 2.1 s after click at 912,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 912,712">

10. 👁 watched, 4.1 s after click at 912,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 4.1 s after click at 912,712">

11. 👁 watched, 6.1 s after click at 912,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 6.1 s after click at 912,712">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="a fresh watch has nothing logged: the final screen">
