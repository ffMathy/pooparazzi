# WatchTime · moving a sleep's start

✅ **Holds.** The sleep was started at 10:50 PM. After tapping Logged's time, −5m twice (Time read "Asleep · −10m", 10:40 PM) and Done, Logged read "Asleep at 10:40 PM", 10 minutes earlier. Once Logged closed, Main's title reads "Asleep 11m" (spoken "Asleep, 11 minutes, since 10:40 PM") with the watch clock at 10:51, which is the clock minutes since the moved start; the minute had turned from 10:50 to 10:51 during the scenario, so it is 11m rather than 10m.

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

- a freshly installed phone and watch (New: US, empty log)
- a sleep started on the watch at 10:50 PM, its start moved to 10:40 PM

**Steps** (43)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 494,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 494,712">

3. after: click at 956,497<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,497">

4. after: click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 359,712">

5. after: click at 912,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 912,712">

6. after: click at 840,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 840,712">

7. after: wait 0.5 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 0.5 s">

8. after: click at 227,382<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,382">

9. after: wait 0.5 s<br>
   <img src="step-09.png" width="512" alt="step 9: after: wait 0.5 s">

10. after: wait 0.5 s<br>
   <img src="step-10.png" width="512" alt="step 10: after: wait 0.5 s">

11. after: wait 0.5 s<br>
   <img src="step-11.png" width="512" alt="step 11: after: wait 0.5 s">

12. 👁 watched, 1.1 s after wait 0.5 s<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after wait 0.5 s">

13. 👁 watched, 2.1 s after wait 0.5 s<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after wait 0.5 s">

14. 👁 watched, 3.1 s after wait 0.5 s<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 3.1 s after wait 0.5 s">

15. 👁 watched, 4.1 s after wait 0.5 s<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 4.1 s after wait 0.5 s">

16. 👁 watched, 5.1 s after wait 0.5 s<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 5.1 s after wait 0.5 s">

17. 👁 watched, click at 952,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 952,712">

18. 👁 watched, 0.6 s after click at 952,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.6 s after click at 952,712">

19. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 952,712">

20. 👁 watched, 1.6 s after click at 952,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.6 s after click at 952,712">

21. 👁 watched, 2.1 s after click at 952,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 2.1 s after click at 952,712">

22. 👁 watched, 2.6 s after click at 952,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 2.6 s after click at 952,712">

23. 👁 watched, click at 952,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 952,712">

24. 👁 watched, 0.6 s after click at 952,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.6 s after click at 952,712">

25. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 952,712">

26. 👁 watched, 1.6 s after click at 952,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.6 s after click at 952,712">

27. 👁 watched, click at 952,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, click at 952,712">

28. 👁 watched, 0.6 s after click at 952,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 0.6 s after click at 952,712">

29. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.1 s after click at 952,712">

30. 👁 watched, 1.6 s after click at 952,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.6 s after click at 952,712">

31. 👁 watched, click at 952,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, click at 952,712">

32. 👁 watched, 0.6 s after click at 952,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 0.6 s after click at 952,712">

33. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.1 s after click at 952,712">

34. 👁 watched, 1.6 s after click at 952,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.6 s after click at 952,712">

35. 👁 watched, click at 952,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, click at 952,712">

36. 👁 watched, 0.6 s after click at 952,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 0.6 s after click at 952,712">

37. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 1.1 s after click at 952,712">

38. 👁 watched, 1.6 s after click at 952,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 1.6 s after click at 952,712">

39. 👁 watched, click at 952,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, click at 952,712">

40. 👁 watched, 0.6 s after click at 952,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 0.6 s after click at 952,712">

41. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 1.1 s after click at 952,712">

42. 👁 watched, 1.6 s after click at 952,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 1.6 s after click at 952,712">

43. 👁 watched, 2.1 s after click at 952,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 2.1 s after click at 952,712">

**The screen it ended on**, after: wait 0.5 s

<img src="final.png" width="512" alt="moving a sleep's start: the final screen">
