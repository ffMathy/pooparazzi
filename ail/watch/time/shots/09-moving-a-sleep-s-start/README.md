# WatchTime · moving a sleep's start

✅ **Holds.** After tapping the time on Logged ("Asleep at 1:24 AM"), −5m twice and Done, Logged read "Asleep at 1:14 AM", 10 minutes earlier. Once Logged closed, Main's title reads "Asleep 10m" with the clock at 1:24, and the screen reader says "Asleep, 10 minutes, since 1:14 AM".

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

- a sleep started on a clean watch at 1:24 AM, its start moved back to 1:14 AM

**Steps** (37)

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

7. 👁 watched, 0.5 s after click at 248,382<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.5 s after click at 248,382">

8. 👁 watched, 0.9 s after click at 248,382<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.9 s after click at 248,382">

9. 👁 watched, click at 572,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 572,712">

10. after: click at 248,382<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 248,382">

11. after: wait 0.3 s<br>
   <img src="step-11.png" width="512" alt="step 11: after: wait 0.3 s">

12. after: click at 840,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 840,712">

13. after: click at 572,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 572,712">

14. after: click at 840,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 840,712">

15. after: click at 227,494<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 227,494">

16. after: click at 950,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 950,712">

17. after: click at 248,382<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 248,382">

18. after: click at 155,324<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 155,324">

19. after: click at 950,712<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 950,712">

20. after: click at 155,324<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 155,324">

21. after: click at 227,508<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 227,508">

22. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.6 s after click at 950,712">

23. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.1 s after click at 950,712">

24. 👁 watched, click at 950,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, click at 950,712">

25. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 0.6 s after click at 950,712">

26. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.1 s after click at 950,712">

27. after: click at 950,712<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 950,712">

28. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 0.6 s after click at 950,712">

29. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.1 s after click at 950,712">

30. after: click at 950,712<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 950,712">

31. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 0.6 s after click at 950,712">

32. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.1 s after click at 950,712">

33. after: click at 950,712<br>
   <img src="step-33.png" width="512" alt="step 33: after: click at 950,712">

34. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 0.6 s after click at 950,712">

35. 👁 watched, click at 950,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, click at 950,712">

36. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 0.6 s after click at 950,712">

37. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 1.1 s after click at 950,712">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="moving a sleep's start: the final screen">
