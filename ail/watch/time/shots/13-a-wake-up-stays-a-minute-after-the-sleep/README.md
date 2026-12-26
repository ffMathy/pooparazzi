# WatchTime · a wake-up stays a minute after the sleep's start

❌ **Does not hold.** not decided after 60 actions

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

- nothing typed or made beyond what the steps below show

**Steps** (53)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: drag from 900,712 to 500,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: drag from 900,712 to 500,712">

3. after: click at 912,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 912,712">

4. after: wait 1 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1 s">

5. after: wait 1.5 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 1.5 s">

6. after: drag from 940,712 to 520,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: drag from 940,712 to 520,712">

7. after: click at 912,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 912,712">

8. 👁 watched, 1.1 s after click at 953,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 953,712">

9. 👁 watched, 2.1 s after click at 953,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 953,712">

10. 👁 watched, click at 840,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 840,712">

11. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 840,712">

12. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.1 s after click at 840,712">

13. 👁 watched, click at 840,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 840,712">

14. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 840,712">

15. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.1 s after click at 840,712">

16. 👁 watched, wait 15 s<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, wait 15 s">

17. after: click at 953,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 953,712">

18. after: wait 15 s<br>
   <img src="step-18.png" width="512" alt="step 18: after: wait 15 s">

19. after: wait 15 s<br>
   <img src="step-19.png" width="512" alt="step 19: after: wait 15 s">

20. after: wait 15 s<br>
   <img src="step-20.png" width="512" alt="step 20: after: wait 15 s">

21. 👁 watched, 0.6 s after click at 227,480<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.6 s after click at 227,480">

22. 👁 watched, 1.1 s after click at 227,480<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 227,480">

23. 👁 watched, 1.6 s after click at 227,480<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.6 s after click at 227,480">

24. after: click at 227,480<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 227,480">

25. 👁 watched, 0.6 s after click at 240,360<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 0.6 s after click at 240,360">

26. 👁 watched, 1.1 s after click at 240,360<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.1 s after click at 240,360">

27. 👁 watched, click at 75,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, click at 75,712">

28. after: click at 240,360<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 240,360">

29. 👁 watched, 0.6 s after click at 227,480<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 0.6 s after click at 227,480">

30. 👁 watched, 1.1 s after click at 227,480<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.1 s after click at 227,480">

31. 👁 watched, 1.6 s after click at 227,480<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.6 s after click at 227,480">

32. 👁 watched, 2.1 s after click at 227,480<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 2.1 s after click at 227,480">

33. after: click at 227,480<br>
   <img src="step-33.png" width="512" alt="step 33: after: click at 227,480">

34. after: wait 15 s<br>
   <img src="step-34.png" width="512" alt="step 34: after: wait 15 s">

35. after: wait 15 s<br>
   <img src="step-35.png" width="512" alt="step 35: after: wait 15 s">

36. after: wait 15 s<br>
   <img src="step-36.png" width="512" alt="step 36: after: wait 15 s">

37. after: wait 15 s<br>
   <img src="step-37.png" width="512" alt="step 37: after: wait 15 s">

38. after: wait 15 s<br>
   <img src="step-38.png" width="512" alt="step 38: after: wait 15 s">

39. after: wait 15 s<br>
   <img src="step-39.png" width="512" alt="step 39: after: wait 15 s">

40. after: wait 15 s<br>
   <img src="step-40.png" width="512" alt="step 40: after: wait 15 s">

41. after: wait 15 s<br>
   <img src="step-41.png" width="512" alt="step 41: after: wait 15 s">

42. after: wait 15 s<br>
   <img src="step-42.png" width="512" alt="step 42: after: wait 15 s">

43. after: wait 15 s<br>
   <img src="step-43.png" width="512" alt="step 43: after: wait 15 s">

44. after: click at 840,712<br>
   <img src="step-44.png" width="512" alt="step 44: after: click at 840,712">

45. 👁 watched, 0.6 s after click at 227,480<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 0.6 s after click at 227,480">

46. 👁 watched, 1.1 s after click at 227,480<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 1.1 s after click at 227,480">

47. 👁 watched, click at 953,712<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, click at 953,712">

48. 👁 watched, 0.6 s after click at 953,712<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 0.6 s after click at 953,712">

49. 👁 watched, click at 240,360<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, click at 240,360">

50. 👁 watched, 0.6 s after click at 240,360<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 0.6 s after click at 240,360">

51. 👁 watched, click at 953,712<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, click at 953,712">

52. 👁 watched, 0.6 s after click at 953,712<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 0.6 s after click at 953,712">

53. 👁 watched, 1.1 s after click at 953,712<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 1.1 s after click at 953,712">

**The screen it ended on**, after: click at 227,480

<img src="final.png" width="512" alt="a wake-up stays a minute after the sleep's start: the final screen">
