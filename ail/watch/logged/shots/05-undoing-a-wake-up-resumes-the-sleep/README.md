# WatchLogged · undoing a wake-up resumes the sleep

✅ **Holds.** After Undo was tapped on the wake-up's Logged and Undone closed, Main's title reads "Asleep 10m" (spoken "Asleep, 10 minutes, since 8:05 PM", clock 8:15) and the sleep edge button reads "Woke up" ("Asleep since 8:05 PM"), so the sleep is running again from its original start.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undoing a wake-up resumes the sleep
Given a sleep that started 10 minutes ago, just ended with Woke up
When the parent taps Undo on its Logged
Then Main shows the sleep running again: the title reads "Asleep" and how long since its start in clock minutes ("Asleep 10m" right then) and the sleep edge button "Woke up"
```

**Test data**

- a sleep started on the watch at 8:15 PM, its start moved back to 8:05 PM on the Time screen (10 minutes ago)
- that sleep ended with Woke up at 8:15 PM (Logged: "Slept 10m"), then undone

**Steps** (24)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 0.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 0.5 s">

3. after: wait 5 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 5 s">

4. after: click at 227,155<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,155">

5. after: click at 840,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 840,712">

6. after: click at 155,324<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 155,324">

7. after: click at 155,324<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 155,324">

8. after: click at 227,508<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,508">

9. after: click at 227,480<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,480">

10. after: click at 950,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 950,712">

11. after: click at 950,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 950,712">

12. after: click at 227,508<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 227,508">

13. 👁 watched, 0.6 s after wait 1 s<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after wait 1 s">

14. 👁 watched, 1.1 s after wait 1 s<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after wait 1 s">

15. 👁 watched, 1.6 s after wait 1 s<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.6 s after wait 1 s">

16. 👁 watched, 2.1 s after wait 1 s<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.1 s after wait 1 s">

17. 👁 watched, 2.6 s after wait 1 s<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.6 s after wait 1 s">

18. 👁 watched, click at 950,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 950,712">

19. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.6 s after click at 950,712">

20. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 950,712">

21. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.6 s after click at 950,712">

22. 👁 watched, 2.1 s after click at 950,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 2.1 s after click at 950,712">

23. 👁 watched, 2.6 s after click at 950,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 2.6 s after click at 950,712">

24. 👁 watched, 3.1 s after click at 950,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 3.1 s after click at 950,712">

**The screen it ended on**, after: wait 1 s

<img src="final.png" width="512" alt="undoing a wake-up resumes the sleep: the final screen">
