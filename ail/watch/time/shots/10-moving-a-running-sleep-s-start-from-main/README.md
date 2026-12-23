# WatchTime · moving a running sleep's start from main

✅ **Holds.** Tapping Main's "Asleep" title opened Time reading "Asleep" over the start, 3:03 PM; −5m made it "Asleep · −5m" over 2:58 PM. After Done, Main is back at 3:34 with the title "Asleep 36m", the clock minutes since the moved start 2:58 PM (the sleep was 31 minutes old when Time was opened, as the minute had turned), and the sleep edge button reads "Woke up".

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

- a sleep started on the watch at 3:33 PM, its start moved back 30 minutes to 3:03 PM through Time to make it 30 minutes old
- the same sleep's start then moved by the scenario to 2:58 PM

**Steps** (17)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,494<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,494">

4. after: wait 6 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 6 s">

5. after: click at 695,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 695,712">

6. after: click at 695,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 695,712">

7. after: click at 695,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 695,712">

8. after: click at 228,191<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 228,191">

9. after: click at 155,324<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 155,324">

10. after: click at 155,324<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 155,324">

11. after: click at 155,324<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 155,324">

12. after: click at 155,324<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 155,324">

13. after: click at 155,324<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 155,324">

14. after: click at 155,324<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 155,324">

15. after: click at 227,508<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 227,508">

16. after: click at 228,191<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 228,191">

17. after: click at 155,324<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 155,324">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="moving a running sleep's start from main: the final screen">
