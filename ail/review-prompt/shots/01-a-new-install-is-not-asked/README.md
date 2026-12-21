# ReviewPrompt · a new install is not asked

✅ **Holds.** After a fresh install (New: US), skipping the first run, and starting then ending a sleep, Home sat idle (Today shows 0 feeds, 0 pee, 0 poop, &lt;1m sleep). On four watched screens over about 4 s, and on the screen now, no "Enjoying Pooparazzi?" dialog shows. The screen reader's list holds only the Home items.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a new install is not asked
Given a new install, its first run skipped, with a sleep started and ended
When Home is idle
Then no "Enjoying Pooparazzi?" shows
```

**Test data**

- a fresh US install with its first run skipped
- one short sleep started and ended at once (Today: &lt;1m sleep)

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 160,641<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 160,641">

6. after: click at 233,647<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 233,647">

7. after: click at 160,641<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 160,641">

8. after: click at 175,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 175,712">

9. 👁 watched, 1.2 s after wait 1 s<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.2 s after wait 1 s">

10. 👁 watched, 2.2 s after wait 1 s<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.2 s after wait 1 s">

11. 👁 watched, 3.2 s after wait 1 s<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 3.2 s after wait 1 s">

12. 👁 watched, 4.2 s after wait 1 s<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 4.2 s after wait 1 s">

**The screen it ended on**, after: wait 1 s

<img src="final.png" width="512" alt="a new install is not asked: the final screen">
