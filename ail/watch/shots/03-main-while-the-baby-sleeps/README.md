# Watch · main while the baby sleeps

✅ **Holds.** With a sleep started at 11:22 PM, Main at 11:32 read "Asleep 10m", spoken "Asleep, 10 minutes, since 11:22 PM", and the edge button read "Woke up" over the history icon and 10m. Once the minute turned, the title reads "Asleep 11m", spoken "Asleep, 11 minutes, since 11:22 PM", and the edge button reads "Woke up" over the history icon and 11m, spoken "Woke up, end sleep" in the state "Asleep since 11:22 PM". Outside this scenario: the time text at the top still showed 11:32 at least 7 seconds after the durations had moved on to 11:33.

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

- a sleep started on the watch at 11:32 PM, its start set back 10 minutes to 11:22 PM in the time editor
- an earlier trial sleep started at 11:30 PM and cancelled with Woke up after 1 minute

**Steps** (23)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,494<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,494">

3. after: click at 227,382<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,382">

4. after: click at 75,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 75,712">

5. after: click at 695,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 695,712">

6. after: click at 695,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 695,712">

7. after: click at 227,485<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,485">

8. after: click at 75,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 75,712">

9. after: click at 227,494<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,494">

10. 👁 watched, 1.1 s after click at 695,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 695,712">

11. 👁 watched, 2.1 s after click at 695,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 695,712">

12. 👁 watched, 3.1 s after click at 695,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 3.1 s after click at 695,712">

13. 👁 watched, click at 695,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 695,712">

14. after: click at 695,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 695,712">

15. after: click at 825,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 825,712">

16. after: click at 825,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 825,712">

17. after: click at 240,382<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 240,382">

18. after: click at 155,324<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 155,324">

19. after: click at 155,324<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 155,324">

20. after: click at 825,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 825,712">

21. after: click at 75,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 75,712">

22. after: click at 695,712<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 695,712">

23. 👁 watched, wait 5 s<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, wait 5 s">

**The screen it ended on**, after: click at 695,712

<img src="final.png" width="512" alt="main while the baby sleeps: the final screen">
