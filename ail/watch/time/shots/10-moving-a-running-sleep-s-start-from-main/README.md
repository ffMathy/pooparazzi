# WatchTime · moving a running sleep's start from main

✅ **Holds.** Tapping Main's "Asleep" title opened Time reading "Asleep" over the sleep's start, 5:24 PM; after −5m it read "Asleep · −5m" over 5:19 PM, 5 minutes before that start. After Done, Main is back (not Logged) with the title "Asleep 37m" at 5:56, the clock minutes since the moved start of 5:19 PM, and the sleep edge button reads "Woke up". The sleep was 31 minutes old rather than exactly 30 when Time was opened, as the real-time clock moved on during setup, so the figures are a minute or two above the scenario's "35m" example.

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

- a sleep started on the watch at 5:54 PM, its start moved back 30 minutes to 5:24 PM through Time, so that it was about 30 minutes old with Logged closed

**Steps** (16)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: drag from 900,712 to 560,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: drag from 900,712 to 560,712">

3. after: click at 840,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 840,712">

4. after: click at 227,494<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,494">

5. after: click at 840,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 840,712">

6. after: click at 840,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 840,712">

7. after: click at 228,191<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 228,191">

8. after: click at 155,324<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 155,324">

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

14. after: click at 227,508<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 227,508">

15. after: click at 228,191<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 228,191">

16. after: click at 155,324<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 155,324">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="moving a running sleep's start from main: the final screen">
