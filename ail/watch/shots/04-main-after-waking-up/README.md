# Watch · main after waking up

✅ **Holds.** Back on Main at 8:32, the sleep edge button reads "Start sleep" over the history icon and "just now", and the screen reader gives its state as "Awake since 8:32 PM", the time the confirmation gave for the wake-up ("Woke up at 8:32 PM"). There is no title line: only the system time 8:32 is above the rows, and the screen reader reads nothing before the Feed row. In an earlier run the button read "1m" at 8:31 after waking at 8:30, so it counts clock minutes.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: main after waking up
Given a sleep that started 10 minutes ago and has just ended with Woke up
When the parent is back on Main
Then the sleep edge button reads "Start sleep" over how long awake in clock minutes ("just now" within the wake-up's minute), in the state "Awake since" the wake-up's time
And the title line says nothing
```

**Test data**

- a new watch with no feeds or diapers logged
- a sleep started on the watch, its start moved 10 minutes back to 8:21 PM, ended with Woke up at 8:32 PM
- an earlier run on another new watch: a sleep from 8:19 PM ended with Woke up at 8:30 PM

**Steps** (83)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,494<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,494">

4. after: click at 248,382<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 248,382">

5. after: click at 75,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 75,712">

6. after: click at 695,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 695,712">

7. after: click at 695,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 695,712">

8. after: click at 228,191<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 228,191">

9. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after click at 825,712">

10. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 825,712">

11. 👁 watched, 1.6 s after click at 825,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.6 s after click at 825,712">

12. 👁 watched, click at 155,324<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 155,324">

13. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 155,324">

14. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 155,324">

15. 👁 watched, click at 155,324<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 155,324">

16. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.6 s after click at 155,324">

17. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 155,324">

18. 👁 watched, click at 227,508<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 227,508">

19. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.6 s after click at 227,508">

20. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 227,508">

21. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.6 s after click at 227,508">

22. 👁 watched, click at 227,490<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 227,490">

23. 👁 watched, 0.6 s after click at 227,490<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 0.6 s after click at 227,490">

24. 👁 watched, 1.1 s after click at 227,490<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.1 s after click at 227,490">

25. 👁 watched, 1.6 s after click at 227,490<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.6 s after click at 227,490">

26. 👁 watched, 2.1 s after click at 227,490<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 2.1 s after click at 227,490">

27. 👁 watched, 2.6 s after click at 227,490<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 2.6 s after click at 227,490">

28. 👁 watched, 3.1 s after click at 227,490<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 3.1 s after click at 227,490">

29. 👁 watched, 3.6 s after click at 227,490<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 3.6 s after click at 227,490">

30. 👁 watched, click at 825,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, click at 825,712">

31. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 0.6 s after click at 825,712">

32. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.1 s after click at 825,712">

33. 👁 watched, 1.6 s after click at 825,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.6 s after click at 825,712">

34. 👁 watched, 2.1 s after click at 825,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 2.1 s after click at 825,712">

35. 👁 watched, 2.6 s after click at 825,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 2.6 s after click at 825,712">

36. 👁 watched, 3.1 s after click at 825,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 3.1 s after click at 825,712">

37. 👁 watched, 3.6 s after click at 825,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 3.6 s after click at 825,712">

38. 👁 watched, click at 825,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, click at 825,712">

39. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 0.6 s after click at 825,712">

40. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 1.1 s after click at 825,712">

41. 👁 watched, 1.6 s after click at 825,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 1.6 s after click at 825,712">

42. 👁 watched, 2.1 s after click at 825,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 2.1 s after click at 825,712">

43. 👁 watched, 2.6 s after click at 825,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 2.6 s after click at 825,712">

44. 👁 watched, click at 695,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, click at 695,712">

45. 👁 watched, 0.8 s after click at 695,712<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 0.8 s after click at 695,712">

46. 👁 watched, 1.6 s after click at 695,712<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 1.6 s after click at 695,712">

47. 👁 watched, 2.3 s after click at 695,712<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 2.3 s after click at 695,712">

48. 👁 watched, 3.1 s after click at 695,712<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 3.1 s after click at 695,712">

49. 👁 watched, 3.8 s after click at 695,712<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 3.8 s after click at 695,712">

50. 👁 watched, 4.6 s after click at 695,712<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 4.6 s after click at 695,712">

51. 👁 watched, 5.3 s after click at 695,712<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 5.3 s after click at 695,712">

52. 👁 watched, click at 572,712<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, click at 572,712">

53. 👁 watched, 0.6 s after click at 572,712<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 0.6 s after click at 572,712">

54. 👁 watched, 1.1 s after click at 572,712<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 1.1 s after click at 572,712">

55. 👁 watched, 1.6 s after click at 572,712<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 1.6 s after click at 572,712">

56. 👁 watched, click at 227,494<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, click at 227,494">

57. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 1.1 s after click at 227,494">

58. 👁 watched, 2.1 s after click at 227,494<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 2.1 s after click at 227,494">

59. 👁 watched, 3.1 s after click at 227,494<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 3.1 s after click at 227,494">

60. 👁 watched, 4.1 s after click at 227,494<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 4.1 s after click at 227,494">

61. 👁 watched, 5.1 s after click at 227,494<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 5.1 s after click at 227,494">

62. 👁 watched, click at 228,191<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, click at 228,191">

63. 👁 watched, 1.1 s after click at 228,191<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, 1.1 s after click at 228,191">

64. 👁 watched, 2.1 s after click at 228,191<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, 2.1 s after click at 228,191">

65. after: click at 825,712<br>
   <img src="step-65.png" width="512" alt="step 65: after: click at 825,712">

66. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, 0.6 s after click at 155,324">

67. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, 1.1 s after click at 155,324">

68. after: click at 155,324<br>
   <img src="step-68.png" width="512" alt="step 68: after: click at 155,324">

69. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, 0.6 s after click at 155,324">

70. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-70.png" width="512" alt="step 70: 👁 watched, 1.1 s after click at 155,324">

71. after: click at 155,324<br>
   <img src="step-71.png" width="512" alt="step 71: after: click at 155,324">

72. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-72.png" width="512" alt="step 72: 👁 watched, 0.6 s after click at 227,508">

73. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-73.png" width="512" alt="step 73: 👁 watched, 1.1 s after click at 227,508">

74. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-74.png" width="512" alt="step 74: 👁 watched, 1.6 s after click at 227,508">

75. 👁 watched, click at 227,490<br>
   <img src="step-75.png" width="512" alt="step 75: 👁 watched, click at 227,490">

76. 👁 watched, 1.1 s after click at 227,490<br>
   <img src="step-76.png" width="512" alt="step 76: 👁 watched, 1.1 s after click at 227,490">

77. 👁 watched, 2.1 s after click at 227,490<br>
   <img src="step-77.png" width="512" alt="step 77: 👁 watched, 2.1 s after click at 227,490">

78. 👁 watched, 3.1 s after click at 227,490<br>
   <img src="step-78.png" width="512" alt="step 78: 👁 watched, 3.1 s after click at 227,490">

79. 👁 watched, 4.1 s after click at 227,490<br>
   <img src="step-79.png" width="512" alt="step 79: 👁 watched, 4.1 s after click at 227,490">

80. 👁 watched, 5.1 s after click at 227,490<br>
   <img src="step-80.png" width="512" alt="step 80: 👁 watched, 5.1 s after click at 227,490">

81. 👁 watched, 6.1 s after click at 227,490<br>
   <img src="step-81.png" width="512" alt="step 81: 👁 watched, 6.1 s after click at 227,490">

82. 👁 watched, 7.1 s after click at 227,490<br>
   <img src="step-82.png" width="512" alt="step 82: 👁 watched, 7.1 s after click at 227,490">

83. 👁 watched, 8.1 s after click at 227,490<br>
   <img src="step-83.png" width="512" alt="step 83: 👁 watched, 8.1 s after click at 227,490">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="main after waking up: the final screen">
