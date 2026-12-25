# WatchTime · moving a sleep's start

✅ **Holds.** After tapping the time in Logged, −5m twice and Done, Logged read "Asleep at 9:26 AM", 10 minutes before the 9:36 start. Once Logged closed, Main's title reads "Asleep 10m" with the clock at 9:36 (spoken "Asleep, 10 minutes, since 9:26 AM").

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

- a fresh phone and watch with no earlier sleep (an earlier trial sleep was cancelled with Woke up)
- a sleep started on the watch at 9:36 AM, its start moved back to 9:26 AM

**Steps** (38)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 494,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 494,712">

4. after: click at 956,497<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 956,497">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. after: click at 912,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 912,712">

7. 👁 watched, 0.6 s after click at 227,494<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 227,494">

8. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 227,494">

9. 👁 watched, 1.6 s after click at 227,494<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 227,494">

10. after: click at 227,494<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 227,494">

11. after: click at 840,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 840,712">

12. after: wait 1 s<br>
   <img src="step-12.png" width="512" alt="step 12: after: wait 1 s">

13. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 952,712">

14. 👁 watched, 2.1 s after click at 952,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.1 s after click at 952,712">

15. 👁 watched, click at 952,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 952,712">

16. 👁 watched, 0.6 s after click at 952,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.6 s after click at 952,712">

17. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 952,712">

18. 👁 watched, 1.6 s after click at 952,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.6 s after click at 952,712">

19. 👁 watched, click at 952,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 952,712">

20. after: click at 952,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 952,712">

21. after: click at 250,382<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 250,382">

22. after: click at 155,324<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 155,324">

23. after: click at 952,712<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 952,712">

24. after: click at 227,508<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 227,508">

25. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 952,712">

26. 👁 watched, 2.1 s after click at 952,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 2.1 s after click at 952,712">

27. 👁 watched, click at 952,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, click at 952,712">

28. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.1 s after click at 952,712">

29. 👁 watched, click at 952,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, click at 952,712">

30. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.1 s after click at 952,712">

31. 👁 watched, click at 952,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, click at 952,712">

32. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.1 s after click at 952,712">

33. 👁 watched, click at 952,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, click at 952,712">

34. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.1 s after click at 952,712">

35. 👁 watched, click at 952,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, click at 952,712">

36. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.1 s after click at 952,712">

37. 👁 watched, 2.1 s after click at 952,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 2.1 s after click at 952,712">

38. 👁 watched, 3.1 s after click at 952,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 3.1 s after click at 952,712">

**The screen it ended on**, after: click at 952,712

<img src="final.png" width="512" alt="moving a sleep's start: the final screen">
