# WatchSleep · a second tap within two seconds changes nothing on the watch

✅ **Holds.** Tapping Woke up right after closing Logged changed the sleep edge button to "Already" over "asleep", spoken "Already asleep", while the title stayed "Asleep &lt;1m". About two seconds later on the stepped clock (0.3 s a step) the button reads "Woke up" again, and the sleep is still running: "Asleep &lt;1m", "Asleep since 10:12 PM".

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

- a sleep started on the watch at 10:12 PM, its Logged closed with a tap on the background
- earlier sleeps on the watch, ended within a minute and so cancelled, while getting the timing right
- the clock set to 0.3 s a step, so the second tap landed within two seconds of the start

**Steps** (86)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 840,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 840,712">

3. after: click at 227,490<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,490">

4. 👁 watched, 0.6 s after wait 1 s<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.6 s after wait 1 s">

5. 👁 watched, 1.1 s after wait 1 s<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after wait 1 s">

6. 👁 watched, 1.6 s after wait 1 s<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.6 s after wait 1 s">

7. 👁 watched, 2.1 s after wait 1 s<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after wait 1 s">

8. 👁 watched, 2.6 s after wait 1 s<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.6 s after wait 1 s">

9. 👁 watched, click at 950,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 950,712">

10. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 950,712">

11. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 950,712">

12. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.6 s after click at 950,712">

13. 👁 watched, click at 50,400<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 50,400">

14. 👁 watched, 0.6 s after click at 50,400<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after click at 50,400">

15. 👁 watched, 1.1 s after click at 50,400<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 50,400">

16. 👁 watched, wait 0.3 s<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, wait 0.3 s">

17. after: wait 1 s<br>
   <img src="step-17.png" width="512" alt="step 17: after: wait 1 s">

18. 👁 watched, 0.3 s after click at 50,460<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.3 s after click at 50,460">

19. 👁 watched, 0.5 s after click at 50,460<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.5 s after click at 50,460">

20. 👁 watched, 0.7 s after click at 50,460<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 0.7 s after click at 50,460">

21. after: click at 50,460<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 50,460">

22. 👁 watched, 0.3 s after click at 50,460<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.3 s after click at 50,460">

23. 👁 watched, 0.5 s after click at 50,460<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 0.5 s after click at 50,460">

24. 👁 watched, 0.7 s after click at 50,460<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.7 s after click at 50,460">

25. after: click at 50,460<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 50,460">

26. 👁 watched, 0.4 s after click at 227,490<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 0.4 s after click at 227,490">

27. 👁 watched, 0.7 s after click at 227,490<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.7 s after click at 227,490">

28. 👁 watched, click at 840,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, click at 840,712">

29. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 0.6 s after click at 840,712">

30. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.1 s after click at 840,712">

31. 👁 watched, click at 950,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, click at 950,712">

32. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 0.6 s after click at 950,712">

33. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.1 s after click at 950,712">

34. 👁 watched, click at 50,400<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, click at 50,400">

35. 👁 watched, 0.6 s after click at 50,400<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 0.6 s after click at 50,400">

36. 👁 watched, 1.1 s after click at 50,400<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.1 s after click at 50,400">

37. 👁 watched, click at 950,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, click at 950,712">

38. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 0.6 s after click at 950,712">

39. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 1.1 s after click at 950,712">

40. 👁 watched, click at 227,494<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, click at 227,494">

41. 👁 watched, 0.6 s after click at 227,494<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 0.6 s after click at 227,494">

42. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 1.1 s after click at 227,494">

43. 👁 watched, click at 950,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, click at 950,712">

44. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 0.6 s after click at 950,712">

45. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 1.1 s after click at 950,712">

46. 👁 watched, click at 950,712<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, click at 950,712">

47. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 0.6 s after click at 950,712">

48. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 1.1 s after click at 950,712">

49. 👁 watched, click at 950,712<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, click at 950,712">

50. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 0.6 s after click at 950,712">

51. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 1.1 s after click at 950,712">

52. 👁 watched, click at 950,712<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, click at 950,712">

53. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 0.6 s after click at 950,712">

54. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 1.1 s after click at 950,712">

55. 👁 watched, click at 950,712<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, click at 950,712">

56. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 0.6 s after click at 950,712">

57. 👁 watched, click at 950,712<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, click at 950,712">

58. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 0.6 s after click at 950,712">

59. 👁 watched, click at 227,494<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, click at 227,494">

60. 👁 watched, 0.6 s after click at 227,494<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 0.6 s after click at 227,494">

61. 👁 watched, click at 50,460<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, click at 50,460">

62. 👁 watched, 0.4 s after click at 50,460<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 0.4 s after click at 50,460">

63. 👁 watched, 0.7 s after click at 50,460<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, 0.7 s after click at 50,460">

64. after: click at 227,490<br>
   <img src="step-64.png" width="512" alt="step 64: after: click at 227,490">

65. 👁 watched, 0.4 s after click at 50,460<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 0.4 s after click at 50,460">

66. 👁 watched, 0.7 s after click at 50,460<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, 0.7 s after click at 50,460">

67. after: click at 50,460<br>
   <img src="step-67.png" width="512" alt="step 67: after: click at 50,460">

68. 👁 watched, 0.4 s after click at 50,460<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, 0.4 s after click at 50,460">

69. 👁 watched, click at 50,460<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, click at 50,460">

70. 👁 watched, 0.5 s after click at 50,460<br>
   <img src="step-70.png" width="512" alt="step 70: 👁 watched, 0.5 s after click at 50,460">

71. 👁 watched, click at 227,490<br>
   <img src="step-71.png" width="512" alt="step 71: 👁 watched, click at 227,490">

72. 👁 watched, 0.5 s after click at 227,490<br>
   <img src="step-72.png" width="512" alt="step 72: 👁 watched, 0.5 s after click at 227,490">

73. 👁 watched, 0.9 s after click at 227,490<br>
   <img src="step-73.png" width="512" alt="step 73: 👁 watched, 0.9 s after click at 227,490">

74. after: click at 50,460<br>
   <img src="step-74.png" width="512" alt="step 74: after: click at 50,460">

75. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-75.png" width="512" alt="step 75: 👁 watched, 0.6 s after click at 950,712">

76. 👁 watched, click at 950,712<br>
   <img src="step-76.png" width="512" alt="step 76: 👁 watched, click at 950,712">

77. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-77.png" width="512" alt="step 77: 👁 watched, 0.6 s after click at 950,712">

78. 👁 watched, click at 950,712<br>
   <img src="step-78.png" width="512" alt="step 78: 👁 watched, click at 950,712">

79. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-79.png" width="512" alt="step 79: 👁 watched, 0.6 s after click at 950,712">

80. 👁 watched, click at 950,712<br>
   <img src="step-80.png" width="512" alt="step 80: 👁 watched, click at 950,712">

81. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-81.png" width="512" alt="step 81: 👁 watched, 0.6 s after click at 950,712">

82. 👁 watched, click at 950,712<br>
   <img src="step-82.png" width="512" alt="step 82: 👁 watched, click at 950,712">

83. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-83.png" width="512" alt="step 83: 👁 watched, 0.6 s after click at 950,712">

84. 👁 watched, click at 950,712<br>
   <img src="step-84.png" width="512" alt="step 84: 👁 watched, click at 950,712">

85. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-85.png" width="512" alt="step 85: 👁 watched, 0.6 s after click at 950,712">

86. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-86.png" width="512" alt="step 86: 👁 watched, 1.1 s after click at 950,712">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="a second tap within two seconds changes nothing on the watch: the final screen">
