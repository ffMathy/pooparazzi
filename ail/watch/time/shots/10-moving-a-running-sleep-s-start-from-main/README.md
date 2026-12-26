# WatchTime · moving a running sleep's start from main

✅ **Holds.** From Main reading "Asleep 30m" at 11:51, tapping the title opened Time with "Asleep" over 11:21 AM, the sleep's start. After −5m it read "Asleep · −5m" over 11:16 AM, 35 minutes ago. After Done, Main is back with the title "Asleep 35m" (spoken "Asleep, 35 minutes, since 11:16 AM") and the sleep edge button "Woke up".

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

- a sleep started on the watch at 11:50 AM, its start moved back through Time to 11:21 AM so that it was 30 minutes old at 11:51, with Logged closed

**Steps** (26)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 840,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 840,712">

3. after: drag from 900,712 to 560,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: drag from 900,712 to 560,712">

4. after: click at 227,494<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,494">

5. after: click at 227,382<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,382">

6. after: click at 75,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 75,712">

7. 👁 watched, 0.6 s after click at 228,191<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 228,191">

8. 👁 watched, 1.1 s after click at 228,191<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 228,191">

9. 👁 watched, 1.6 s after click at 228,191<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 228,191">

10. after: click at 228,191<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 228,191">

11. after: click at 155,324<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 155,324">

12. after: click at 155,324<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 155,324">

13. after: click at 155,324<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 155,324">

14. after: click at 155,324<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 155,324">

15. after: click at 155,324<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 155,324">

16. after: click at 155,324<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 155,324">

17. after: scroll down at 227,400<br>
   <img src="step-17.png" width="512" alt="step 17: after: scroll down at 227,400">

18. after: click at 227,508<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 227,508">

19. 👁 watched, 0.6 s after click at 228,191<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.6 s after click at 228,191">

20. 👁 watched, 1.1 s after click at 228,191<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 228,191">

21. 👁 watched, 1.6 s after click at 228,191<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.6 s after click at 228,191">

22. after: click at 228,191<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 228,191">

23. after: click at 155,324<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 155,324">

24. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.6 s after click at 227,508">

25. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 227,508">

26. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.6 s after click at 227,508">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="moving a running sleep's start from main: the final screen">
