# Watch · main while the baby sleeps

✅ **Holds.** With a sleep since 3:19 AM, Main at 3:29 read "Asleep 10m" and the edge button "Woke up" over the history icon and "10m". Now, at 3:30, the title reads "Asleep 11m", spoken "Asleep, 11 minutes, since 3:19 AM", and the edge button reads "Woke up" over the history icon and "11m", spoken "Woke up, end sleep" with the state "Asleep since 3:19 AM".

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

- a running sleep started on the watch at 3:26 AM, its start then changed to 3:19 AM on the phone's Edit sleep sheet, so that it was 10 minutes old at 3:29 AM

**Steps** (26)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,494<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,494">

3. after: click at 240,382<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 240,382">

4. after: click at 76,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 76,712">

5. after: click at 840,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 840,712">

6. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 952,712">

7. 👁 watched, 2.1 s after click at 952,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 952,712">

8. 👁 watched, click at 840,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 840,712">

9. after: click at 952,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 952,712">

10. after: click at 840,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 840,712">

11. after: click at 494,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 494,712">

12. after: wait 1.5 s<br>
   <img src="step-12.png" width="512" alt="step 12: after: wait 1.5 s">

13. after: click at 52,234<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 52,234">

14. after: click at 124,234<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 124,234">

15. after: click at 124,234<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 124,234">

16. after: wait 1 s<br>
   <img src="step-16.png" width="512" alt="step 16: after: wait 1 s">

17. after: click at 912,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 912,712">

18. after: click at 76,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 76,712">

19. 👁 watched, wait 1 s<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, wait 1 s">

20. 👁 watched, wait 1 s<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, wait 1 s">

21. 👁 watched, 5.1 s after wait 1 s<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 5.1 s after wait 1 s">

22. 👁 watched, wait 1 s<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, wait 1 s">

23. 👁 watched, 5.1 s after wait 1 s<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 5.1 s after wait 1 s">

24. 👁 watched, wait 1 s<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, wait 1 s">

25. 👁 watched, 5.1 s after wait 1 s<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 5.1 s after wait 1 s">

26. 👁 watched, 10.1 s after wait 1 s<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 10.1 s after wait 1 s">

**The screen it ended on**, after: wait 1 s

<img src="final.png" width="512" alt="main while the baby sleeps: the final screen">
