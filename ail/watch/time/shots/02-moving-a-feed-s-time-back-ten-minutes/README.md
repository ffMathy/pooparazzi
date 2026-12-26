# WatchTime · moving a feed's time back ten minutes

✅ **Holds.** After tapping −5m twice, Time read "Feed · −10m" over 5:53 AM, spoken "Feed, 5:53 AM, 10 minutes earlier". After Done, Logged was back reading "Food at 5:53 AM". Once Logged closed, at 6:03, Main's Feed row reads "10m", spoken "Last feed, food, 10 minutes ago, at 5:53 AM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: moving a feed's time back ten minutes
Given Time for a food feed logged just now
When the parent taps −5m twice and Done
Then Time read "Feed · −10m" over the time 10 minutes ago, spoken "Feed," that time ", 10 minutes earlier"
And Logged is back reading "Food at" the time 10 minutes ago
And once Logged has closed, the Feed row reads the clock minutes since the moved time ("10m" right then, "11m" once the minute turns)
```

**Test data**

- a freshly installed phone and watch (New: US) with no earlier logs
- one food feed logged on the watch at 6:03 AM, moved back to 5:53 AM

**Steps** (107)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 76,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 76,712">

3. 👁 watched, 0.6 s after wait 0.3 s<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after wait 0.3 s">

4. 👁 watched, 1.1 s after wait 0.3 s<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after wait 0.3 s">

5. 👁 watched, 1.6 s after wait 0.3 s<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.6 s after wait 0.3 s">

6. 👁 watched, click at 952,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 952,712">

7. 👁 watched, 0.5 s after click at 952,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.5 s after click at 952,712">

8. 👁 watched, 0.9 s after click at 952,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.9 s after click at 952,712">

9. 👁 watched, click at 952,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 952,712">

10. 👁 watched, 0.4 s after click at 952,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.4 s after click at 952,712">

11. 👁 watched, 0.7 s after click at 952,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.7 s after click at 952,712">

12. 👁 watched, click at 227,382<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 227,382">

13. 👁 watched, 0.3 s after click at 227,382<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.3 s after click at 227,382">

14. 👁 watched, 0.6 s after click at 227,382<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after click at 227,382">

15. 👁 watched, click at 952,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 952,712">

16. 👁 watched, 0.3 s after click at 952,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.3 s after click at 952,712">

17. 👁 watched, 0.7 s after click at 952,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.7 s after click at 952,712">

18. 👁 watched, click at 155,324<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 155,324">

19. 👁 watched, 0.4 s after click at 155,324<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.4 s after click at 155,324">

20. 👁 watched, 0.7 s after click at 155,324<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 0.7 s after click at 155,324">

21. 👁 watched, 1 s after click at 155,324<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1 s after click at 155,324">

22. after: wait 0.3 s<br>
   <img src="step-22.png" width="512" alt="step 22: after: wait 0.3 s">

23. 👁 watched, 0.3 s after click at 155,324<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 0.3 s after click at 155,324">

24. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.6 s after click at 155,324">

25. 👁 watched, 1 s after click at 155,324<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1 s after click at 155,324">

26. after: click at 155,324<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 155,324">

27. 👁 watched, 0.4 s after click at 227,508<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.4 s after click at 227,508">

28. 👁 watched, 0.7 s after click at 227,508<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 0.7 s after click at 227,508">

29. 👁 watched, click at 840,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, click at 840,712">

30. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 0.6 s after click at 840,712">

31. 👁 watched, 1 s after click at 840,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1 s after click at 840,712">

32. 👁 watched, 1.6 s after click at 840,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.6 s after click at 840,712">

33. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 2.1 s after click at 840,712">

34. 👁 watched, 2.6 s after click at 840,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 2.6 s after click at 840,712">

35. 👁 watched, click at 494,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, click at 494,712">

36. after: click at 227,508<br>
   <img src="step-36.png" width="512" alt="step 36: after: click at 227,508">

37. 👁 watched, 0.6 s after click at 204,26<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 0.6 s after click at 204,26">

38. 👁 watched, 1.1 s after click at 204,26<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 1.1 s after click at 204,26">

39. 👁 watched, 1.6 s after click at 204,26<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 1.6 s after click at 204,26">

40. 👁 watched, click at 359,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, click at 359,712">

41. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 3.1 s after click at 359,712">

42. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 6.1 s after click at 359,712">

43. 👁 watched, click at 912,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, click at 912,712">

44. 👁 watched, 1.1 s after click at 912,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 1.1 s after click at 912,712">

45. 👁 watched, 2.1 s after click at 912,712<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 2.1 s after click at 912,712">

46. 👁 watched, 3.1 s after click at 912,712<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 3.1 s after click at 912,712">

47. 👁 watched, click at 227,271<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, click at 227,271">

48. 👁 watched, 0.5 s after click at 227,271<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 0.5 s after click at 227,271">

49. 👁 watched, 1.1 s after click at 227,271<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 1.1 s after click at 227,271">

50. 👁 watched, 1.6 s after click at 227,271<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 1.6 s after click at 227,271">

51. 👁 watched, 2.1 s after click at 227,271<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 2.1 s after click at 227,271">

52. after: click at 204,26<br>
   <img src="step-52.png" width="512" alt="step 52: after: click at 204,26">

53. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 0.6 s after click at 227,484">

54. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 1.1 s after click at 227,484">

55. 👁 watched, 1.6 s after click at 227,484<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 1.6 s after click at 227,484">

56. after: click at 227,484<br>
   <img src="step-56.png" width="512" alt="step 56: after: click at 227,484">

57. after: click at 840,712<br>
   <img src="step-57.png" width="512" alt="step 57: after: click at 840,712">

58. after: click at 494,712<br>
   <img src="step-58.png" width="512" alt="step 58: after: click at 494,712">

59. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 3.1 s after click at 359,712">

60. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 6.1 s after click at 359,712">

61. 👁 watched, click at 912,712<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, click at 912,712">

62. 👁 watched, 1.1 s after click at 912,712<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 1.1 s after click at 912,712">

63. 👁 watched, 2.1 s after click at 912,712<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, 2.1 s after click at 912,712">

64. 👁 watched, 3.1 s after click at 912,712<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, 3.1 s after click at 912,712">

65. 👁 watched, click at 840,712<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, click at 840,712">

66. after: click at 359,712<br>
   <img src="step-66.png" width="512" alt="step 66: after: click at 359,712">

67. 👁 watched, 0.5 s after click at 227,271<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, 0.5 s after click at 227,271">

68. 👁 watched, 0.9 s after click at 227,271<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, 0.9 s after click at 227,271">

69. 👁 watched, click at 227,484<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, click at 227,484">

70. 👁 watched, 0.5 s after click at 227,484<br>
   <img src="step-70.png" width="512" alt="step 70: 👁 watched, 0.5 s after click at 227,484">

71. 👁 watched, 0.9 s after click at 227,484<br>
   <img src="step-71.png" width="512" alt="step 71: 👁 watched, 0.9 s after click at 227,484">

72. 👁 watched, click at 952,712<br>
   <img src="step-72.png" width="512" alt="step 72: 👁 watched, click at 952,712">

73. 👁 watched, 0.5 s after click at 952,712<br>
   <img src="step-73.png" width="512" alt="step 73: 👁 watched, 0.5 s after click at 952,712">

74. 👁 watched, 0.9 s after click at 952,712<br>
   <img src="step-74.png" width="512" alt="step 74: 👁 watched, 0.9 s after click at 952,712">

75. 👁 watched, click at 227,382<br>
   <img src="step-75.png" width="512" alt="step 75: 👁 watched, click at 227,382">

76. 👁 watched, 0.5 s after click at 227,382<br>
   <img src="step-76.png" width="512" alt="step 76: 👁 watched, 0.5 s after click at 227,382">

77. 👁 watched, 0.9 s after click at 227,382<br>
   <img src="step-77.png" width="512" alt="step 77: 👁 watched, 0.9 s after click at 227,382">

78. 👁 watched, click at 155,324<br>
   <img src="step-78.png" width="512" alt="step 78: 👁 watched, click at 155,324">

79. 👁 watched, 0.5 s after click at 155,324<br>
   <img src="step-79.png" width="512" alt="step 79: 👁 watched, 0.5 s after click at 155,324">

80. 👁 watched, 0.9 s after click at 155,324<br>
   <img src="step-80.png" width="512" alt="step 80: 👁 watched, 0.9 s after click at 155,324">

81. 👁 watched, 1.3 s after click at 155,324<br>
   <img src="step-81.png" width="512" alt="step 81: 👁 watched, 1.3 s after click at 155,324">

82. after: click at 227,271<br>
   <img src="step-82.png" width="512" alt="step 82: after: click at 227,271">

83. 👁 watched, 0.5 s after click at 155,324<br>
   <img src="step-83.png" width="512" alt="step 83: 👁 watched, 0.5 s after click at 155,324">

84. 👁 watched, 0.9 s after click at 155,324<br>
   <img src="step-84.png" width="512" alt="step 84: 👁 watched, 0.9 s after click at 155,324">

85. 👁 watched, click at 227,508<br>
   <img src="step-85.png" width="512" alt="step 85: 👁 watched, click at 227,508">

86. 👁 watched, 0.4 s after click at 227,508<br>
   <img src="step-86.png" width="512" alt="step 86: 👁 watched, 0.4 s after click at 227,508">

87. 👁 watched, 0.9 s after click at 227,508<br>
   <img src="step-87.png" width="512" alt="step 87: 👁 watched, 0.9 s after click at 227,508">

88. 👁 watched, click at 952,712<br>
   <img src="step-88.png" width="512" alt="step 88: 👁 watched, click at 952,712">

89. 👁 watched, 0.5 s after click at 952,712<br>
   <img src="step-89.png" width="512" alt="step 89: 👁 watched, 0.5 s after click at 952,712">

90. 👁 watched, 0.9 s after click at 952,712<br>
   <img src="step-90.png" width="512" alt="step 90: 👁 watched, 0.9 s after click at 952,712">

91. 👁 watched, click at 952,712<br>
   <img src="step-91.png" width="512" alt="step 91: 👁 watched, click at 952,712">

92. 👁 watched, 0.5 s after click at 952,712<br>
   <img src="step-92.png" width="512" alt="step 92: 👁 watched, 0.5 s after click at 952,712">

93. 👁 watched, 0.9 s after click at 952,712<br>
   <img src="step-93.png" width="512" alt="step 93: 👁 watched, 0.9 s after click at 952,712">

94. 👁 watched, click at 952,712<br>
   <img src="step-94.png" width="512" alt="step 94: 👁 watched, click at 952,712">

95. 👁 watched, 0.5 s after click at 952,712<br>
   <img src="step-95.png" width="512" alt="step 95: 👁 watched, 0.5 s after click at 952,712">

96. 👁 watched, 0.9 s after click at 952,712<br>
   <img src="step-96.png" width="512" alt="step 96: 👁 watched, 0.9 s after click at 952,712">

97. 👁 watched, 1.3 s after click at 952,712<br>
   <img src="step-97.png" width="512" alt="step 97: 👁 watched, 1.3 s after click at 952,712">

98. after: click at 155,324<br>
   <img src="step-98.png" width="512" alt="step 98: after: click at 155,324">

99. 👁 watched, 0.5 s after click at 952,712<br>
   <img src="step-99.png" width="512" alt="step 99: 👁 watched, 0.5 s after click at 952,712">

100. 👁 watched, 0.9 s after click at 952,712<br>
   <img src="step-100.png" width="512" alt="step 100: 👁 watched, 0.9 s after click at 952,712">

101. 👁 watched, click at 952,712<br>
   <img src="step-101.png" width="512" alt="step 101: 👁 watched, click at 952,712">

102. 👁 watched, 0.5 s after click at 952,712<br>
   <img src="step-102.png" width="512" alt="step 102: 👁 watched, 0.5 s after click at 952,712">

103. 👁 watched, 0.9 s after click at 952,712<br>
   <img src="step-103.png" width="512" alt="step 103: 👁 watched, 0.9 s after click at 952,712">

104. 👁 watched, click at 952,712<br>
   <img src="step-104.png" width="512" alt="step 104: 👁 watched, click at 952,712">

105. 👁 watched, 0.5 s after click at 952,712<br>
   <img src="step-105.png" width="512" alt="step 105: 👁 watched, 0.5 s after click at 952,712">

106. 👁 watched, 0.8 s after click at 952,712<br>
   <img src="step-106.png" width="512" alt="step 106: 👁 watched, 0.8 s after click at 952,712">

107. 👁 watched, 1.3 s after click at 952,712<br>
   <img src="step-107.png" width="512" alt="step 107: 👁 watched, 1.3 s after click at 952,712">

**The screen it ended on**, after: click at 952,712

<img src="final.png" width="512" alt="moving a feed's time back ten minutes: the final screen">
