# WatchTime · a wake-up stays a minute after the sleep's start

✅ **Holds.** With a sleep started at 7:38 AM and ended with Woke up at 7:48 AM, tapping −5m twice in Time stopped at 7:39 AM, reading "Woke up · −9m" instead of −10m, with −5m disabled ("5 minutes earlier · button, disabled"). After Done, Logged shows "Woke up at 7:39 AM" over "Slept 1m", which the scenario allows when the seconds allow.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a wake-up stays a minute after the sleep's start
Given a sleep that started 10 minutes ago, just ended with Woke up
When the parent opens Time from its Logged and taps −5m twice
Then the time stops at the first whole minute at least a minute after the start, to the second: from a start at 5:42:50, a wake-up at 5:53:05 goes back to 5:44:05, "Woke up · −9m", and −5m can't be tapped any more
And Done shows Logged "Woke up at" that time over how long the baby slept in clock minutes ("Slept 2m" there, "Slept 1m" when the seconds allow)
```

**Test data**

- a sleep started on the watch at 7:48 AM, its start moved back 10 minutes to 7:38 AM through Time
- that sleep ended with Woke up at 7:48 AM, the wake-up then moved back to 7:39 AM

**Steps** (48)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 840,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 840,712">

3. after: drag from 900,712 to 560,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: drag from 900,712 to 560,712">

4. after: click at 840,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 840,712">

5. after: wait 1.5 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 1.5 s">

6. after: scroll down at 700,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: scroll down at 700,712">

7. 👁 watched, 0.6 s after click at 248,382<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 248,382">

8. 👁 watched, 1.1 s after click at 248,382<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 248,382">

9. 👁 watched, 1.6 s after click at 248,382<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 248,382">

10. 👁 watched, click at 155,324<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 155,324">

11. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 155,324">

12. 👁 watched, 2.1 s after click at 155,324<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.1 s after click at 155,324">

13. 👁 watched, click at 227,508<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 227,508">

14. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after click at 227,508">

15. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 227,508">

16. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.6 s after click at 227,508">

17. 👁 watched, click at 952,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 952,712">

18. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 952,712">

19. 👁 watched, 2.1 s after click at 952,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 2.1 s after click at 952,712">

20. 👁 watched, click at 227,250<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 227,250">

21. 👁 watched, 1.1 s after click at 227,250<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.1 s after click at 227,250">

22. 👁 watched, 2.1 s after click at 227,250<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 2.1 s after click at 227,250">

23. 👁 watched, click at 227,480<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 227,480">

24. 👁 watched, 0.6 s after click at 227,480<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.6 s after click at 227,480">

25. 👁 watched, 1.1 s after click at 227,480<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 227,480">

26. 👁 watched, 1.6 s after click at 227,480<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.6 s after click at 227,480">

27. 👁 watched, click at 248,360<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, click at 248,360">

28. 👁 watched, 0.6 s after click at 248,360<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 0.6 s after click at 248,360">

29. 👁 watched, 1.1 s after click at 248,360<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.1 s after click at 248,360">

30. 👁 watched, 1.6 s after click at 248,360<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.6 s after click at 248,360">

31. 👁 watched, click at 248,360<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, click at 248,360">

32. 👁 watched, 0.6 s after click at 248,360<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 0.6 s after click at 248,360">

33. 👁 watched, 1.1 s after click at 248,360<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.1 s after click at 248,360">

34. 👁 watched, 1.6 s after click at 248,360<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.6 s after click at 248,360">

35. 👁 watched, click at 155,324<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, click at 155,324">

36. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 0.6 s after click at 155,324">

37. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 1.1 s after click at 155,324">

38. 👁 watched, 1.6 s after click at 155,324<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 1.6 s after click at 155,324">

39. after: click at 248,382<br>
   <img src="step-39.png" width="512" alt="step 39: after: click at 248,382">

40. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 0.6 s after click at 155,324">

41. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 1.1 s after click at 155,324">

42. 👁 watched, 1.6 s after click at 155,324<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 1.6 s after click at 155,324">

43. 👁 watched, 2.1 s after click at 155,324<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 2.1 s after click at 155,324">

44. 👁 watched, click at 227,508<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, click at 227,508">

45. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 0.6 s after click at 227,508">

46. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 1.1 s after click at 227,508">

47. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 1.6 s after click at 227,508">

48. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 2.1 s after click at 227,508">

**The screen it ended on**, after: click at 155,324

<img src="final.png" width="512" alt="a wake-up stays a minute after the sleep's start: the final screen">
