# WatchTime · moving a running sleep's start from main

✅ **Holds.** From Main at "Asleep 30m" (clock 1:27), tapping the title opened Time reading "Asleep" over 12:57 AM. After −5m it read "Asleep · −5m" over 12:52 AM, 35 minutes ago. Done went back to Main, which now shows the title "Asleep 35m" (spoken "Asleep, 35 minutes, since 12:52 AM") and the sleep edge button "Woke up".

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

- a running sleep on the watch, first started at 1:14 AM, its start moved through Time to 12:57 AM so that it was 30 minutes old at 1:27 AM, with Logged closed
- no feeds and no diapers logged

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: drag from 900,712 to 500,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: drag from 900,712 to 500,712">

3. after: click at 912,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 912,712">

4. after: click at 840,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 840,712">

5. after: click at 840,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 840,712">

6. after: click at 228,190<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 228,190">

7. after: click at 155,324<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 155,324">

8. after: click at 155,324<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 155,324">

9. after: click at 155,324<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 155,324">

10. after: scroll up at 228,400<br>
   <img src="step-10.png" width="512" alt="step 10: after: scroll up at 228,400">

11. after: click at 228,508<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 228,508">

12. after: click at 228,190<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 228,190">

13. after: click at 155,324<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 155,324">

**The screen it ended on**, after: click at 228,508

<img src="final.png" width="512" alt="moving a running sleep's start from main: the final screen">
