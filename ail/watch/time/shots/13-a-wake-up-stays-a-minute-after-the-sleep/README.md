# WatchTime · a wake-up stays a minute after the sleep's start

✅ **Holds.** With a sleep started at 5:51 PM and ended with Woke up at 6:01 PM, opening Time from Logged and tapping −5m twice gave 5:56 PM, then stopped at 5:52 PM under "Woke up · −9m", with "5 minutes earlier · button, disabled" in the screen reader list. Done shows Logged "Woke up at 5:52 PM" over "Slept 1m", the clock minutes from 5:51 to 5:52. The app shows no seconds, so the stop was checked to the minute.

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

- a new watch with no earlier sleeps
- a sleep started at 6:01 PM, its start moved back 10 minutes to 5:51 PM through Main's "Asleep" title
- that sleep ended with Woke up at 6:01 PM, its wake-up then moved to 5:52 PM

**Steps** (68)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 841,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 841,712">

3. after: wait 1.5 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1.5 s">

4. after: wait 1.5 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1.5 s">

5. after: click at 841,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 841,712">

6. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 950,712">

7. 👁 watched, 2.1 s after click at 950,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 950,712">

8. 👁 watched, 3.1 s after click at 950,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 3.1 s after click at 950,712">

9. 👁 watched, click at 227,250<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 227,250">

10. 👁 watched, 1.1 s after click at 227,250<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 227,250">

11. 👁 watched, 2.1 s after click at 227,250<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 227,250">

12. 👁 watched, click at 950,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 950,712">

13. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 950,712">

14. 👁 watched, 2.1 s after click at 950,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.1 s after click at 950,712">

15. 👁 watched, click at 841,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 841,712">

16. 👁 watched, 1.1 s after click at 841,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 841,712">

17. 👁 watched, 2.1 s after click at 841,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.1 s after click at 841,712">

18. after: click at 950,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 950,712">

19. after: click at 230,191<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 230,191">

20. 👁 watched, 1.1 s after click at 572,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 572,712">

21. 👁 watched, click at 227,494<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 227,494">

22. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 227,494">

23. 👁 watched, 2.1 s after click at 227,494<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 2.1 s after click at 227,494">

24. after: click at 572,712<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 572,712">

25. after: click at 230,191<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 230,191">

26. after: click at 155,324<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 155,324">

27. after: click at 155,324<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 155,324">

28. after: scroll down at 227,400<br>
   <img src="step-28.png" width="512" alt="step 28: after: scroll down at 227,400">

29. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 0.6 s after click at 227,508">

30. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.1 s after click at 227,508">

31. 👁 watched, click at 227,480<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, click at 227,480">

32. 👁 watched, 0.6 s after click at 227,480<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 0.6 s after click at 227,480">

33. 👁 watched, 1.1 s after click at 227,480<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.1 s after click at 227,480">

34. 👁 watched, 1.6 s after click at 227,480<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.6 s after click at 227,480">

35. after: click at 227,508<br>
   <img src="step-35.png" width="512" alt="step 35: after: click at 227,508">

36. 👁 watched, 0.6 s after click at 572,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 0.6 s after click at 572,712">

37. 👁 watched, 1.1 s after click at 572,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 1.1 s after click at 572,712">

38. 👁 watched, click at 227,490<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, click at 227,490">

39. 👁 watched, 1.6 s after click at 227,490<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 1.6 s after click at 227,490">

40. 👁 watched, 3.1 s after click at 227,490<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 3.1 s after click at 227,490">

41. 👁 watched, 4.6 s after click at 227,490<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 4.6 s after click at 227,490">

42. 👁 watched, click at 230,191<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, click at 230,191">

43. after: click at 572,712<br>
   <img src="step-43.png" width="512" alt="step 43: after: click at 572,712">

44. after: click at 155,324<br>
   <img src="step-44.png" width="512" alt="step 44: after: click at 155,324">

45. after: click at 155,324<br>
   <img src="step-45.png" width="512" alt="step 45: after: click at 155,324">

46. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 0.6 s after click at 227,508">

47. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 1.1 s after click at 227,508">

48. 👁 watched, click at 841,712<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, click at 841,712">

49. after: click at 227,508<br>
   <img src="step-49.png" width="512" alt="step 49: after: click at 227,508">

50. 👁 watched, 0.6 s after click at 227,480<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 0.6 s after click at 227,480">

51. 👁 watched, 1.1 s after click at 227,480<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 1.1 s after click at 227,480">

52. 👁 watched, click at 950,712<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, click at 950,712">

53. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 0.6 s after click at 950,712">

54. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 1.1 s after click at 950,712">

55. 👁 watched, click at 240,360<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, click at 240,360">

56. 👁 watched, 0.6 s after click at 240,360<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 0.6 s after click at 240,360">

57. 👁 watched, 1.1 s after click at 240,360<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 1.1 s after click at 240,360">

58. 👁 watched, click at 950,712<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, click at 950,712">

59. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 0.6 s after click at 950,712">

60. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 1.1 s after click at 950,712">

61. after: click at 227,480<br>
   <img src="step-61.png" width="512" alt="step 61: after: click at 227,480">

62. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 0.6 s after click at 155,324">

63. 👁 watched, click at 155,324<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, click at 155,324">

64. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, 0.6 s after click at 155,324">

65. 👁 watched, click at 227,508<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, click at 227,508">

66. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, 0.6 s after click at 227,508">

67. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, 1.1 s after click at 227,508">

68. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, 1.6 s after click at 227,508">

**The screen it ended on**, after: click at 155,324

<img src="final.png" width="512" alt="a wake-up stays a minute after the sleep's start: the final screen">
