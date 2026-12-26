# WatchTime · moving a sleep's start

✅ **Holds.** After tapping the time, −5m twice and Done, Logged read "Asleep at 7:12 PM", 10 minutes before the sleep's 7:22 PM start. Once Logged had closed, Main's title read "Asleep 11m" at 7:23 and "Asleep 12m" when the minute turned to 7:24, spoken "since 7:12 PM": the clock minutes since the moved start. "Asleep 10m" itself was not seen, because the clock had already passed 7:22 when Main was first seen.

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

- a new watch with no earlier logs, baby awake
- a sleep started on the watch at 7:22 PM, its start moved to 7:12 PM

**Steps** (35)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. 👁 watched, 0.5 s after click at 227,494<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.5 s after click at 227,494">

4. 👁 watched, 0.9 s after click at 227,494<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.9 s after click at 227,494">

5. 👁 watched, 1.3 s after click at 227,494<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.3 s after click at 227,494">

6. after: click at 227,494<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,494">

7. after: click at 841,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 841,712">

8. after: click at 572,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 572,712">

9. after: click at 841,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 841,712">

10. after: click at 227,494<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 227,494">

11. after: click at 950,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 950,712">

12. after: click at 227,382<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 227,382">

13. after: click at 155,324<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 155,324">

14. after: click at 155,324<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 155,324">

15. after: click at 227,508<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 227,508">

16. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 950,712">

17. 👁 watched, 2.1 s after click at 950,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.1 s after click at 950,712">

18. 👁 watched, 3.1 s after click at 950,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 3.1 s after click at 950,712">

19. 👁 watched, 4.1 s after click at 950,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 4.1 s after click at 950,712">

20. 👁 watched, 5.1 s after click at 950,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 5.1 s after click at 950,712">

21. 👁 watched, click at 841,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 841,712">

22. 👁 watched, 1.1 s after click at 841,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 841,712">

23. 👁 watched, 2.1 s after click at 841,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 2.1 s after click at 841,712">

24. 👁 watched, 3.1 s after click at 841,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 3.1 s after click at 841,712">

25. 👁 watched, 4.1 s after click at 841,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 4.1 s after click at 841,712">

26. 👁 watched, 5.1 s after click at 841,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 5.1 s after click at 841,712">

27. 👁 watched, 6.1 s after click at 841,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 6.1 s after click at 841,712">

28. 👁 watched, click at 841,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, click at 841,712">

29. 👁 watched, 1.1 s after click at 841,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.1 s after click at 841,712">

30. 👁 watched, 2.1 s after click at 841,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 2.1 s after click at 841,712">

31. 👁 watched, 3.1 s after click at 841,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 3.1 s after click at 841,712">

32. 👁 watched, 4.1 s after click at 841,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 4.1 s after click at 841,712">

33. 👁 watched, 5.1 s after click at 841,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 5.1 s after click at 841,712">

34. 👁 watched, 6.1 s after click at 841,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 6.1 s after click at 841,712">

35. 👁 watched, 7.1 s after click at 841,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 7.1 s after click at 841,712">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="moving a sleep's start: the final screen">
