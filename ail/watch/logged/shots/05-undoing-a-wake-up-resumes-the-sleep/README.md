# WatchLogged · undoing a wake-up resumes the sleep

✅ **Holds.** After tapping Undo on the Logged 'Woke up at 4:59 PM / Slept 10m', Main is back at 4:59 with the title "Asleep 10m" (spoken "Asleep, 10 minutes, since 4:49 PM") and the sleep edge button "Woke up" (spoken "Woke up, end sleep · Asleep since 4:49 PM"), so the sleep is running again from its original start.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undoing a wake-up resumes the sleep
Given a sleep that started 10 minutes ago, just ended with Woke up
When the parent taps Undo on its Logged
Then Main shows the sleep running again: the title reads "Asleep" and how long since its start in clock minutes ("Asleep 10m" right then) and the sleep edge button "Woke up"
```

**Test data**

- a sleep started on the watch at 4:59 PM, its start moved back 10 minutes to 4:49 PM on Time
- that sleep ended with Woke up at 4:59 PM (Slept 10m), then taken back with Undo

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1 s">

3. after: click at 240,382<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 240,382">

4. after: click at 155,324<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 155,324">

5. after: click at 155,324<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 155,324">

6. after: click at 227,508<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,508">

7. after: click at 227,150<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,150">

8. after: click at 227,490<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,490">

9. after: wait 0.5 s<br>
   <img src="step-09.png" width="512" alt="step 9: after: wait 0.5 s">

10. after: wait 0.3 s<br>
   <img src="step-10.png" width="512" alt="step 10: after: wait 0.3 s">

**The screen it ended on**, after: wait 1 s

<img src="final.png" width="512" alt="undoing a wake-up resumes the sleep: the final screen">
