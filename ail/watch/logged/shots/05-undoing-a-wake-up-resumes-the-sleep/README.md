# WatchLogged · undoing a wake-up resumes the sleep

✅ **Holds.** After tapping Undo on Logged ("Woke up at 7:11 PM", "Slept 10m"), Main is back at 7:11 with the title "Asleep 10m" (screen reader: "Asleep, 10 minutes, since 7:01 PM") and the sleep edge button "Woke up" with 10m, so the sleep is running again from its original start.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undoing a wake-up resumes the sleep
Given a sleep that started 10 minutes ago, just ended with Woke up
When the parent taps Undo on its Logged
Then Main shows the sleep running again: the title reads "Asleep" and how long since its start in clock minutes ("Asleep 10m" right then) and the sleep edge button "Woke up"
```

**Test data**

- a sleep started on the watch at 7:01 PM, ended with Woke up at 7:11 PM after 10 minutes, then resumed with Undo

**Steps** (19)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,494<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,494">

3. after: click at 955,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 955,712">

4. 👁 watched, 0.6 s after click at 955,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.6 s after click at 955,712">

5. 👁 watched, 1.1 s after click at 955,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 955,712">

6. 👁 watched, click at 955,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 955,712">

7. 👁 watched, 0.6 s after click at 955,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 955,712">

8. 👁 watched, 1.1 s after click at 955,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 955,712">

9. 👁 watched, click at 955,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 955,712">

10. 👁 watched, 0.6 s after click at 955,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 955,712">

11. 👁 watched, click at 955,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 955,712">

12. 👁 watched, 0.6 s after click at 955,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.6 s after click at 955,712">

13. 👁 watched, click at 955,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 955,712">

14. 👁 watched, 0.6 s after click at 955,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after click at 955,712">

15. 👁 watched, click at 227,508<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 227,508">

16. after: click at 955,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 955,712">

17. 👁 watched, 0.6 s after click at 955,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.6 s after click at 955,712">

18. 👁 watched, 1.1 s after click at 955,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 955,712">

19. 👁 watched, 1.6 s after click at 955,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.6 s after click at 955,712">

**The screen it ended on**, after: click at 955,712

<img src="final.png" width="512" alt="undoing a wake-up resumes the sleep: the final screen">
