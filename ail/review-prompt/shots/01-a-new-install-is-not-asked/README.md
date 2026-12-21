# ReviewPrompt · a new install is not asked

✅ **Holds.** After a fresh install (New: US), skipping the first run, and starting and ending a sleep, Home has sat idle for more than 1.5 s. No "Enjoying Pooparazzi?" dialog shows on screen or in the TalkBack list. Home shows Today '&lt;1m sleep' and the 'Start sleep' button, so nothing is running.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a new install is not asked
Given a new install, its first run skipped, with a sleep started and ended
When Home is idle
Then no "Enjoying Pooparazzi?" shows
```

**Test data**

- a fresh install with the first run skipped and one short sleep (under a minute) started and ended today

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 159,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 159,641<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,641">

6. after: click at 233,647<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 233,647">

7. after: click at 233,647<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 233,647">

**The screen it ended on**, after: wait 3 s

<img src="final.png" width="512" alt="a new install is not asked: the final screen">
