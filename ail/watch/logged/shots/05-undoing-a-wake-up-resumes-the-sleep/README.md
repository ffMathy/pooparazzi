# WatchLogged · undoing a wake-up resumes the sleep

✅ **Holds.** After tapping Undo on the wake-up's Logged ("Woke up at 11:50 AM", slept 10m), Undone showed and then Main came back with the sleep running again: at 11:50 the title reads "Asleep 10m" (spoken "Asleep, 10 minutes, since 11:40 AM") and the sleep edge button reads "Woke up" with 10m under it.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undoing a wake-up resumes the sleep
Given a sleep that started 10 minutes ago, just ended with Woke up
When the parent taps Undo on its Logged
Then Main shows the sleep running again: the title reads "Asleep" and how long since its start in clock minutes ("Asleep 10m" right then) and the sleep edge button "Woke up"
```

**Test data**

- a sleep started on the watch, its start moved back on Time to 11:40 AM, 10 minutes before the watch's clock (11:50)
- that sleep ended with Woke up at 11:50 AM, then taken back with Undo

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 0.3 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 0.3 s">

3. after: click at 227,382<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,382">

4. after: click at 155,324<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 155,324">

5. after: click at 155,324<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 155,324">

6. after: click at 227,508<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,508">

7. after: click at 950,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 950,712">

8. after: click at 227,155<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,155">

9. after: click at 950,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 950,712">

10. after: scroll down at 227,240<br>
   <img src="step-10.png" width="512" alt="step 10: after: scroll down at 227,240">

11. after: click at 950,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 950,712">

12. after: click at 950,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 950,712">

13. after: click at 227,508<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 227,508">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="undoing a wake-up resumes the sleep: the final screen">
