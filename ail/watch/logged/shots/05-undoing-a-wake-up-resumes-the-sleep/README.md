# WatchLogged · undoing a wake-up resumes the sleep

✅ **Holds.** After tapping Undo on the "Woke up at 11:34 PM" Logged, Main is back with the sleep running again: the title reads "Asleep 10m" (spoken "Asleep, 10 minutes, since 11:24 PM") at 11:34, and the sleep edge button reads "Woke up" with 10m ("Asleep since 11:24 PM").

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undoing a wake-up resumes the sleep
Given a sleep that started 10 minutes ago, just ended with Woke up
When the parent taps Undo on its Logged
Then Main shows the sleep running again: the title reads "Asleep" and how long since its start in clock minutes ("Asleep 10m" right then) and the sleep edge button "Woke up"
```

**Test data**

- a sleep started on the watch at 11:34 PM, its start moved back to 11:24 PM (10 minutes ago) on Time
- that sleep ended with Woke up at 11:34 PM (Slept 10m), then undone

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 0.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 0.5 s">

3. after: click at 227,358<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,358">

4. after: click at 155,324<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 155,324">

5. after: wait 1 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 1 s">

6. after: wait 1 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1 s">

7. after: click at 227,250<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,250">

8. after: click at 227,494<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,494">

9. after: click at 950,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 950,712">

10. after: click at 227,508<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 227,508">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="undoing a wake-up resumes the sleep: the final screen">
