# WatchTime · moving a sleep's start

✅ **Holds.** After tapping Logged's time, −5m twice and Done, Logged read "Asleep at 4:17 AM", 10 minutes before the 4:27 AM start. Once Logged closed, Main's title reads "Asleep 10m" with the clock at 4:27 (spoken "Asleep, 10 minutes, since 4:17 AM").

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

- a sleep started on the watch at 4:27 AM, its start moved back 10 minutes to 4:17 AM

**Steps** (24)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 571,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 571,712">

3. after: click at 841,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 841,712">

4. after: click at 227,494<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,494">

5. after: click at 950,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 950,712">

6. after: click at 227,382<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,382">

7. after: click at 155,324<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 155,324">

8. after: click at 155,324<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 155,324">

9. after: click at 950,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 950,712">

10. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 950,712">

11. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 950,712">

12. 👁 watched, click at 950,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 950,712">

13. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 950,712">

14. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 950,712">

15. 👁 watched, click at 950,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 950,712">

16. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.6 s after click at 950,712">

17. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 950,712">

18. 👁 watched, click at 950,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 950,712">

19. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.6 s after click at 950,712">

20. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 950,712">

21. 👁 watched, click at 950,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 950,712">

22. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.6 s after click at 950,712">

23. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.1 s after click at 950,712">

24. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.6 s after click at 950,712">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="moving a sleep's start: the final screen">
