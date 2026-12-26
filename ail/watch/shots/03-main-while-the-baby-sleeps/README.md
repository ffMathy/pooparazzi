# Watch · main while the baby sleeps

✅ **Holds.** At 5:27, with the sleep started at 5:16 AM (10 minutes back, the minute since turned), Main's title line reads "Asleep 11m", spoken "Asleep, 11 minutes, since 5:16 AM". The sleep edge button reads "Woke up" over the history icon and "11m", spoken "Woke up, end sleep" in the state "Asleep since 5:16 AM". Both durations are the clock minutes from 5:16 to 5:27. The "Asleep 10m" reading from before the minute turned was not seen on screen; the 11m reading is the one the scenario gives for after it.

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

- a running sleep started on the watch at 5:26 AM, its start then moved back with -5m twice to 5:16 AM
- the watch's clock held at 5:27 with the Clock control

**Steps** (18)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,494<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,494">

3. after: click at 227,382<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,382">

4. after: click at 75,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 75,712">

5. after: click at 840,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 840,712">

6. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 950,712">

7. 👁 watched, 2.1 s after click at 950,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 950,712">

8. 👁 watched, click at 950,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 950,712">

9. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after click at 950,712">

10. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 950,712">

11. 👁 watched, click at 950,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 950,712">

12. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.6 s after click at 950,712">

13. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 950,712">

14. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.6 s after click at 950,712">

15. 👁 watched, click at 950,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 950,712">

16. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 950,712">

17. 👁 watched, 2.1 s after click at 950,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.1 s after click at 950,712">

18. 👁 watched, 3.1 s after click at 950,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 3.1 s after click at 950,712">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="main while the baby sleeps: the final screen">
