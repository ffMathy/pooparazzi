# WatchLogged · undoing a wake-up resumes the sleep

✅ **Holds.** After tapping Undo on the Logged that read "Woke up at 2:56 PM", Main shows the sleep running again: at 2:56 the title reads "Asleep 10m" (the screen reader says "Asleep, 10 minutes, since 2:46 PM") and the sleep edge button reads "Woke up" with 10m.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undoing a wake-up resumes the sleep
Given a sleep that started 10 minutes ago, just ended with Woke up
When the parent taps Undo on its Logged
Then Main shows the sleep running again: the title reads "Asleep" and how long since its start in clock minutes ("Asleep 10m" right then) and the sleep edge button "Woke up"
```

**Test data**

- a sleep started on the watch, its start moved back to 2:46 PM on Time (10 minutes before the clock's 2:56 PM)
- that sleep ended with Woke up at 2:56 PM (Slept 10m), then undone

**Steps** (17)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: scroll down at 840,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: scroll down at 840,712">

3. after: drag from 900,712 to 560,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: drag from 900,712 to 560,712">

4. after: click at 840,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 840,712">

5. after: click at 227,494<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,494">

6. after: click at 950,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 950,712">

7. after: click at 240,382<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 240,382">

8. after: click at 950,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 950,712">

9. after: click at 155,324<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 155,324">

10. after: click at 155,324<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 155,324">

11. after: scroll up at 227,240<br>
   <img src="step-11.png" width="512" alt="step 11: after: scroll up at 227,240">

12. after: click at 950,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 950,712">

13. after: click at 950,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 950,712">

14. after: click at 950,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 950,712">

15. after: click at 227,250<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 227,250">

16. after: click at 227,480<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 227,480">

17. after: click at 950,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 950,712">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="undoing a wake-up resumes the sleep: the final screen">
