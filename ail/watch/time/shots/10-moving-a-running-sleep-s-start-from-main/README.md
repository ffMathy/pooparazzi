# WatchTime · moving a running sleep's start from main

✅ **Holds.** Tapping Main's "Asleep 30m" title opened Time reading "Asleep" over 12:43 AM (the sleep's start); after −5m it read "Asleep · −5m" over 12:38 AM, 35 minutes before 1:13. After Done, Main is back with the title "Asleep 35m" (since 12:38 AM) and the sleep edge button reads "Woke up".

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
- a running sleep started 30 minutes ago (12:43 AM, with the clock at 1:13 AM), set up with the Logs box text "sleep 30m to now" and New: US, then opened on the watch with no Logged showing

**Steps** (19)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 840,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 840,712">

3. after: drag from 900,712 to 500,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: drag from 900,712 to 500,712">

4. after: type “sleep 30m to now” at 630,496<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 30m to now” at 630,496">

5. 👁 watched, 3.6 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.6 s after click at 359,712">

6. 👁 watched, click at 912,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 912,712">

7. 👁 watched, 1.1 s after click at 912,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 912,712">

8. 👁 watched, 2.1 s after click at 912,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 912,712">

9. 👁 watched, click at 228,191<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 228,191">

10. 👁 watched, 1.1 s after click at 228,191<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 228,191">

11. 👁 watched, 2.1 s after click at 228,191<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 228,191">

12. after: click at 359,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 359,712">

13. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 155,324">

14. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 155,324">

15. after: click at 155,324<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 155,324">

16. 👁 watched, 0.6 s after click at 228,508<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.6 s after click at 228,508">

17. 👁 watched, 1.1 s after click at 228,508<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 228,508">

18. 👁 watched, 1.6 s after click at 228,508<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.6 s after click at 228,508">

19. 👁 watched, 2.1 s after click at 228,508<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 2.1 s after click at 228,508">

**The screen it ended on**, after: click at 228,508

<img src="final.png" width="512" alt="moving a running sleep's start from main: the final screen">
