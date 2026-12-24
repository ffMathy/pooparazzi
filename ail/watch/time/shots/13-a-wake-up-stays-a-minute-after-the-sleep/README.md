# WatchTime · a wake-up stays a minute after the sleep's start

✅ **Holds.** After tapping −5m twice, Time stopped at "Woke up · −9m" over 12:43 PM (sleep's start 12:41 PM, wake-up 12:52 PM) instead of going to −10m, and −5m was disabled ("5 minutes earlier · button, disabled"). Done then brought back Logged reading "Woke up at 12:43 PM" over "Slept 2m", the clock minutes from 12:41 to 12:43. The app shows no seconds, so the limit was checked to the minute; it matches the spec's −9m example.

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

- a new watch with an empty log
- a sleep started at 12:51 PM, its start moved back ten minutes to 12:41 PM through Time
- the sleep ended with Woke up at 12:52 PM (Slept 11m), then moved back to 12:43 PM

**Steps** (79)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 840,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 840,712">

3. after: wait 1.5 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1.5 s">

4. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.6 s after click at 950,712">

5. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 950,712">

6. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.6 s after click at 950,712">

7. 👁 watched, click at 950,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 950,712">

8. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after click at 950,712">

9. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 950,712">

10. 👁 watched, click at 840,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 840,712">

11. after: click at 950,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 950,712">

12. after: click at 840,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 840,712">

13. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 155,324">

14. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 155,324">

15. 👁 watched, click at 572,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 572,712">

16. 👁 watched, 0.6 s after click at 572,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.6 s after click at 572,712">

17. 👁 watched, 1.1 s after click at 572,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 572,712">

18. 👁 watched, 1.6 s after click at 572,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.6 s after click at 572,712">

19. 👁 watched, click at 227,494<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 227,494">

20. 👁 watched, 0.6 s after click at 227,494<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 0.6 s after click at 227,494">

21. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.1 s after click at 227,494">

22. 👁 watched, 1.6 s after click at 227,494<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.6 s after click at 227,494">

23. 👁 watched, 2.1 s after click at 227,494<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 2.1 s after click at 227,494">

24. after: click at 155,324<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 155,324">

25. 👁 watched, 0.6 s after click at 228,191<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 0.6 s after click at 228,191">

26. 👁 watched, 1.1 s after click at 228,191<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.1 s after click at 228,191">

27. 👁 watched, 1.6 s after click at 228,191<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.6 s after click at 228,191">

28. after: click at 228,191<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 228,191">

29. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 0.6 s after click at 155,324">

30. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.1 s after click at 155,324">

31. after: click at 155,324<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 155,324">

32. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 0.6 s after click at 155,324">

33. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.1 s after click at 155,324">

34. after: click at 155,324<br>
   <img src="step-34.png" width="512" alt="step 34: after: click at 155,324">

35. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 0.6 s after click at 227,508">

36. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.1 s after click at 227,508">

37. 👁 watched, click at 227,480<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, click at 227,480">

38. 👁 watched, 0.6 s after click at 227,480<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 0.6 s after click at 227,480">

39. 👁 watched, 1.1 s after click at 227,480<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 1.1 s after click at 227,480">

40. 👁 watched, 1.6 s after click at 227,480<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 1.6 s after click at 227,480">

41. after: click at 227,508<br>
   <img src="step-41.png" width="512" alt="step 41: after: click at 227,508">

42. 👁 watched, 0.6 s after click at 572,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 0.6 s after click at 572,712">

43. 👁 watched, 1.1 s after click at 572,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 1.1 s after click at 572,712">

44. 👁 watched, 1.6 s after click at 572,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 1.6 s after click at 572,712">

45. 👁 watched, click at 227,494<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, click at 227,494">

46. 👁 watched, 0.6 s after click at 227,494<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 0.6 s after click at 227,494">

47. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 1.1 s after click at 227,494">

48. 👁 watched, 1.6 s after click at 227,494<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 1.6 s after click at 227,494">

49. after: click at 572,712<br>
   <img src="step-49.png" width="512" alt="step 49: after: click at 572,712">

50. 👁 watched, 0.5 s after click at 228,191<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 0.5 s after click at 228,191">

51. 👁 watched, 0.9 s after click at 228,191<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 0.9 s after click at 228,191">

52. 👁 watched, 1.3 s after click at 228,191<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 1.3 s after click at 228,191">

53. after: click at 228,191<br>
   <img src="step-53.png" width="512" alt="step 53: after: click at 228,191">

54. 👁 watched, 0.5 s after click at 155,324<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 0.5 s after click at 155,324">

55. 👁 watched, 0.9 s after click at 155,324<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 0.9 s after click at 155,324">

56. after: click at 155,324<br>
   <img src="step-56.png" width="512" alt="step 56: after: click at 155,324">

57. 👁 watched, 0.5 s after click at 155,324<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 0.5 s after click at 155,324">

58. 👁 watched, 0.9 s after click at 155,324<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 0.9 s after click at 155,324">

59. after: click at 155,324<br>
   <img src="step-59.png" width="512" alt="step 59: after: click at 155,324">

60. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 0.6 s after click at 227,508">

61. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 1.1 s after click at 227,508">

62. 👁 watched, click at 840,712<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, click at 840,712">

63. after: click at 227,508<br>
   <img src="step-63.png" width="512" alt="step 63: after: click at 227,508">

64. 👁 watched, 0.6 s after click at 227,480<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, 0.6 s after click at 227,480">

65. 👁 watched, 1.1 s after click at 227,480<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 1.1 s after click at 227,480">

66. 👁 watched, click at 950,712<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, click at 950,712">

67. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, 0.6 s after click at 950,712">

68. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, 1.1 s after click at 950,712">

69. 👁 watched, click at 249,382<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, click at 249,382">

70. 👁 watched, 0.6 s after click at 249,382<br>
   <img src="step-70.png" width="512" alt="step 70: 👁 watched, 0.6 s after click at 249,382">

71. 👁 watched, 1.1 s after click at 249,382<br>
   <img src="step-71.png" width="512" alt="step 71: 👁 watched, 1.1 s after click at 249,382">

72. 👁 watched, click at 155,324<br>
   <img src="step-72.png" width="512" alt="step 72: 👁 watched, click at 155,324">

73. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-73.png" width="512" alt="step 73: 👁 watched, 0.6 s after click at 155,324">

74. 👁 watched, click at 155,324<br>
   <img src="step-74.png" width="512" alt="step 74: 👁 watched, click at 155,324">

75. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-75.png" width="512" alt="step 75: 👁 watched, 0.6 s after click at 155,324">

76. 👁 watched, click at 227,508<br>
   <img src="step-76.png" width="512" alt="step 76: 👁 watched, click at 227,508">

77. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-77.png" width="512" alt="step 77: 👁 watched, 0.6 s after click at 227,508">

78. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-78.png" width="512" alt="step 78: 👁 watched, 1.1 s after click at 227,508">

79. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-79.png" width="512" alt="step 79: 👁 watched, 1.6 s after click at 227,508">

**The screen it ended on**, after: click at 227,480

<img src="final.png" width="512" alt="a wake-up stays a minute after the sleep's start: the final screen">
