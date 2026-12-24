# WatchTime · moving a running sleep's start from main

✅ **Holds.** Tapping Main's "Asleep 30m" title opened Time reading "Asleep" over 10:23 PM, the sleep's start. After one −5m it read "Asleep · −5m" over 10:18 PM, 35 minutes before the clock's 10:53. Done went back to Main, which now shows the title "Asleep 35m" (spoken "Asleep, 35 minutes, since 10:18 PM") and the sleep edge button "Woke up".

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

- a fresh watch (New watch), with the clock in 0.85 s step mode
- a sleep started on the watch at 10:53 PM, its start moved back 30 minutes to 10:23 PM through Logged's Time, with Logged then left to close

**Steps** (24)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 841,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 841,712">

4. after: drag from 900,712 to 500,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: drag from 900,712 to 500,712">

5. after: click at 912,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 912,712">

6. after: click at 950,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 950,712">

7. after: click at 950,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 950,712">

8. after: click at 950,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 950,712">

9. after: click at 155,324<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 155,324">

10. after: click at 155,324<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 155,324">

11. after: click at 155,324<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 155,324">

12. after: wait 1 s<br>
   <img src="step-12.png" width="512" alt="step 12: after: wait 1 s">

13. after: wait 1 s<br>
   <img src="step-13.png" width="512" alt="step 13: after: wait 1 s">

14. after: wait 1 s<br>
   <img src="step-14.png" width="512" alt="step 14: after: wait 1 s">

15. after: wait 1 s<br>
   <img src="step-15.png" width="512" alt="step 15: after: wait 1 s">

16. after: click at 950,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 950,712">

17. after: click at 950,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 950,712">

18. after: click at 950,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 950,712">

19. after: click at 950,712<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 950,712">

20. after: click at 950,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 950,712">

21. after: click at 950,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 950,712">

22. after: click at 950,712<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 950,712">

23. after: click at 155,324<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 155,324">

24. after: wait 1 s<br>
   <img src="step-24.png" width="512" alt="step 24: after: wait 1 s">

**The screen it ended on**, after: wait 1 s

<img src="final.png" width="512" alt="moving a running sleep's start from main: the final screen">
