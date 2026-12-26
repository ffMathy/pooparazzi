# WatchLogged · undoing a wake-up resumes the sleep

✅ **Holds.** After Undo on the Logged of the wake-up, Undone showed and then Main came back with the sleep running again: at 11:17 the title reads "Asleep 10m" (spoken "Asleep, 10 minutes, since 11:07 AM") and the sleep edge button reads "Woke up" with 10m under it.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undoing a wake-up resumes the sleep
Given a sleep that started 10 minutes ago, just ended with Woke up
When the parent taps Undo on its Logged
Then Main shows the sleep running again: the title reads "Asleep" and how long since its start in clock minutes ("Asleep 10m" right then) and the sleep edge button "Woke up"
```

**Test data**

- a sleep started on the watch at 11:17 AM, its start moved back to 11:07 AM on Time (-5m twice)
- that sleep ended with Woke up at 11:17 AM ("Slept 10m"), then undone

**Steps** (19)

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

7. after: click at 60,250<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 60,250">

8. after: click at 227,494<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,494">

9. after: click at 227,508<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,508">

10. 👁 watched, 0.6 s after hover over at 716,300<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after hover over at 716,300">

11. 👁 watched, 1 s after hover over at 716,300<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1 s after hover over at 716,300">

12. 👁 watched, 1.6 s after hover over at 716,300<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.6 s after hover over at 716,300">

13. 👁 watched, 2 s after hover over at 716,300<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2 s after hover over at 716,300">

14. 👁 watched, 2.5 s after hover over at 716,300<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.5 s after hover over at 716,300">

15. 👁 watched, click at 950,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 950,712">

16. 👁 watched, 0.5 s after click at 950,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.5 s after click at 950,712">

17. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 950,712">

18. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.6 s after click at 950,712">

19. 👁 watched, 2.1 s after click at 950,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 2.1 s after click at 950,712">

**The screen it ended on**, after: hover over at 716,300

<img src="final.png" width="512" alt="undoing a wake-up resumes the sleep: the final screen">
