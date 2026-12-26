# Watch · main while the baby sleeps

✅ **Holds.** With a sleep started at 10:49 AM, Main at 10:59 read "Asleep 10m" in the title and "Woke up" over the history icon and 10m on the edge button. Now at 11:01, two minute turns later, the title reads "Asleep 12m" and the button "Woke up" over the history icon and 12m, so both count clock minutes since the start. The 11:00 screen ("Asleep 11m") was not itself seen, as the clock went from 10:59 to 11:01 between looks. The title is spoken "Asleep, 12 minutes, since 10:49 AM" and the button "Woke up, end sleep", in the state "Asleep since 10:49 AM".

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

- a running sleep started on the watch at 10:59 AM, its start moved back 10 minutes to 10:49 AM with -5m twice

**Steps** (24)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,494<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,494">

3. after: click at 840,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 840,712">

4. after: click at 950,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 950,712">

5. after: click at 155,324<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 155,324">

6. after: wait 1.5 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1.5 s">

7. after: wait 1.5 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1.5 s">

8. 👁 watched, 5.1 s after wait 15 s, not the 30 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 5.1 s after wait 15 s, not the 30 s asked for: a wait is at most 15 s, so a longer one takes several">

9. 👁 watched, wait 15 s<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, wait 15 s">

10. 👁 watched, 5.1 s after wait 15 s<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 5.1 s after wait 15 s">

11. 👁 watched, click at 950,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 950,712">

12. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 950,712">

13. 👁 watched, 2.1 s after click at 950,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after click at 950,712">

14. 👁 watched, click at 840,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 840,712">

15. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 840,712">

16. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.1 s after click at 840,712">

17. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 3.1 s after click at 840,712">

18. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 4.1 s after click at 840,712">

19. 👁 watched, click at 840,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 840,712">

20. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 840,712">

21. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 2.1 s after click at 840,712">

22. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 3.1 s after click at 840,712">

23. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 4.1 s after click at 840,712">

24. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 5.1 s after click at 840,712">

**The screen it ended on**, after: wait 15 s, not the 30 s asked for: a wait is at most 15 s, so a longer one takes several

<img src="final.png" width="512" alt="main while the baby sleeps: the final screen">
