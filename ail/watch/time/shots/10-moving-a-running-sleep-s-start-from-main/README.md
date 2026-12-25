# WatchTime · moving a running sleep's start from main

✅ **Holds.** Tapping Main's "Asleep" title opened Time reading "Asleep" over 3:57 AM, the sleep's start (clock 4:27). After one tap on −5m it read "Asleep · −5m" over 3:52 AM, 35 minutes ago. After Done, Main is back with the title "Asleep 35m" (spoken "Asleep, 35 minutes, since 3:52 AM") and the sleep edge button reads "Woke up".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: moving a running sleep's start from main
Given a sleep that started 30 minutes ago on the watch, its Logged long closed
When the parent taps Main's "Asleep" title, taps −5m and Done
Then Time read "Asleep" over the sleep's start, then "Asleep · −5m" over the time 35 minutes ago
And Main is back with the title "Asleep" and the clock minutes since the moved start ("Asleep 35m" right then), and the sleep edge button "Woke up"
```

**Test data**

- a running sleep on the watch, its start moved back from 4:17 AM to 3:57 AM through Time so that it started 30 minutes before the clock's 4:27 AM, with Logged closed

**Steps** (16)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 1.1 s after click at 840,712">

3. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 2.1 s after click at 840,712">

4. 👁 watched, click at 228,191<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 228,191">

5. after: click at 840,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 840,712">

6. 👁 watched, 0.6 s after click at 952,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.6 s after click at 952,712">

7. 👁 watched, click at 155,324<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 155,324">

8. after: click at 952,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 952,712">

9. after: click at 155,324<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 155,324">

10. after: click at 155,324<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 155,324">

11. after: click at 155,324<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 155,324">

12. after: click at 228,508<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 228,508">

13. after: click at 228,191<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 228,191">

14. 👁 watched, 0.8 s after click at 952,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.8 s after click at 952,712">

15. 👁 watched, click at 155,324<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 155,324">

16. after: click at 952,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 952,712">

**The screen it ended on**, after: click at 228,508

<img src="final.png" width="512" alt="moving a running sleep's start from main: the final screen">
