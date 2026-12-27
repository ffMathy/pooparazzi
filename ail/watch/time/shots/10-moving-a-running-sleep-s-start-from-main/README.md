# WatchTime · moving a running sleep's start from main

✅ **Holds.** Tapping Main's "Asleep 30m" title opened Time reading "Asleep" over 11:43 PM, the sleep's start. After −5m it read "Asleep · −5m" over 11:38 PM, 35 minutes before the clock's 12:13. After Done, Main is back with the title "Asleep 35m" (since 11:38 PM) and the sleep edge button "Woke up".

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

- typed “sleep 30m to now”
- a running sleep started 30 minutes ago (11:43 PM, clock 12:13 AM), set up with "sleep 30m to now" in the phone app's Logs box and New: US, then shown on the joined watch with no Logged open

**Steps** (16)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: drag from 940,712 to 560,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: drag from 940,712 to 560,712">

3. after: click at 840,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 840,712">

4. after: click at 227,494<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,494">

5. after: drag from 900,712 to 480,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: drag from 900,712 to 480,712">

6. after: click at 912,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 912,712">

7. after: click at 494,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 494,712">

8. after: type “sleep 30m to now” at 630,490<br>
   <img src="step-08.png" width="512" alt="step 8: after: type “sleep 30m to now” at 630,490">

9. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 359,712">

10. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 4.1 s after click at 359,712">

11. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 6.1 s after click at 359,712">

12. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 8.1 s after click at 359,712">

13. 👁 watched, click at 912,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 912,712">

14. after: click at 359,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 359,712">

15. after: click at 228,191<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 228,191">

16. after: click at 155,324<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 155,324">

**The screen it ended on**, after: wait 1 s

<img src="final.png" width="512" alt="moving a running sleep's start from main: the final screen">
