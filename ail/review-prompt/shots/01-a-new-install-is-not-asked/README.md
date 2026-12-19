# ReviewPrompt · a new install is not asked

✅ **Holds.** After a new install (New: US), skipping the first run, and starting then ending a sleep, Home is idle. The bottom button reads "Start sleep" and Today shows "&lt;1m" sleep. Across the watched screens 1.2–4.2 s later and now, no "Enjoying Pooparazzi?" dialog shows, neither on screen nor in the screen reader list.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a new install is not asked
Given a new install, its first run skipped, with a sleep started and ended
When Home is idle
Then no "Enjoying Pooparazzi?" shows
```

**Test data**

- a fresh US install with the first run skipped and one sleep of under a minute, started and ended

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 370,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 370,712">

3. after: click at 288,23<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 288,23">

4. after: click at 159,641<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 159,641">

5. after: click at 233,647<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 233,647">

6. after: click at 159,641<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,641">

7. 👁 watched, 1.2 s after click at 233,647<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.2 s after click at 233,647">

8. 👁 watched, 2.2 s after click at 233,647<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.2 s after click at 233,647">

9. 👁 watched, 3.2 s after click at 233,647<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 3.2 s after click at 233,647">

10. 👁 watched, 4.2 s after click at 233,647<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 4.2 s after click at 233,647">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="a new install is not asked: the final screen">
