# WatchTime · a wake-up stays a minute after the sleep's start

✅ **Holds.** With a sleep started at 11:47 AM (late in that minute) and a wake-up logged at 11:57 AM, tapping −5m twice stopped at 11:49 AM, "Woke up · −8m", instead of 11:47, and the screen reader list says "5 minutes earlier · button, disabled". 11:48 would have been less than a minute after the start to the second. Done then shows Logged "Woke up at 11:49 AM" over "Slept 2m", the clock minutes from 11:47 to 11:49.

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

- a sleep started on the watch at 11:56 AM, its start moved back to 11:47 AM from Main's "Asleep" title, so Main read "Asleep 10m"
- a wake-up logged with Woke up at 11:57 AM, moved back to 11:49 AM in Time
- the watch was reset with New watch before this sleep, and the clock was set to 0.85 s a step so that Logged stayed open

**Steps** (90)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 840,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 840,712">

3. after: drag from 900,712 to 560,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: drag from 900,712 to 560,712">

4. after: click at 840,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 840,712">

5. 👁 watched, 0.6 s after click at 227,494<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 227,494">

6. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 227,494">

7. 👁 watched, 1.6 s after click at 227,494<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.6 s after click at 227,494">

8. 👁 watched, 2.1 s after click at 227,494<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 227,494">

9. 👁 watched, 2.6 s after click at 227,494<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.6 s after click at 227,494">

10. 👁 watched, click at 953,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 953,712">

11. 👁 watched, 0.6 s after click at 953,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 953,712">

12. 👁 watched, 1.1 s after click at 953,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 953,712">

13. 👁 watched, 1.6 s after click at 953,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.6 s after click at 953,712">

14. 👁 watched, click at 840,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 840,712">

15. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 840,712">

16. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.1 s after click at 840,712">

17. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 3.1 s after click at 840,712">

18. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 4.1 s after click at 840,712">

19. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 5.1 s after click at 840,712">

20. 👁 watched, click at 840,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 840,712">

21. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.1 s after click at 840,712">

22. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 2.1 s after click at 840,712">

23. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 3.1 s after click at 840,712">

24. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 4.1 s after click at 840,712">

25. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 5.1 s after click at 840,712">

26. 👁 watched, click at 228,191<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 228,191">

27. 👁 watched, 0.6 s after click at 228,191<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.6 s after click at 228,191">

28. 👁 watched, 1.1 s after click at 228,191<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.1 s after click at 228,191">

29. 👁 watched, 1.6 s after click at 228,191<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.6 s after click at 228,191">

30. after: click at 227,494<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 227,494">

31. after: click at 155,324<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 155,324">

32. after: click at 155,324<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 155,324">

33. after: scroll down at 227,240<br>
   <img src="step-33.png" width="512" alt="step 33: after: scroll down at 227,240">

34. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 0.6 s after click at 227,508">

35. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.1 s after click at 227,508">

36. 👁 watched, click at 227,480<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, click at 227,480">

37. 👁 watched, 0.5 s after click at 227,480<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 0.5 s after click at 227,480">

38. 👁 watched, 0.9 s after click at 227,480<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 0.9 s after click at 227,480">

39. 👁 watched, 1.3 s after click at 227,480<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 1.3 s after click at 227,480">

40. after: click at 227,508<br>
   <img src="step-40.png" width="512" alt="step 40: after: click at 227,508">

41. 👁 watched, 0.5 s after click at 248,360<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 0.5 s after click at 248,360">

42. 👁 watched, 0.9 s after click at 248,360<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 0.9 s after click at 248,360">

43. 👁 watched, click at 572,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, click at 572,712">

44. 👁 watched, 0.6 s after click at 572,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 0.6 s after click at 572,712">

45. 👁 watched, 1.1 s after click at 572,712<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 1.1 s after click at 572,712">

46. 👁 watched, 1.6 s after click at 572,712<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 1.6 s after click at 572,712">

47. 👁 watched, click at 227,494<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, click at 227,494">

48. 👁 watched, 0.7 s after click at 227,494<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 0.7 s after click at 227,494">

49. 👁 watched, 1.3 s after click at 227,494<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 1.3 s after click at 227,494">

50. after: click at 248,360<br>
   <img src="step-50.png" width="512" alt="step 50: after: click at 248,360">

51. after: wait 2.5 s<br>
   <img src="step-51.png" width="512" alt="step 51: after: wait 2.5 s">

52. after: click at 228,191<br>
   <img src="step-52.png" width="512" alt="step 52: after: click at 228,191">

53. after: click at 155,324<br>
   <img src="step-53.png" width="512" alt="step 53: after: click at 155,324">

54. after: click at 155,324<br>
   <img src="step-54.png" width="512" alt="step 54: after: click at 155,324">

55. after: scroll down at 227,240<br>
   <img src="step-55.png" width="512" alt="step 55: after: scroll down at 227,240">

56. 👁 watched, 0.5 s after click at 227,508<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 0.5 s after click at 227,508">

57. 👁 watched, 0.9 s after click at 227,508<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 0.9 s after click at 227,508">

58. 👁 watched, click at 227,480<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, click at 227,480">

59. 👁 watched, 0.6 s after click at 227,480<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 0.6 s after click at 227,480">

60. 👁 watched, 1.2 s after click at 227,480<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 1.2 s after click at 227,480">

61. after: click at 227,508<br>
   <img src="step-61.png" width="512" alt="step 61: after: click at 227,508">

62. 👁 watched, 0.5 s after click at 248,360<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 0.5 s after click at 248,360">

63. 👁 watched, click at 572,712<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, click at 572,712">

64. 👁 watched, 0.6 s after click at 572,712<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, 0.6 s after click at 572,712">

65. 👁 watched, 1.1 s after click at 572,712<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 1.1 s after click at 572,712">

66. 👁 watched, click at 227,494<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, click at 227,494">

67. 👁 watched, 0.7 s after click at 227,494<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, 0.7 s after click at 227,494">

68. 👁 watched, 1.3 s after click at 227,494<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, 1.3 s after click at 227,494">

69. after: click at 248,360<br>
   <img src="step-69.png" width="512" alt="step 69: after: click at 248,360">

70. after: wait 2.5 s<br>
   <img src="step-70.png" width="512" alt="step 70: after: wait 2.5 s">

71. after: click at 228,191<br>
   <img src="step-71.png" width="512" alt="step 71: after: click at 228,191">

72. after: click at 155,324<br>
   <img src="step-72.png" width="512" alt="step 72: after: click at 155,324">

73. after: click at 155,324<br>
   <img src="step-73.png" width="512" alt="step 73: after: click at 155,324">

74. after: scroll down at 227,240<br>
   <img src="step-74.png" width="512" alt="step 74: after: scroll down at 227,240">

75. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-75.png" width="512" alt="step 75: 👁 watched, 0.6 s after click at 227,508">

76. 👁 watched, click at 840,712<br>
   <img src="step-76.png" width="512" alt="step 76: 👁 watched, click at 840,712">

77. after: click at 227,508<br>
   <img src="step-77.png" width="512" alt="step 77: after: click at 227,508">

78. 👁 watched, 0.6 s after click at 227,480<br>
   <img src="step-78.png" width="512" alt="step 78: 👁 watched, 0.6 s after click at 227,480">

79. 👁 watched, click at 953,712<br>
   <img src="step-79.png" width="512" alt="step 79: 👁 watched, click at 953,712">

80. 👁 watched, 0.6 s after click at 953,712<br>
   <img src="step-80.png" width="512" alt="step 80: 👁 watched, 0.6 s after click at 953,712">

81. 👁 watched, click at 248,360<br>
   <img src="step-81.png" width="512" alt="step 81: 👁 watched, click at 248,360">

82. 👁 watched, 0.7 s after click at 248,360<br>
   <img src="step-82.png" width="512" alt="step 82: 👁 watched, 0.7 s after click at 248,360">

83. 👁 watched, click at 155,324<br>
   <img src="step-83.png" width="512" alt="step 83: 👁 watched, click at 155,324">

84. 👁 watched, 0.7 s after click at 155,324<br>
   <img src="step-84.png" width="512" alt="step 84: 👁 watched, 0.7 s after click at 155,324">

85. 👁 watched, click at 155,324<br>
   <img src="step-85.png" width="512" alt="step 85: 👁 watched, click at 155,324">

86. 👁 watched, 0.8 s after click at 155,324<br>
   <img src="step-86.png" width="512" alt="step 86: 👁 watched, 0.8 s after click at 155,324">

87. 👁 watched, 1.5 s after click at 155,324<br>
   <img src="step-87.png" width="512" alt="step 87: 👁 watched, 1.5 s after click at 155,324">

88. after: click at 227,480<br>
   <img src="step-88.png" width="512" alt="step 88: after: click at 227,480">

89. 👁 watched, 0.8 s after click at 227,508<br>
   <img src="step-89.png" width="512" alt="step 89: 👁 watched, 0.8 s after click at 227,508">

90. 👁 watched, 1.5 s after click at 227,508<br>
   <img src="step-90.png" width="512" alt="step 90: 👁 watched, 1.5 s after click at 227,508">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="a wake-up stays a minute after the sleep's start: the final screen">
