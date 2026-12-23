# Watch · main while the baby sleeps

✅ **Holds.** With a sleep started at 9:40 PM, Main at 9:50 read "Asleep 10m" with the edge button "Woke up" over the history icon and 10m. Once the clock turned to 9:51 the title reads "Asleep 11m", spoken "Asleep, 11 minutes, since 9:40 PM", and the edge button reads "Woke up" over the history icon and 11m, spoken "Woke up, end sleep" in the state "Asleep since 9:40 PM".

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

- a running sleep started on the watch, its start set back to 9:40 PM, 10 minutes before the clock's 9:50 PM

**Steps** (14)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,494<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,494">

3. after: click at 227,382<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,382">

4. after: click at 75,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 75,712">

5. after: click at 228,191<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 228,191">

6. after: click at 155,324<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 155,324">

7. after: click at 155,324<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 155,324">

8. after: scroll down at 227,240<br>
   <img src="step-08.png" width="512" alt="step 8: after: scroll down at 227,240">

9. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 227,508">

10. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 227,508">

11. 👁 watched, 3.1 s after click at 227,508<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 3.1 s after click at 227,508">

12. 👁 watched, wait 1 s<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, wait 1 s">

13. 👁 watched, wait 1 s<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, wait 1 s">

14. 👁 watched, 10.1 s after wait 1 s<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 10.1 s after wait 1 s">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="main while the baby sleeps: the final screen">
