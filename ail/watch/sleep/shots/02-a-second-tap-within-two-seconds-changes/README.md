# WatchSleep · a second tap within two seconds changes nothing on the watch

✅ **Holds.** Tapping Woke up within two seconds of the sleep's start changed the edge button to "Already" over "asleep", spoken "Already asleep", while the title stayed "Asleep &lt;1m" (since 6:54 AM). After about two seconds of app time (advanced with the held clock at 0.3 s a step) the button reads "Woke up" again, spoken "Woke up, end sleep", in the state "Asleep since 6:54 AM", and the title still reads "Asleep &lt;1m", so the sleep kept running.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a second tap within two seconds changes nothing on the watch
Given a sleep started a second ago, its Logged closed with a tap on the background
When the parent taps Woke up
Then the sleep edge button reads "Already" over "asleep", spoken "Already asleep", and the sleep keeps running
And two seconds later it reads "Woke up" again
```

**Test data**

- a sleep started on the watch at 6:54 AM, its Logged closed with a tap on the background
- earlier sleeps started and cancelled within a minute while setting up
- the app's clock held at 0.3 s a step

**Steps** (82)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 840,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 840,712">

3. after: wait 0.5 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 0.5 s">

4. after: wait 1 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1 s">

5. 👁 watched, 0.6 s after click at 350,250<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 350,250">

6. 👁 watched, 1.1 s after click at 350,250<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 350,250">

7. 👁 watched, wait 0.2 s<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, wait 0.2 s">

8. after: click at 350,250<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 350,250">

9. 👁 watched, 0.4 s after click at 350,250<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.4 s after click at 350,250">

10. 👁 watched, 0.7 s after click at 350,250<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.7 s after click at 350,250">

11. 👁 watched, click at 350,250<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 350,250">

12. 👁 watched, 0.4 s after click at 350,250<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.4 s after click at 350,250">

13. 👁 watched, 0.7 s after click at 350,250<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.7 s after click at 350,250">

14. after: click at 350,250<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 350,250">

15. 👁 watched, 0.5 s after click at 227,490<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.5 s after click at 227,490">

16. 👁 watched, 0.9 s after click at 227,490<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.9 s after click at 227,490">

17. 👁 watched, 1.3 s after click at 227,490<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.3 s after click at 227,490">

18. 👁 watched, 1.7 s after click at 227,490<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.7 s after click at 227,490">

19. 👁 watched, 2.1 s after click at 227,490<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 2.1 s after click at 227,490">

20. 👁 watched, 2.5 s after click at 227,490<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 2.5 s after click at 227,490">

21. 👁 watched, 2.9 s after click at 227,490<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 2.9 s after click at 227,490">

22. 👁 watched, 3.3 s after click at 227,490<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 3.3 s after click at 227,490">

23. 👁 watched, 3.7 s after click at 227,490<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 3.7 s after click at 227,490">

24. 👁 watched, 4.1 s after click at 227,490<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 4.1 s after click at 227,490">

25. 👁 watched, 4.5 s after click at 227,490<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 4.5 s after click at 227,490">

26. 👁 watched, click at 840,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 840,712">

27. 👁 watched, 0.5 s after click at 840,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.5 s after click at 840,712">

28. 👁 watched, 0.9 s after click at 840,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 0.9 s after click at 840,712">

29. 👁 watched, click at 350,250<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, click at 350,250">

30. 👁 watched, 0.5 s after click at 350,250<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 0.5 s after click at 350,250">

31. 👁 watched, 0.9 s after click at 350,250<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 0.9 s after click at 350,250">

32. 👁 watched, click at 350,250<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, click at 350,250">

33. 👁 watched, 0.5 s after click at 350,250<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 0.5 s after click at 350,250">

34. 👁 watched, 0.9 s after click at 350,250<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 0.9 s after click at 350,250">

35. 👁 watched, click at 227,490<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, click at 227,490">

36. 👁 watched, 0.4 s after click at 227,490<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 0.4 s after click at 227,490">

37. 👁 watched, 0.7 s after click at 227,490<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 0.7 s after click at 227,490">

38. 👁 watched, 1 s after click at 227,490<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 1 s after click at 227,490">

39. after: click at 227,490<br>
   <img src="step-39.png" width="512" alt="step 39: after: click at 227,490">

40. 👁 watched, 0.4 s after click at 950,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 0.4 s after click at 950,712">

41. 👁 watched, 0.7 s after click at 950,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 0.7 s after click at 950,712">

42. 👁 watched, click at 950,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, click at 950,712">

43. 👁 watched, 0.4 s after click at 950,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 0.4 s after click at 950,712">

44. 👁 watched, 0.7 s after click at 950,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 0.7 s after click at 950,712">

45. 👁 watched, double-click at 950,712<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, double-click at 950,712">

46. 👁 watched, 0.4 s after double-click at 950,712<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 0.4 s after double-click at 950,712">

47. 👁 watched, 0.7 s after double-click at 950,712<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 0.7 s after double-click at 950,712">

48. 👁 watched, double-click at 950,712<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, double-click at 950,712">

49. 👁 watched, 0.4 s after double-click at 950,712<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 0.4 s after double-click at 950,712">

50. 👁 watched, 0.7 s after double-click at 950,712<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 0.7 s after double-click at 950,712">

51. 👁 watched, click at 227,490<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, click at 227,490">

52. 👁 watched, 0.4 s after click at 227,490<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 0.4 s after click at 227,490">

53. 👁 watched, 0.7 s after click at 227,490<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 0.7 s after click at 227,490">

54. 👁 watched, click at 950,712<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, click at 950,712">

55. 👁 watched, 0.4 s after click at 950,712<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 0.4 s after click at 950,712">

56. 👁 watched, 0.7 s after click at 950,712<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 0.7 s after click at 950,712">

57. after: click at 950,712<br>
   <img src="step-57.png" width="512" alt="step 57: after: click at 950,712">

58. 👁 watched, 0.5 s after click at 350,250<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 0.5 s after click at 350,250">

59. 👁 watched, click at 350,250<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, click at 350,250">

60. 👁 watched, 0.5 s after click at 350,250<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 0.5 s after click at 350,250">

61. 👁 watched, click at 350,250<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, click at 350,250">

62. 👁 watched, 0.5 s after click at 350,250<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 0.5 s after click at 350,250">

63. 👁 watched, click at 227,490<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, click at 227,490">

64. 👁 watched, 0.5 s after click at 227,490<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, 0.5 s after click at 227,490">

65. 👁 watched, 0.9 s after click at 227,490<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 0.9 s after click at 227,490">

66. 👁 watched, 1.3 s after click at 227,490<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, 1.3 s after click at 227,490">

67. 👁 watched, 1.7 s after click at 227,490<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, 1.7 s after click at 227,490">

68. 👁 watched, 2.1 s after click at 227,490<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, 2.1 s after click at 227,490">

69. 👁 watched, 2.5 s after click at 227,490<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, 2.5 s after click at 227,490">

70. 👁 watched, 2.9 s after click at 227,490<br>
   <img src="step-70.png" width="512" alt="step 70: 👁 watched, 2.9 s after click at 227,490">

71. 👁 watched, 3.3 s after click at 227,490<br>
   <img src="step-71.png" width="512" alt="step 71: 👁 watched, 3.3 s after click at 227,490">

72. 👁 watched, 3.7 s after click at 227,490<br>
   <img src="step-72.png" width="512" alt="step 72: 👁 watched, 3.7 s after click at 227,490">

73. 👁 watched, double-click at 950,712<br>
   <img src="step-73.png" width="512" alt="step 73: 👁 watched, double-click at 950,712">

74. 👁 watched, 0.5 s after double-click at 950,712<br>
   <img src="step-74.png" width="512" alt="step 74: 👁 watched, 0.5 s after double-click at 950,712">

75. 👁 watched, 0.9 s after double-click at 950,712<br>
   <img src="step-75.png" width="512" alt="step 75: 👁 watched, 0.9 s after double-click at 950,712">

76. 👁 watched, double-click at 950,712<br>
   <img src="step-76.png" width="512" alt="step 76: 👁 watched, double-click at 950,712">

77. 👁 watched, 0.5 s after double-click at 950,712<br>
   <img src="step-77.png" width="512" alt="step 77: 👁 watched, 0.5 s after double-click at 950,712">

78. 👁 watched, 0.9 s after double-click at 950,712<br>
   <img src="step-78.png" width="512" alt="step 78: 👁 watched, 0.9 s after double-click at 950,712">

79. 👁 watched, double-click at 950,712<br>
   <img src="step-79.png" width="512" alt="step 79: 👁 watched, double-click at 950,712">

80. 👁 watched, 0.5 s after double-click at 950,712<br>
   <img src="step-80.png" width="512" alt="step 80: 👁 watched, 0.5 s after double-click at 950,712">

81. 👁 watched, 0.9 s after double-click at 950,712<br>
   <img src="step-81.png" width="512" alt="step 81: 👁 watched, 0.9 s after double-click at 950,712">

82. 👁 watched, 1.3 s after double-click at 950,712<br>
   <img src="step-82.png" width="512" alt="step 82: 👁 watched, 1.3 s after double-click at 950,712">

**The screen it ended on**, after: click at 350,250

<img src="final.png" width="512" alt="a second tap within two seconds changes nothing on the watch: the final screen">
