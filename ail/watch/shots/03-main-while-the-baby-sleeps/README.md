# Watch · main while the baby sleeps

✅ **Holds.** With a sleep started at 6:18 PM, Main read "Asleep 10m" at 6:28 and, once the minute turned to 6:29, the title reads "Asleep 11m", spoken "Asleep, 11 minutes, since 6:18 PM". The sleep edge button reads "Woke up" over the history icon and "11m" (10m before the turn), spoken "Woke up, end sleep" in the state "Asleep since 6:18 PM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: main while the baby sleeps
Given a sleep that started 10 minutes ago
When the parent is on Main
Then the title line reads "Asleep" and how long in clock minutes since the start ("Asleep 10m" right then, "Asleep 11m" once the minute turns), spoken "Asleep," that duration ", since" the sleep's start
And the sleep edge button reads "Woke up" over that duration after the history icon, spoken "Woke up, end sleep", in the state "Asleep since" the sleep's start
```

**Test data**

- a running sleep started on the watch at 6:28 PM, its start moved back 10 minutes to 6:18 PM with -5m twice and Done

**Steps** (20)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1.5 s">

3. after: click at 841,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 841,712">

4. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 952,712">

5. 👁 watched, 2.1 s after click at 952,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 2.1 s after click at 952,712">

6. 👁 watched, click at 841,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 841,712">

7. 👁 watched, 0.6 s after click at 841,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 841,712">

8. 👁 watched, 1.1 s after click at 841,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 841,712">

9. 👁 watched, 1.6 s after click at 841,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 841,712">

10. 👁 watched, click at 155,324<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 155,324">

11. after: click at 952,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 952,712">

12. after: click at 155,324<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 155,324">

13. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 227,508">

14. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.1 s after click at 227,508">

15. 👁 watched, click at 841,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 841,712">

16. 👁 watched, 1.1 s after click at 841,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 841,712">

17. 👁 watched, 2.1 s after click at 841,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.1 s after click at 841,712">

18. 👁 watched, 3.1 s after click at 841,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 3.1 s after click at 841,712">

19. 👁 watched, 4.1 s after click at 841,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 4.1 s after click at 841,712">

20. 👁 watched, 5.1 s after click at 841,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 5.1 s after click at 841,712">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="main while the baby sleeps: the final screen">
