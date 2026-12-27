# WatchTime · moving a sleep's start

✅ **Holds.** After tapping Logged's time, −5m twice (Time read "Asleep · −10m" over 7:14 PM) and Done, Logged read "Asleep at 7:14 PM" with the clock at 7:24, 10 minutes ago. Once Logged closed, Main's title reads "Asleep 10m" (screen reader: "Asleep, 10 minutes, since 7:14 PM").

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: moving a sleep's start
Given Logged for a sleep started just now, after its first second
When the parent taps its time, taps −5m twice and Done
Then Logged reads "Asleep at" the time 10 minutes ago
And once Logged has closed, Main's title reads "Asleep" and the clock minutes since the moved start ("Asleep 10m" right then)
```

**Test data**

- typed “feed 1h”
- a fresh install with one feed logged 1 hour ago (6:24 PM), baby awake
- a sleep started on the watch at 7:24 PM, its start moved to 7:14 PM

**Steps** (17)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 494,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 494,712">

3. after: type “feed 1h” at 600,444<br>
   <img src="step-03.png" width="512" alt="step 3: after: type “feed 1h” at 600,444">

4. after: click at 957,453<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 957,453">

5. after: type “feed 1h” at 600,451<br>
   <img src="step-05.png" width="512" alt="step 5: after: type “feed 1h” at 600,451">

6. after: click at 357,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 357,712">

7. after: click at 951,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 951,712">

8. after: click at 840,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 840,712">

9. after: click at 955,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 955,712">

10. after: click at 955,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 955,712">

11. after: click at 155,324<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 155,324">

12. after: click at 950,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 950,712">

13. after: click at 227,508<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 227,508">

14. after: click at 950,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 950,712">

15. after: click at 950,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 950,712">

16. after: click at 950,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 950,712">

17. after: click at 950,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 950,712">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="moving a sleep's start: the final screen">
