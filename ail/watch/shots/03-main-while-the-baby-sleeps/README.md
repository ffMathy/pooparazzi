# Watch · main while the baby sleeps

✅ **Holds.** With a sleep started at 11:04 PM, Main at 11:14 showed the title "Asleep 10m" and the edge button "Woke up" over the history icon and "10m", spoken "Asleep, 10 minutes, since 11:04 PM". Once the minute turned to 11:15, the title reads "Asleep 11m" and the edge button reads "Woke up" over the history icon and "11m". The screen reader list says "Asleep, 11 minutes, since 11:04 PM" and "Woke up, end sleep · Asleep since 11:04 PM".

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

- a running sleep started on the watch, its start set to 11:04 PM in the sleep start editor, 10 minutes before the watch's 11:14

**Steps** (17)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,494<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,494">

3. after: click at 227,358<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,358">

4. after: click at 75,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 75,712">

5. after: click at 841,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 841,712">

6. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 950,712">

7. 👁 watched, 2.1 s after click at 950,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 950,712">

8. 👁 watched, click at 841,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 841,712">

9. after: click at 950,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 950,712">

10. after: click at 841,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 841,712">

11. after: click at 228,191<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 228,191">

12. after: click at 155,324<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 155,324">

13. after: scroll up at 227,240<br>
   <img src="step-13.png" width="512" alt="step 13: after: scroll up at 227,240">

14. after: scroll up at 227,240<br>
   <img src="step-14.png" width="512" alt="step 14: after: scroll up at 227,240">

15. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 227,508">

16. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.1 s after click at 227,508">

17. 👁 watched, wait 15 s<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, wait 15 s">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="main while the baby sleeps: the final screen">
