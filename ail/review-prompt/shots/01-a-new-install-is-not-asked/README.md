# ReviewPrompt · a new install is not asked

✅ **Holds.** After a new install with its first run skipped, I started and ended a sleep (Today shows "&lt;1m sleep"), then left Home idle for over 1.5 s. Home shows "Last fed", "No feeds yet", the Today row and the Feed, Diaper and Start sleep buttons, with no dialog over them. The screen reader list has no "Enjoying Pooparazzi?" either.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a new install is not asked
Given a new install, its first run skipped, with a sleep started and ended
When Home is idle
Then no "Enjoying Pooparazzi?" shows
```

**Test data**

- a new US install, first run skipped
- one sleep started and ended at once on Home (under a minute)

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 159,641<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,641">

6. after: click at 233,647<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 233,647">

7. after: click at 159,641<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,641">

8. after: click at 233,647<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 233,647">

**The screen it ended on**, after: wait 2.5 s

<img src="final.png" width="512" alt="a new install is not asked: the final screen">
