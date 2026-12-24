# WatchTime · moving a sleep's start

✅ **Holds.** After tapping the time in Logged, −5m twice and Done, Logged read "Asleep at 12:32 PM", 10 minutes before the 12:42 PM start. Once Logged closed, Main's title reads "Asleep 10m" with the clock at 12:42, and the screen reader list says "Asleep, 10 minutes, since 12:32 PM".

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

- a new watch with no earlier logs
- a sleep started on the watch at 12:42 PM, its start moved back to 12:32 PM

**Steps** (28)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 840,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 840,712">

4. after: click at 227,494<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,494">

5. after: click at 953,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 953,712">

6. after: click at 227,382<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,382">

7. after: click at 953,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 953,712">

8. after: click at 155,324<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 155,324">

9. after: click at 155,324<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 155,324">

10. after: click at 227,508<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 227,508">

11. after: click at 953,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 953,712">

12. after: click at 953,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 953,712">

13. 👁 watched, 0.6 s after click at 953,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 953,712">

14. 👁 watched, 1.1 s after click at 953,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 953,712">

15. 👁 watched, 1.6 s after click at 953,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.6 s after click at 953,712">

16. 👁 watched, 2.1 s after click at 953,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.1 s after click at 953,712">

17. 👁 watched, 2.6 s after click at 953,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.6 s after click at 953,712">

18. 👁 watched, click at 953,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 953,712">

19. 👁 watched, 0.6 s after click at 953,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.6 s after click at 953,712">

20. 👁 watched, 1.1 s after click at 953,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 953,712">

21. 👁 watched, 1.6 s after click at 953,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.6 s after click at 953,712">

22. 👁 watched, 2.1 s after click at 953,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 2.1 s after click at 953,712">

23. 👁 watched, 2.6 s after click at 953,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 2.6 s after click at 953,712">

24. 👁 watched, click at 953,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, click at 953,712">

25. 👁 watched, 0.6 s after click at 953,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 0.6 s after click at 953,712">

26. 👁 watched, 1.1 s after click at 953,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.1 s after click at 953,712">

27. 👁 watched, 1.6 s after click at 953,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.6 s after click at 953,712">

28. 👁 watched, 2.1 s after click at 953,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 2.1 s after click at 953,712">

**The screen it ended on**, after: click at 953,712

<img src="final.png" width="512" alt="moving a sleep's start: the final screen">
