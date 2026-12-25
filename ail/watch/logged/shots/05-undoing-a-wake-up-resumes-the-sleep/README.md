# WatchLogged · undoing a wake-up resumes the sleep

✅ **Holds.** After tapping Undo on the wake-up's Logged ("Woke up at 3:37 AM, Slept 10m"), Main is back with the sleep running again: the title reads "Asleep 10m" (since 3:27 AM, now 3:37) and the sleep edge button reads "Woke up" with 10m under it.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undoing a wake-up resumes the sleep
Given a sleep that started 10 minutes ago, just ended with Woke up
When the parent taps Undo on its Logged
Then Main shows the sleep running again: the title reads "Asleep" and how long since its start in clock minutes ("Asleep 10m" right then) and the sleep edge button "Woke up"
```

**Test data**

- a sleep started at 3:37 AM on the watch, its start moved back 10 minutes to 3:27 AM on Time
- that sleep ended with Woke up at 3:37 AM, then taken back with Undo

**Steps** (15)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 0.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 0.5 s">

3. after: click at 240,382<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 240,382">

4. after: click at 155,324<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 155,324">

5. after: wait 0.5 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 0.5 s">

6. after: wait 0.5 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 0.5 s">

7. after: click at 227,250<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,250">

8. after: wait 0.5 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 0.5 s">

9. after: click at 240,508<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 240,508">

10. 👁 watched, 0.6 s after wait 1 s<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after wait 1 s">

11. 👁 watched, 1.1 s after wait 1 s<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after wait 1 s">

12. 👁 watched, 1.6 s after wait 1 s<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.6 s after wait 1 s">

13. 👁 watched, 2.1 s after wait 1 s<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after wait 1 s">

14. 👁 watched, 2.6 s after wait 1 s<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.6 s after wait 1 s">

15. 👁 watched, 3.1 s after wait 1 s<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 3.1 s after wait 1 s">

**The screen it ended on**, after: wait 1 s

<img src="final.png" width="512" alt="undoing a wake-up resumes the sleep: the final screen">
