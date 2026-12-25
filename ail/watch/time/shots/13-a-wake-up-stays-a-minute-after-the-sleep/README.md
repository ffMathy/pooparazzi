# WatchTime · a wake-up stays a minute after the sleep's start

✅ **Holds.** From Logged's Time, tapping −5m twice on a 4:37 AM wake-up (sleep start 4:27 AM) stopped at the limit instead of going back 10 minutes: "Woke up · −8m" over 4:29 AM, with −5m dimmed and read as "5 minutes earlier · button, disabled". The app shows no seconds, but 4:29 fits a start late in the 4:27 minute, where 4:28 would be less than a minute after it. After Done, Logged reads "Woke up at 4:29 AM" over "Slept 2m", the clock minutes from 4:27 to 4:29.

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

- a new watch with no earlier sleep
- a sleep started at 4:36 AM, its start moved back to 4:27 AM through Main's "Asleep" title
- a wake-up logged with Woke up at 4:37 AM ("Slept 10m"), with the clock held at 0.85 s a step to keep Logged open

**Steps** (79)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 840,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 840,712">

3. after: wait 1.5 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1.5 s">

4. after: wait 1.5 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1.5 s">

5. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 950,712">

6. 👁 watched, 2.1 s after click at 950,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.1 s after click at 950,712">

7. 👁 watched, click at 840,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 840,712">

8. 👁 watched, 1.6 s after click at 840,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.6 s after click at 840,712">

9. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 3.1 s after click at 840,712">

10. 👁 watched, 4.6 s after click at 840,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 4.6 s after click at 840,712">

11. 👁 watched, click at 840,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 840,712">

12. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.1 s after click at 840,712">

13. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 4.1 s after click at 840,712">

14. 👁 watched, 6.1 s after click at 840,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 6.1 s after click at 840,712">

15. 👁 watched, click at 228,191<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 228,191">

16. after: click at 950,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 950,712">

17. 👁 watched, 1.1 s after click at 572,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 572,712">

18. 👁 watched, 2.1 s after click at 572,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 2.1 s after click at 572,712">

19. 👁 watched, click at 227,490<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 227,490">

20. 👁 watched, 0.6 s after click at 227,490<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 0.6 s after click at 227,490">

21. 👁 watched, 1.1 s after click at 227,490<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.1 s after click at 227,490">

22. 👁 watched, 1.6 s after click at 227,490<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.6 s after click at 227,490">

23. after: click at 572,712<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 572,712">

24. 👁 watched, 0.6 s after click at 228,191<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.6 s after click at 228,191">

25. 👁 watched, 1.1 s after click at 228,191<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 228,191">

26. 👁 watched, 1.6 s after click at 228,191<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.6 s after click at 228,191">

27. after: click at 228,191<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 228,191">

28. after: click at 155,324<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 155,324">

29. after: click at 155,324<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 155,324">

30. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 0.6 s after click at 227,508">

31. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.1 s after click at 227,508">

32. 👁 watched, wait 1 s<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, wait 1 s">

33. after: click at 227,508<br>
   <img src="step-33.png" width="512" alt="step 33: after: click at 227,508">

34. after: scroll down at 227,400<br>
   <img src="step-34.png" width="512" alt="step 34: after: scroll down at 227,400">

35. after: scroll down at 227,400<br>
   <img src="step-35.png" width="512" alt="step 35: after: scroll down at 227,400">

36. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 0.6 s after click at 227,508">

37. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 1.1 s after click at 227,508">

38. 👁 watched, click at 227,480<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, click at 227,480">

39. 👁 watched, 0.5 s after click at 227,480<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 0.5 s after click at 227,480">

40. 👁 watched, 0.9 s after click at 227,480<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 0.9 s after click at 227,480">

41. 👁 watched, 1.3 s after click at 227,480<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 1.3 s after click at 227,480">

42. after: click at 227,508<br>
   <img src="step-42.png" width="512" alt="step 42: after: click at 227,508">

43. 👁 watched, 0.5 s after click at 227,360<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 0.5 s after click at 227,360">

44. 👁 watched, 0.9 s after click at 227,360<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 0.9 s after click at 227,360">

45. 👁 watched, click at 572,712<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, click at 572,712">

46. 👁 watched, 0.6 s after click at 572,712<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 0.6 s after click at 572,712">

47. 👁 watched, 1.1 s after click at 572,712<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 1.1 s after click at 572,712">

48. 👁 watched, click at 227,490<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, click at 227,490">

49. 👁 watched, 0.6 s after click at 227,490<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 0.6 s after click at 227,490">

50. 👁 watched, 1.1 s after click at 227,490<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 1.1 s after click at 227,490">

51. 👁 watched, 1.6 s after click at 227,490<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 1.6 s after click at 227,490">

52. after: click at 227,360<br>
   <img src="step-52.png" width="512" alt="step 52: after: click at 227,360">

53. 👁 watched, 0.5 s after click at 228,191<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 0.5 s after click at 228,191">

54. 👁 watched, 0.9 s after click at 228,191<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 0.9 s after click at 228,191">

55. 👁 watched, 1.3 s after click at 228,191<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 1.3 s after click at 228,191">

56. after: click at 228,191<br>
   <img src="step-56.png" width="512" alt="step 56: after: click at 228,191">

57. after: click at 155,324<br>
   <img src="step-57.png" width="512" alt="step 57: after: click at 155,324">

58. after: click at 155,324<br>
   <img src="step-58.png" width="512" alt="step 58: after: click at 155,324">

59. after: scroll down at 227,400<br>
   <img src="step-59.png" width="512" alt="step 59: after: scroll down at 227,400">

60. 👁 watched, 0.5 s after click at 227,508<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 0.5 s after click at 227,508">

61. 👁 watched, 0.9 s after click at 227,508<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 0.9 s after click at 227,508">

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

68. 👁 watched, click at 227,360<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, click at 227,360">

69. 👁 watched, 0.6 s after click at 227,360<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, 0.6 s after click at 227,360">

70. 👁 watched, click at 950,712<br>
   <img src="step-70.png" width="512" alt="step 70: 👁 watched, click at 950,712">

71. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-71.png" width="512" alt="step 71: 👁 watched, 0.6 s after click at 950,712">

72. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-72.png" width="512" alt="step 72: 👁 watched, 1.1 s after click at 950,712">

73. after: click at 227,480<br>
   <img src="step-73.png" width="512" alt="step 73: after: click at 227,480">

74. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-74.png" width="512" alt="step 74: 👁 watched, 0.6 s after click at 155,324">

75. 👁 watched, click at 155,324<br>
   <img src="step-75.png" width="512" alt="step 75: 👁 watched, click at 155,324">

76. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-76.png" width="512" alt="step 76: 👁 watched, 0.6 s after click at 155,324">

77. 👁 watched, click at 227,508<br>
   <img src="step-77.png" width="512" alt="step 77: 👁 watched, click at 227,508">

78. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-78.png" width="512" alt="step 78: 👁 watched, 0.6 s after click at 227,508">

79. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-79.png" width="512" alt="step 79: 👁 watched, 1.1 s after click at 227,508">

**The screen it ended on**, after: click at 155,324

<img src="final.png" width="512" alt="a wake-up stays a minute after the sleep's start: the final screen">
