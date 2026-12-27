# WatchTime · a wake-up stays a minute after the sleep's start

✅ **Holds.** With a sleep from 12:09 AM ended at 12:19 AM, the first −5m gave 12:14 AM and the second stopped at 12:10 AM, reading "Woke up · −9m", with −5m greyed out and read as "5 minutes earlier · button, disabled". After Done, Logged shows "Woke up at 12:10 AM" over "Slept 1m", the clock minutes from 12:09 to 12:10, which the scenario allows when the seconds permit. The app shows no seconds, so the limit was checked to the minute.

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

- a running sleep on a new watch, its start moved from 11:43 PM to 12:09 AM, 10 minutes before the clock's 12:19 AM
- that sleep ended with Woke up at 12:19 AM, then its wake-up moved back to 12:10 AM
- the clock slowed to "0.85 s a step" so that Logged stayed open long enough to tap its time

**Steps** (53)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 840,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 840,712">

3. after: wait 1.5 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1.5 s">

4. after: click at 840,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 840,712">

5. after: click at 950,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 950,712">

6. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 840,712">

7. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 840,712">

8. 👁 watched, click at 228,191<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 228,191">

9. after: click at 840,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 840,712">

10. after: click at 155,324<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 155,324">

11. after: click at 572,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 572,712">

12. after: click at 228,191<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 228,191">

13. after: click at 299,324<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 299,324">

14. after: click at 299,324<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 299,324">

15. after: click at 299,324<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 299,324">

16. after: click at 299,324<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 299,324">

17. after: click at 299,324<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 299,324">

18. after: click at 227,508<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 227,508">

19. after: click at 227,480<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 227,480">

20. 👁 watched, 0.6 s after click at 250,336<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 0.6 s after click at 250,336">

21. 👁 watched, 1.1 s after click at 250,336<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.1 s after click at 250,336">

22. 👁 watched, click at 572,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 572,712">

23. after: click at 250,336<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 250,336">

24. after: click at 228,191<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 228,191">

25. after: click at 299,324<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 299,324">

26. after: click at 299,324<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 299,324">

27. after: click at 299,324<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 299,324">

28. after: click at 299,324<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 299,324">

29. after: click at 299,324<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 299,324">

30. after: scroll down at 227,400<br>
   <img src="step-30.png" width="512" alt="step 30: after: scroll down at 227,400">

31. after: click at 227,508<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 227,508">

32. after: click at 840,712<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 840,712">

33. 👁 watched, 0.6 s after click at 227,480<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 0.6 s after click at 227,480">

34. 👁 watched, 1.1 s after click at 227,480<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.1 s after click at 227,480">

35. 👁 watched, 1.6 s after click at 227,480<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.6 s after click at 227,480">

36. 👁 watched, click at 950,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, click at 950,712">

37. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 0.6 s after click at 950,712">

38. 👁 watched, click at 250,336<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, click at 250,336">

39. 👁 watched, 0.6 s after click at 250,336<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 0.6 s after click at 250,336">

40. 👁 watched, 1.1 s after click at 250,336<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 1.1 s after click at 250,336">

41. 👁 watched, click at 155,324<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, click at 155,324">

42. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 0.6 s after click at 155,324">

43. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 1.1 s after click at 155,324">

44. 👁 watched, 1.6 s after click at 155,324<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 1.6 s after click at 155,324">

45. after: click at 227,480<br>
   <img src="step-45.png" width="512" alt="step 45: after: click at 227,480">

46. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 0.6 s after click at 155,324">

47. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 1.1 s after click at 155,324">

48. 👁 watched, 1.6 s after click at 155,324<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 1.6 s after click at 155,324">

49. after: click at 155,324<br>
   <img src="step-49.png" width="512" alt="step 49: after: click at 155,324">

50. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 0.6 s after click at 227,508">

51. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 1.1 s after click at 227,508">

52. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 1.6 s after click at 227,508">

53. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 2.1 s after click at 227,508">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="a wake-up stays a minute after the sleep's start: the final screen">
