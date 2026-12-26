# WatchSleep · a second tap within two seconds changes nothing on the watch

✅ **Holds.** Tapping Woke up within two seconds of the start turned the sleep edge button to "Already" over "asleep", which the screen reader panel read as "Already asleep", while the title stayed "Asleep &lt;1m". After about two seconds of app clock (stepped 0.3 s at a time) the button reads "Woke up" again, spoken "Woke up, end sleep · Asleep since 12:30 AM", and the title still reads "Asleep &lt;1m", so the sleep kept running.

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

- a sleep started on the watch at 12:30 AM, its Logged closed with a tap on the background, with the app's clock stepped 0.3 s at a time
- earlier sleeps from setting up were cancelled or undone, so none of them is left

**Steps** (85)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 840,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 840,712">

3. after: wait 0.5 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 0.5 s">

4. after: wait 0.5 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 0.5 s">

5. 👁 watched, 0.6 s after click at 60,300<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 60,300">

6. 👁 watched, 1.1 s after click at 60,300<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 60,300">

7. 👁 watched, 1.6 s after click at 60,300<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.6 s after click at 60,300">

8. 👁 watched, click at 18,323<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 18,323">

9. after: click at 60,300<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 60,300">

10. 👁 watched, 0.5 s after click at 227,490<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.5 s after click at 227,490">

11. 👁 watched, 0.9 s after click at 227,490<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.9 s after click at 227,490">

12. 👁 watched, 1.3 s after click at 227,490<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.3 s after click at 227,490">

13. 👁 watched, 1.7 s after click at 227,490<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.7 s after click at 227,490">

14. 👁 watched, 2.1 s after click at 227,490<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.1 s after click at 227,490">

15. 👁 watched, 2.5 s after click at 227,490<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.5 s after click at 227,490">

16. 👁 watched, 2.9 s after click at 227,490<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.9 s after click at 227,490">

17. 👁 watched, 3.3 s after click at 227,490<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 3.3 s after click at 227,490">

18. 👁 watched, 3.7 s after click at 227,490<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 3.7 s after click at 227,490">

19. 👁 watched, click at 950,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 950,712">

20. 👁 watched, 0.5 s after click at 950,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 0.5 s after click at 950,712">

21. 👁 watched, 0.9 s after click at 950,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.9 s after click at 950,712">

22. 👁 watched, 1.3 s after click at 950,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.3 s after click at 950,712">

23. 👁 watched, click at 18,323<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 18,323">

24. after: click at 227,490<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 227,490">

25. 👁 watched, 0.3 s after click at 18,323<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 0.3 s after click at 18,323">

26. 👁 watched, 0.5 s after click at 18,323<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 0.5 s after click at 18,323">

27. 👁 watched, 0.7 s after click at 18,323<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.7 s after click at 18,323">

28. after: click at 18,323<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 18,323">

29. 👁 watched, 0.5 s after click at 227,480<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 0.5 s after click at 227,480">

30. 👁 watched, 0.9 s after click at 227,480<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 0.9 s after click at 227,480">

31. 👁 watched, 1.3 s after click at 227,480<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.3 s after click at 227,480">

32. 👁 watched, 1.7 s after click at 227,480<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.7 s after click at 227,480">

33. 👁 watched, 2.1 s after click at 227,480<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 2.1 s after click at 227,480">

34. 👁 watched, 2.5 s after click at 227,480<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 2.5 s after click at 227,480">

35. 👁 watched, 2.9 s after click at 227,480<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 2.9 s after click at 227,480">

36. 👁 watched, 3.3 s after click at 227,480<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 3.3 s after click at 227,480">

37. 👁 watched, 3.7 s after click at 227,480<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 3.7 s after click at 227,480">

38. 👁 watched, click at 950,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, click at 950,712">

39. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 0.6 s after click at 950,712">

40. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 1.1 s after click at 950,712">

41. 👁 watched, click at 18,323<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, click at 18,323">

42. 👁 watched, 0.6 s after click at 18,323<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 0.6 s after click at 18,323">

43. 👁 watched, 1.1 s after click at 18,323<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 1.1 s after click at 18,323">

44. 👁 watched, click at 950,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, click at 950,712">

45. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 0.6 s after click at 950,712">

46. 👁 watched, click at 227,480<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, click at 227,480">

47. 👁 watched, 0.6 s after click at 227,480<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 0.6 s after click at 227,480">

48. 👁 watched, 1.1 s after click at 227,480<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 1.1 s after click at 227,480">

49. 👁 watched, click at 18,323<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, click at 18,323">

50. 👁 watched, 0.6 s after click at 18,323<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 0.6 s after click at 18,323">

51. 👁 watched, click at 840,712<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, click at 840,712">

52. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 0.6 s after click at 840,712">

53. 👁 watched, click at 227,508<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, click at 227,508">

54. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 0.6 s after click at 227,508">

55. 👁 watched, click at 950,712<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, click at 950,712">

56. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 0.6 s after click at 950,712">

57. 👁 watched, click at 227,480<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, click at 227,480">

58. 👁 watched, 0.6 s after click at 227,480<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 0.6 s after click at 227,480">

59. 👁 watched, click at 950,712<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, click at 950,712">

60. 👁 watched, 0.4 s after click at 950,712<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 0.4 s after click at 950,712">

61. 👁 watched, 0.7 s after click at 950,712<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 0.7 s after click at 950,712">

62. after: click at 227,480<br>
   <img src="step-62.png" width="512" alt="step 62: after: click at 227,480">

63. 👁 watched, 0.4 s after click at 18,323<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, 0.4 s after click at 18,323">

64. 👁 watched, 0.7 s after click at 18,323<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, 0.7 s after click at 18,323">

65. after: click at 18,323<br>
   <img src="step-65.png" width="512" alt="step 65: after: click at 18,323">

66. 👁 watched, 0.4 s after click at 18,323<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, 0.4 s after click at 18,323">

67. 👁 watched, click at 18,323<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, click at 18,323">

68. 👁 watched, 0.4 s after click at 18,323<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, 0.4 s after click at 18,323">

69. 👁 watched, click at 227,480<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, click at 227,480">

70. 👁 watched, 0.4 s after click at 227,480<br>
   <img src="step-70.png" width="512" alt="step 70: 👁 watched, 0.4 s after click at 227,480">

71. 👁 watched, 0.7 s after click at 227,480<br>
   <img src="step-71.png" width="512" alt="step 71: 👁 watched, 0.7 s after click at 227,480">

72. 👁 watched, 1 s after click at 227,480<br>
   <img src="step-72.png" width="512" alt="step 72: 👁 watched, 1 s after click at 227,480">

73. after: click at 18,323<br>
   <img src="step-73.png" width="512" alt="step 73: after: click at 18,323">

74. 👁 watched, 0.4 s after click at 950,712<br>
   <img src="step-74.png" width="512" alt="step 74: 👁 watched, 0.4 s after click at 950,712">

75. 👁 watched, click at 950,712<br>
   <img src="step-75.png" width="512" alt="step 75: 👁 watched, click at 950,712">

76. 👁 watched, 0.4 s after click at 950,712<br>
   <img src="step-76.png" width="512" alt="step 76: 👁 watched, 0.4 s after click at 950,712">

77. 👁 watched, click at 950,712<br>
   <img src="step-77.png" width="512" alt="step 77: 👁 watched, click at 950,712">

78. 👁 watched, 0.4 s after click at 950,712<br>
   <img src="step-78.png" width="512" alt="step 78: 👁 watched, 0.4 s after click at 950,712">

79. 👁 watched, click at 950,712<br>
   <img src="step-79.png" width="512" alt="step 79: 👁 watched, click at 950,712">

80. 👁 watched, 0.5 s after click at 950,712<br>
   <img src="step-80.png" width="512" alt="step 80: 👁 watched, 0.5 s after click at 950,712">

81. 👁 watched, click at 950,712<br>
   <img src="step-81.png" width="512" alt="step 81: 👁 watched, click at 950,712">

82. 👁 watched, 0.5 s after click at 950,712<br>
   <img src="step-82.png" width="512" alt="step 82: 👁 watched, 0.5 s after click at 950,712">

83. 👁 watched, click at 950,712<br>
   <img src="step-83.png" width="512" alt="step 83: 👁 watched, click at 950,712">

84. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-84.png" width="512" alt="step 84: 👁 watched, 0.6 s after click at 950,712">

85. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-85.png" width="512" alt="step 85: 👁 watched, 1.1 s after click at 950,712">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="a second tap within two seconds changes nothing on the watch: the final screen">
