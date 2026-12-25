# WatchTime · a wake-up stays a minute after the sleep's start

✅ **Holds.** With the sleep's start at 9:37 PM and the wake-up at 9:48 PM, the first −5m gave 9:43 PM. The second stopped at the limit: Time read "Woke up · −9m" over 9:39 PM instead of moving the full 10 minutes, and "5 minutes earlier" was read as "button, disabled". This matches the spec's example (−9m, two clock minutes after the start); the app shows no seconds, so the limit was checked by the clock minutes and the offset. After Done, Logged reads "Woke up at 9:39 PM" over "Slept 2m".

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

- a sleep started on the watch at 9:47 PM, its start moved back 10 minutes to 9:37 PM through Time
- that sleep ended with Woke up at 9:48 PM, then the wake-up moved back to 9:39 PM
- the clock set to "0.85 s a step" to hold Logged open between taps

**Steps** (75)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 840,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 840,712">

3. after: wait 1.5 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1.5 s">

4. after: scroll down at 840,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: scroll down at 840,712">

5. after: drag from 900,712 to 560,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: drag from 900,712 to 560,712">

6. after: click at 840,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 840,712">

7. 👁 watched, 0.6 s after click at 227,494<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 227,494">

8. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 227,494">

9. 👁 watched, 1.6 s after click at 227,494<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 227,494">

10. 👁 watched, 2.1 s after click at 227,494<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 227,494">

11. 👁 watched, 2.6 s after click at 227,494<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.6 s after click at 227,494">

12. 👁 watched, click at 950,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 950,712">

13. 👁 watched, 0.9 s after click at 950,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.9 s after click at 950,712">

14. 👁 watched, 1.7 s after click at 950,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.7 s after click at 950,712">

15. 👁 watched, 2.5 s after click at 950,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.5 s after click at 950,712">

16. 👁 watched, 3.3 s after click at 950,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 3.3 s after click at 950,712">

17. 👁 watched, click at 227,382<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 227,382">

18. 👁 watched, 0.6 s after click at 227,382<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.6 s after click at 227,382">

19. 👁 watched, 1.1 s after click at 227,382<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 227,382">

20. 👁 watched, 1.6 s after click at 227,382<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.6 s after click at 227,382">

21. 👁 watched, click at 155,324<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 155,324">

22. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.6 s after click at 155,324">

23. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.1 s after click at 155,324">

24. 👁 watched, 1.6 s after click at 155,324<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.6 s after click at 155,324">

25. after: click at 227,494<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 227,494">

26. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 0.6 s after click at 155,324">

27. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.1 s after click at 155,324">

28. 👁 watched, 1.6 s after click at 155,324<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.6 s after click at 155,324">

29. after: click at 155,324<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 155,324">

30. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 0.6 s after click at 227,508">

31. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.1 s after click at 227,508">

32. 👁 watched, click at 950,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, click at 950,712">

33. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 0.6 s after click at 950,712">

34. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.1 s after click at 950,712">

35. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.6 s after click at 950,712">

36. 👁 watched, 2.1 s after click at 950,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 2.1 s after click at 950,712">

37. 👁 watched, 2.6 s after click at 950,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 2.6 s after click at 950,712">

38. 👁 watched, click at 950,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, click at 950,712">

39. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 0.6 s after click at 950,712">

40. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 1.1 s after click at 950,712">

41. 👁 watched, click at 950,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, click at 950,712">

42. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 0.6 s after click at 950,712">

43. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 1.1 s after click at 950,712">

44. 👁 watched, click at 950,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, click at 950,712">

45. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 0.6 s after click at 950,712">

46. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 1.1 s after click at 950,712">

47. 👁 watched, click at 950,712<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, click at 950,712">

48. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 0.6 s after click at 950,712">

49. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 1.1 s after click at 950,712">

50. 👁 watched, click at 950,712<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, click at 950,712">

51. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 0.6 s after click at 950,712">

52. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 1.1 s after click at 950,712">

53. 👁 watched, click at 227,494<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, click at 227,494">

54. 👁 watched, 0.6 s after click at 227,494<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 0.6 s after click at 227,494">

55. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 1.1 s after click at 227,494">

56. 👁 watched, click at 950,712<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, click at 950,712">

57. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 0.6 s after click at 950,712">

58. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 1.1 s after click at 950,712">

59. 👁 watched, click at 249,360<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, click at 249,360">

60. 👁 watched, 0.6 s after click at 249,360<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 0.6 s after click at 249,360">

61. 👁 watched, 1.1 s after click at 249,360<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 1.1 s after click at 249,360">

62. 👁 watched, click at 155,324<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, click at 155,324">

63. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, 0.6 s after click at 155,324">

64. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, 1.1 s after click at 155,324">

65. 👁 watched, 1.6 s after click at 155,324<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 1.6 s after click at 155,324">

66. after: click at 227,508<br>
   <img src="step-66.png" width="512" alt="step 66: after: click at 227,508">

67. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, 0.6 s after click at 155,324">

68. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, 1.1 s after click at 155,324">

69. 👁 watched, 1.6 s after click at 155,324<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, 1.6 s after click at 155,324">

70. 👁 watched, 2.1 s after click at 155,324<br>
   <img src="step-70.png" width="512" alt="step 70: 👁 watched, 2.1 s after click at 155,324">

71. after: click at 155,324<br>
   <img src="step-71.png" width="512" alt="step 71: after: click at 155,324">

72. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-72.png" width="512" alt="step 72: 👁 watched, 0.6 s after click at 227,508">

73. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-73.png" width="512" alt="step 73: 👁 watched, 1.1 s after click at 227,508">

74. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-74.png" width="512" alt="step 74: 👁 watched, 1.6 s after click at 227,508">

75. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-75.png" width="512" alt="step 75: 👁 watched, 2.1 s after click at 227,508">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="a wake-up stays a minute after the sleep's start: the final screen">
