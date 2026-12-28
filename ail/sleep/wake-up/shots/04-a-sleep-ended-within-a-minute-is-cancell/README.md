# WakeUp · a sleep ended within a minute is cancelled

✅ **Holds.** After one tap on Woke up, seconds after the sleep started, the receipt reads "Sleep cancelled" over "Slept &lt;1m", with Undo and Done. It shows no nudges and no Edit. The screen reader list shows the sleep button as "Start sleep".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a sleep ended within a minute is cancelled
Given a sleep started a few seconds ago, its receipt closed with Done
When the parent taps Woke up
Then the receipt reads "Sleep cancelled" over "Slept <1m", with Undo and Done
And it offers no nudges and no Edit
And the sleep button reads "Start sleep"
```

**Test data**

- typed “feed 1h”
- a feed logged 1 hour ago (3:55 PM) on a fresh US install
- a sleep started at 4:56 PM with Start sleep, its receipt closed with Done, then ended with Woke up within a minute

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 1h” at 630,444<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 1h” at 630,444">

3. after: click at 956,453<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,453">

4. after: type “feed 1h” at 630,452<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “feed 1h” at 630,452">

5. 👁 watched, 3.2 s after click at 357,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.2 s after click at 357,712">

6. 👁 watched, 6.2 s after click at 357,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 6.2 s after click at 357,712">

7. 👁 watched, click at 680,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 680,712">

8. after: click at 357,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 357,712">

9. after: click at 784,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 784,712">

10. after: click at 784,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 784,712">

11. after: click at 784,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 784,712">

12. after: click at 784,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 784,712">

13. after: click at 784,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 784,712">

**The screen it ended on**, after: scroll down at 640,100

<img src="final.png" width="512" alt="a sleep ended within a minute is cancelled: the final screen">
