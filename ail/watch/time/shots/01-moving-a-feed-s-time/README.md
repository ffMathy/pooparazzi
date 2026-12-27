# WatchTime · moving a feed's time

✅ **Holds.** Tapping the time on Logged ("Food at 11:44 PM") opened Time, reading "Feed" over "11:44 PM" with −5m, +5m and Done. +5m is read as "button, disabled", and tapping it earlier moved nothing. Half-second block: a double-click on a point shared by Logged's time and Time's −5m, with the clock at 0.3 s a step, opened Time still at 11:44 PM, so the second tap was ignored. The same double-click at 0.85 s a step, past the half second, gave "Feed · −5m", so the second tap does reach −5m once the block is over. Done was not itself tapped within the half second.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: moving a feed's time
Given Logged for a food feed logged just now, after its first second
When the parent taps its time
Then Time reads "Feed" over the feed's time, with −5m, +5m and Done
And +5m can't be tapped, as the time is now, and for half a second nothing can be tapped
```

**Test data**

- a food feed logged on the watch at 11:44 PM, with the phone out of reach
- an earlier food feed logged at 11:44 PM on a first try, whose Logged closed before its time was tapped
- the test clock set to 0.3 s a step, to tap within Time's first half second

**Steps** (106)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,271<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,271">

3. 👁 watched, 0.5 s after click at 200,484<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.5 s after click at 200,484">

4. 👁 watched, 0.9 s after click at 200,484<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.9 s after click at 200,484">

5. 👁 watched, 1.3 s after click at 200,484<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.3 s after click at 200,484">

6. after: click at 200,484<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 200,484">

7. after: click at 840,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 840,712">

8. after: wait 1 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 1 s">

9. after: wait 0.3 s<br>
   <img src="step-09.png" width="512" alt="step 9: after: wait 0.3 s">

10. 👁 watched, 0.3 s after click at 227,357<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.3 s after click at 227,357">

11. 👁 watched, 0.5 s after click at 227,357<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.5 s after click at 227,357">

12. 👁 watched, 0.7 s after click at 227,357<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.7 s after click at 227,357">

13. 👁 watched, 0.9 s after click at 227,357<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.9 s after click at 227,357">

14. 👁 watched, 1.1 s after click at 227,357<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 227,357">

15. 👁 watched, 1.3 s after click at 227,357<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.3 s after click at 227,357">

16. 👁 watched, click at 227,357<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 227,357">

17. 👁 watched, 0.3 s after click at 227,357<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.3 s after click at 227,357">

18. 👁 watched, 0.5 s after click at 227,357<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.5 s after click at 227,357">

19. 👁 watched, 0.7 s after click at 227,357<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.7 s after click at 227,357">

20. 👁 watched, 0.9 s after click at 227,357<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 0.9 s after click at 227,357">

21. 👁 watched, 1.1 s after click at 227,357<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.1 s after click at 227,357">

22. 👁 watched, 1.3 s after click at 227,357<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.3 s after click at 227,357">

23. 👁 watched, click at 155,324<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 155,324">

24. 👁 watched, 0.3 s after click at 155,324<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.3 s after click at 155,324">

25. 👁 watched, 0.5 s after click at 155,324<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 0.5 s after click at 155,324">

26. 👁 watched, 0.7 s after click at 155,324<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 0.7 s after click at 155,324">

27. 👁 watched, 0.9 s after click at 155,324<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.9 s after click at 155,324">

28. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.1 s after click at 155,324">

29. 👁 watched, 1.3 s after click at 155,324<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.3 s after click at 155,324">

30. 👁 watched, 1.5 s after click at 155,324<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.5 s after click at 155,324">

31. after: click at 227,357<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 227,357">

32. 👁 watched, 0.3 s after click at 75,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 0.3 s after click at 75,712">

33. 👁 watched, 0.5 s after click at 75,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 0.5 s after click at 75,712">

34. 👁 watched, 0.7 s after click at 75,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 0.7 s after click at 75,712">

35. 👁 watched, 0.9 s after click at 75,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 0.9 s after click at 75,712">

36. 👁 watched, 1.1 s after click at 75,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.1 s after click at 75,712">

37. 👁 watched, 1.3 s after click at 75,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 1.3 s after click at 75,712">

38. 👁 watched, click at 227,357<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, click at 227,357">

39. 👁 watched, 0.3 s after click at 227,357<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 0.3 s after click at 227,357">

40. 👁 watched, 0.5 s after click at 227,357<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 0.5 s after click at 227,357">

41. 👁 watched, 0.7 s after click at 227,357<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 0.7 s after click at 227,357">

42. 👁 watched, 0.9 s after click at 227,357<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 0.9 s after click at 227,357">

43. 👁 watched, 1.1 s after click at 227,357<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 1.1 s after click at 227,357">

44. 👁 watched, 1.3 s after click at 227,357<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 1.3 s after click at 227,357">

45. 👁 watched, click at 227,357<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, click at 227,357">

46. 👁 watched, 0.3 s after click at 227,357<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 0.3 s after click at 227,357">

47. 👁 watched, 0.5 s after click at 227,357<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 0.5 s after click at 227,357">

48. 👁 watched, 0.7 s after click at 227,357<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 0.7 s after click at 227,357">

49. 👁 watched, 0.9 s after click at 227,357<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 0.9 s after click at 227,357">

50. 👁 watched, 1.1 s after click at 227,357<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 1.1 s after click at 227,357">

51. 👁 watched, 1.3 s after click at 227,357<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 1.3 s after click at 227,357">

52. 👁 watched, click at 299,324<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, click at 299,324">

53. 👁 watched, 0.3 s after click at 299,324<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 0.3 s after click at 299,324">

54. 👁 watched, 0.5 s after click at 299,324<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 0.5 s after click at 299,324">

55. 👁 watched, 0.7 s after click at 299,324<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 0.7 s after click at 299,324">

56. 👁 watched, 0.9 s after click at 299,324<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 0.9 s after click at 299,324">

57. 👁 watched, 1.1 s after click at 299,324<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 1.1 s after click at 299,324">

58. 👁 watched, 1.3 s after click at 299,324<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 1.3 s after click at 299,324">

59. 👁 watched, wait 0.3 s<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, wait 0.3 s">

60. after: click at 75,712<br>
   <img src="step-60.png" width="512" alt="step 60: after: click at 75,712">

61. 👁 watched, 0.3 s after wait 0.3 s<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 0.3 s after wait 0.3 s">

62. 👁 watched, 0.5 s after wait 0.3 s<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 0.5 s after wait 0.3 s">

63. 👁 watched, 0.7 s after wait 0.3 s<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, 0.7 s after wait 0.3 s">

64. 👁 watched, 0.9 s after wait 0.3 s<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, 0.9 s after wait 0.3 s">

65. 👁 watched, 1.1 s after wait 0.3 s<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 1.1 s after wait 0.3 s">

66. 👁 watched, 1.3 s after wait 0.3 s<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, 1.3 s after wait 0.3 s">

67. 👁 watched, click at 950,712<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, click at 950,712">

68. 👁 watched, 0.3 s after click at 950,712<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, 0.3 s after click at 950,712">

69. 👁 watched, 0.5 s after click at 950,712<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, 0.5 s after click at 950,712">

70. 👁 watched, 0.7 s after click at 950,712<br>
   <img src="step-70.png" width="512" alt="step 70: 👁 watched, 0.7 s after click at 950,712">

71. 👁 watched, 0.9 s after click at 950,712<br>
   <img src="step-71.png" width="512" alt="step 71: 👁 watched, 0.9 s after click at 950,712">

72. 👁 watched, double-click at 155,343<br>
   <img src="step-72.png" width="512" alt="step 72: 👁 watched, double-click at 155,343">

73. 👁 watched, 0.3 s after double-click at 155,343<br>
   <img src="step-73.png" width="512" alt="step 73: 👁 watched, 0.3 s after double-click at 155,343">

74. 👁 watched, 0.5 s after double-click at 155,343<br>
   <img src="step-74.png" width="512" alt="step 74: 👁 watched, 0.5 s after double-click at 155,343">

75. 👁 watched, 0.7 s after double-click at 155,343<br>
   <img src="step-75.png" width="512" alt="step 75: 👁 watched, 0.7 s after double-click at 155,343">

76. 👁 watched, 0.9 s after double-click at 155,343<br>
   <img src="step-76.png" width="512" alt="step 76: 👁 watched, 0.9 s after double-click at 155,343">

77. 👁 watched, 1.1 s after double-click at 155,343<br>
   <img src="step-77.png" width="512" alt="step 77: 👁 watched, 1.1 s after double-click at 155,343">

78. 👁 watched, 1.3 s after double-click at 155,343<br>
   <img src="step-78.png" width="512" alt="step 78: 👁 watched, 1.3 s after double-click at 155,343">

79. 👁 watched, 1.5 s after double-click at 155,343<br>
   <img src="step-79.png" width="512" alt="step 79: 👁 watched, 1.5 s after double-click at 155,343">

80. after: wait 0.3 s<br>
   <img src="step-80.png" width="512" alt="step 80: after: wait 0.3 s">

81. 👁 watched, 0.3 s after click at 840,712<br>
   <img src="step-81.png" width="512" alt="step 81: 👁 watched, 0.3 s after click at 840,712">

82. 👁 watched, 0.5 s after click at 840,712<br>
   <img src="step-82.png" width="512" alt="step 82: 👁 watched, 0.5 s after click at 840,712">

83. 👁 watched, 0.7 s after click at 840,712<br>
   <img src="step-83.png" width="512" alt="step 83: 👁 watched, 0.7 s after click at 840,712">

84. 👁 watched, 0.9 s after click at 840,712<br>
   <img src="step-84.png" width="512" alt="step 84: 👁 watched, 0.9 s after click at 840,712">

85. 👁 watched, click at 75,712<br>
   <img src="step-85.png" width="512" alt="step 85: 👁 watched, click at 75,712">

86. 👁 watched, 0.3 s after click at 75,712<br>
   <img src="step-86.png" width="512" alt="step 86: 👁 watched, 0.3 s after click at 75,712">

87. 👁 watched, 0.5 s after click at 75,712<br>
   <img src="step-87.png" width="512" alt="step 87: 👁 watched, 0.5 s after click at 75,712">

88. 👁 watched, 0.7 s after click at 75,712<br>
   <img src="step-88.png" width="512" alt="step 88: 👁 watched, 0.7 s after click at 75,712">

89. 👁 watched, 0.9 s after click at 75,712<br>
   <img src="step-89.png" width="512" alt="step 89: 👁 watched, 0.9 s after click at 75,712">

90. 👁 watched, click at 950,712<br>
   <img src="step-90.png" width="512" alt="step 90: 👁 watched, click at 950,712">

91. 👁 watched, 0.3 s after click at 950,712<br>
   <img src="step-91.png" width="512" alt="step 91: 👁 watched, 0.3 s after click at 950,712">

92. 👁 watched, 0.5 s after click at 950,712<br>
   <img src="step-92.png" width="512" alt="step 92: 👁 watched, 0.5 s after click at 950,712">

93. 👁 watched, 0.7 s after click at 950,712<br>
   <img src="step-93.png" width="512" alt="step 93: 👁 watched, 0.7 s after click at 950,712">

94. after: click at 840,712<br>
   <img src="step-94.png" width="512" alt="step 94: after: click at 840,712">

95. 👁 watched, 0.3 s after click at 950,712<br>
   <img src="step-95.png" width="512" alt="step 95: 👁 watched, 0.3 s after click at 950,712">

96. 👁 watched, 0.5 s after click at 950,712<br>
   <img src="step-96.png" width="512" alt="step 96: 👁 watched, 0.5 s after click at 950,712">

97. 👁 watched, 0.7 s after click at 950,712<br>
   <img src="step-97.png" width="512" alt="step 97: 👁 watched, 0.7 s after click at 950,712">

98. after: click at 950,712<br>
   <img src="step-98.png" width="512" alt="step 98: after: click at 950,712">

99. 👁 watched, 0.3 s after click at 950,712<br>
   <img src="step-99.png" width="512" alt="step 99: 👁 watched, 0.3 s after click at 950,712">

100. 👁 watched, 0.5 s after click at 950,712<br>
   <img src="step-100.png" width="512" alt="step 100: 👁 watched, 0.5 s after click at 950,712">

101. 👁 watched, double-click at 155,343<br>
   <img src="step-101.png" width="512" alt="step 101: 👁 watched, double-click at 155,343">

102. 👁 watched, 0.3 s after double-click at 155,343<br>
   <img src="step-102.png" width="512" alt="step 102: 👁 watched, 0.3 s after double-click at 155,343">

103. 👁 watched, 0.5 s after double-click at 155,343<br>
   <img src="step-103.png" width="512" alt="step 103: 👁 watched, 0.5 s after double-click at 155,343">

104. 👁 watched, 0.7 s after double-click at 155,343<br>
   <img src="step-104.png" width="512" alt="step 104: 👁 watched, 0.7 s after double-click at 155,343">

105. 👁 watched, 0.9 s after double-click at 155,343<br>
   <img src="step-105.png" width="512" alt="step 105: 👁 watched, 0.9 s after double-click at 155,343">

106. 👁 watched, 1.1 s after double-click at 155,343<br>
   <img src="step-106.png" width="512" alt="step 106: 👁 watched, 1.1 s after double-click at 155,343">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="moving a feed's time: the final screen">
