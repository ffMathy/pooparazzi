# WatchTime · moving a sleep's start

✅ **Holds.** After tapping the time on Logged, −5m twice and Done, Logged read "Asleep at 3:21 PM", 10 minutes before the 3:31 PM start. Once Logged closed, Main's title reads "Asleep 11m" at 3:32, which is the clock minutes since the moved start of 3:21 PM (the minute turned from 3:31 to 3:32 while Logged was open).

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

- a sleep started on the watch at 3:31 PM, its start moved back to 3:21 PM

**Steps** (27)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 494,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 494,712">

4. after: click at 957,498<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 957,498">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. after: click at 912,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 912,712">

7. 👁 watched, 0.7 s after click at 227,494<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.7 s after click at 227,494">

8. 👁 watched, 1.3 s after click at 227,494<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.3 s after click at 227,494">

9. after: click at 227,494<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,494">

10. after: click at 695,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 695,712">

11. after: click at 494,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 494,712">

12. after: click at 359,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 359,712">

13. after: click at 912,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 912,712">

14. after: click at 695,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 695,712">

15. after: click at 825,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 825,712">

16. after: click at 240,382<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 240,382">

17. after: click at 155,324<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 155,324">

18. after: click at 155,324<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 155,324">

19. after: click at 227,508<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 227,508">

20. after: click at 825,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 825,712">

21. after: click at 825,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 825,712">

22. after: click at 825,712<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 825,712">

23. after: click at 825,712<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 825,712">

24. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.6 s after click at 825,712">

25. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 825,712">

26. 👁 watched, 1.6 s after click at 825,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.6 s after click at 825,712">

27. 👁 watched, 2.1 s after click at 825,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 2.1 s after click at 825,712">

**The screen it ended on**, after: click at 825,712

<img src="final.png" width="512" alt="moving a sleep's start: the final screen">
