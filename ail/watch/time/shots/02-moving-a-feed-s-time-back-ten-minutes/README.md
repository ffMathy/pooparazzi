# WatchTime · moving a feed's time back ten minutes

✅ **Holds.** Time read "Feed · −10m" over 2:57 PM (clock 3:07), spoken "Feed, 2:57 PM, 10 minutes earlier". After Done, Logged was back reading "Food at 2:57 PM". Once it closed, the Feed row read "11m" with the watch clock at 3:08, the minute having turned since 3:07: the clock minutes since 2:57 PM. In an earlier run with the test clock stepped by hand, the row read "10m" at 3:05 for a feed moved to 2:54 PM and later jumped to "13m" while the title still said 3:05; this did not recur with the clock in real time.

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

- a fresh install (New: US), with onboarding and the tour skipped
- a food feed logged on the watch at 3:04 PM, moved back to 2:54 PM (first run, clock stepped)
- a food feed logged on the watch at 3:07 PM, moved back to 2:57 PM (the run judged; clock stepped to open Time, then real time)

**Steps** (119)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 155,324<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 155,324">

3. after: click at 155,324<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 155,324">

4. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.6 s after click at 227,508">

5. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 227,508">

6. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.6 s after click at 227,508">

7. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 227,508">

8. 👁 watched, 2.6 s after click at 227,508<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.6 s after click at 227,508">

9. 👁 watched, 3.1 s after click at 227,508<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 3.1 s after click at 227,508">

10. 👁 watched, 3.6 s after click at 227,508<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 3.6 s after click at 227,508">

11. 👁 watched, 4.1 s after click at 227,508<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 4.1 s after click at 227,508">

12. 👁 watched, 4.6 s after click at 227,508<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 4.6 s after click at 227,508">

13. 👁 watched, 5.1 s after click at 227,508<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 5.1 s after click at 227,508">

14. 👁 watched, 5.6 s after click at 227,508<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 5.6 s after click at 227,508">

15. 👁 watched, 6.1 s after click at 227,508<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 6.1 s after click at 227,508">

16. 👁 watched, 6.6 s after click at 227,508<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 6.6 s after click at 227,508">

17. 👁 watched, 7.1 s after click at 227,508<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 7.1 s after click at 227,508">

18. 👁 watched, 7.6 s after click at 227,508<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 7.6 s after click at 227,508">

19. 👁 watched, click at 825,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 825,712">

20. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 0.6 s after click at 825,712">

21. 👁 watched, click at 694,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 694,712">

22. 👁 watched, 0.6 s after click at 694,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.6 s after click at 694,712">

23. 👁 watched, 1.1 s after click at 694,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.1 s after click at 694,712">

24. 👁 watched, 1.6 s after click at 694,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.6 s after click at 694,712">

25. 👁 watched, 2.1 s after click at 694,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 2.1 s after click at 694,712">

26. 👁 watched, 2.6 s after click at 694,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 2.6 s after click at 694,712">

27. 👁 watched, 3.1 s after click at 694,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 3.1 s after click at 694,712">

28. 👁 watched, 3.6 s after click at 694,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 3.6 s after click at 694,712">

29. 👁 watched, 4.1 s after click at 694,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 4.1 s after click at 694,712">

30. 👁 watched, 4.6 s after click at 694,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 4.6 s after click at 694,712">

31. 👁 watched, 5.1 s after click at 694,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 5.1 s after click at 694,712">

32. 👁 watched, 5.6 s after click at 694,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 5.6 s after click at 694,712">

33. 👁 watched, 6.1 s after click at 694,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 6.1 s after click at 694,712">

34. 👁 watched, 6.6 s after click at 694,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 6.6 s after click at 694,712">

35. 👁 watched, 7.1 s after click at 694,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 7.1 s after click at 694,712">

36. 👁 watched, 7.6 s after click at 694,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 7.6 s after click at 694,712">

37. 👁 watched, click at 494,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, click at 494,712">

38. after: click at 227,508<br>
   <img src="step-38.png" width="512" alt="step 38: after: click at 227,508">

39. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 2.1 s after click at 359,712">

40. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 4.1 s after click at 359,712">

41. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 6.1 s after click at 359,712">

42. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 8.1 s after click at 359,712">

43. 👁 watched, click at 159,429<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, click at 159,429">

44. 👁 watched, 1.1 s after click at 159,429<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 1.1 s after click at 159,429">

45. 👁 watched, 2.1 s after click at 159,429<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 2.1 s after click at 159,429">

46. 👁 watched, click at 288,23<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, click at 288,23">

47. 👁 watched, 1.2 s after click at 288,23<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 1.2 s after click at 288,23">

48. 👁 watched, 2.1 s after click at 288,23<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 2.1 s after click at 288,23">

49. 👁 watched, click at 912,712<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, click at 912,712">

50. 👁 watched, 1.1 s after click at 912,712<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 1.1 s after click at 912,712">

51. 👁 watched, 2.1 s after click at 912,712<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 2.1 s after click at 912,712">

52. 👁 watched, click at 227,271<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, click at 227,271">

53. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 0.6 s after click at 227,271">

54. 👁 watched, 1.1 s after click at 227,271<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 1.1 s after click at 227,271">

55. 👁 watched, click at 227,484<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, click at 227,484">

56. 👁 watched, 0.5 s after click at 227,484<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 0.5 s after click at 227,484">

57. 👁 watched, 0.9 s after click at 227,484<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 0.9 s after click at 227,484">

58. 👁 watched, 1.3 s after click at 227,484<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 1.3 s after click at 227,484">

59. after: click at 359,712<br>
   <img src="step-59.png" width="512" alt="step 59: after: click at 359,712">

60. 👁 watched, 0.5 s after click at 250,382<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 0.5 s after click at 250,382">

61. 👁 watched, 0.9 s after click at 250,382<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 0.9 s after click at 250,382">

62. 👁 watched, click at 494,712<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, click at 494,712">

63. after: click at 250,382<br>
   <img src="step-63.png" width="512" alt="step 63: after: click at 250,382">

64. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, 3.1 s after click at 359,712">

65. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 6.1 s after click at 359,712">

66. 👁 watched, click at 159,429<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, click at 159,429">

67. 👁 watched, 1.1 s after click at 159,429<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, 1.1 s after click at 159,429">

68. 👁 watched, click at 288,23<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, click at 288,23">

69. 👁 watched, 0.9 s after click at 288,23<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, 0.9 s after click at 288,23">

70. 👁 watched, click at 912,712<br>
   <img src="step-70.png" width="512" alt="step 70: 👁 watched, click at 912,712">

71. 👁 watched, 0.8 s after click at 912,712<br>
   <img src="step-71.png" width="512" alt="step 71: 👁 watched, 0.8 s after click at 912,712">

72. 👁 watched, click at 227,271<br>
   <img src="step-72.png" width="512" alt="step 72: 👁 watched, click at 227,271">

73. after: click at 359,712<br>
   <img src="step-73.png" width="512" alt="step 73: after: click at 359,712">

74. after: click at 694,712<br>
   <img src="step-74.png" width="512" alt="step 74: after: click at 694,712">

75. after: click at 825,712<br>
   <img src="step-75.png" width="512" alt="step 75: after: click at 825,712">

76. after: click at 250,382<br>
   <img src="step-76.png" width="512" alt="step 76: after: click at 250,382">

77. after: click at 155,324<br>
   <img src="step-77.png" width="512" alt="step 77: after: click at 155,324">

78. after: click at 825,712<br>
   <img src="step-78.png" width="512" alt="step 78: after: click at 825,712">

79. after: click at 227,508<br>
   <img src="step-79.png" width="512" alt="step 79: after: click at 227,508">

80. after: click at 825,712<br>
   <img src="step-80.png" width="512" alt="step 80: after: click at 825,712">

81. after: click at 825,712<br>
   <img src="step-81.png" width="512" alt="step 81: after: click at 825,712">

82. after: click at 825,712<br>
   <img src="step-82.png" width="512" alt="step 82: after: click at 825,712">

83. after: click at 825,712<br>
   <img src="step-83.png" width="512" alt="step 83: after: click at 825,712">

84. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-84.png" width="512" alt="step 84: 👁 watched, 1.1 s after click at 825,712">

85. 👁 watched, 2.1 s after click at 825,712<br>
   <img src="step-85.png" width="512" alt="step 85: 👁 watched, 2.1 s after click at 825,712">

86. 👁 watched, click at 694,712<br>
   <img src="step-86.png" width="512" alt="step 86: 👁 watched, click at 694,712">

87. 👁 watched, 1.1 s after click at 694,712<br>
   <img src="step-87.png" width="512" alt="step 87: 👁 watched, 1.1 s after click at 694,712">

88. 👁 watched, 2.1 s after click at 694,712<br>
   <img src="step-88.png" width="512" alt="step 88: 👁 watched, 2.1 s after click at 694,712">

89. 👁 watched, 3.1 s after click at 694,712<br>
   <img src="step-89.png" width="512" alt="step 89: 👁 watched, 3.1 s after click at 694,712">

90. 👁 watched, 4.1 s after click at 694,712<br>
   <img src="step-90.png" width="512" alt="step 90: 👁 watched, 4.1 s after click at 694,712">

91. 👁 watched, click at 694,712<br>
   <img src="step-91.png" width="512" alt="step 91: 👁 watched, click at 694,712">

92. 👁 watched, 1.1 s after click at 694,712<br>
   <img src="step-92.png" width="512" alt="step 92: 👁 watched, 1.1 s after click at 694,712">

93. 👁 watched, 2.1 s after click at 694,712<br>
   <img src="step-93.png" width="512" alt="step 93: 👁 watched, 2.1 s after click at 694,712">

94. 👁 watched, 3.1 s after click at 694,712<br>
   <img src="step-94.png" width="512" alt="step 94: 👁 watched, 3.1 s after click at 694,712">

95. 👁 watched, 4.1 s after click at 694,712<br>
   <img src="step-95.png" width="512" alt="step 95: 👁 watched, 4.1 s after click at 694,712">

96. 👁 watched, 5.1 s after click at 694,712<br>
   <img src="step-96.png" width="512" alt="step 96: 👁 watched, 5.1 s after click at 694,712">

97. 👁 watched, wait 1 s<br>
   <img src="step-97.png" width="512" alt="step 97: 👁 watched, wait 1 s">

98. 👁 watched, 5.1 s after wait 1 s<br>
   <img src="step-98.png" width="512" alt="step 98: 👁 watched, 5.1 s after wait 1 s">

99. 👁 watched, wait 10 s<br>
   <img src="step-99.png" width="512" alt="step 99: 👁 watched, wait 10 s">

100. 👁 watched, 5.1 s after wait 10 s<br>
   <img src="step-100.png" width="512" alt="step 100: 👁 watched, 5.1 s after wait 10 s">

101. 👁 watched, click at 227,271<br>
   <img src="step-101.png" width="512" alt="step 101: 👁 watched, click at 227,271">

102. after: click at 825,712<br>
   <img src="step-102.png" width="512" alt="step 102: after: click at 825,712">

103. after: click at 694,712<br>
   <img src="step-103.png" width="512" alt="step 103: after: click at 694,712">

104. after: click at 825,712<br>
   <img src="step-104.png" width="512" alt="step 104: after: click at 825,712">

105. after: click at 250,382<br>
   <img src="step-105.png" width="512" alt="step 105: after: click at 250,382">

106. after: click at 694,712<br>
   <img src="step-106.png" width="512" alt="step 106: after: click at 694,712">

107. after: click at 694,712<br>
   <img src="step-107.png" width="512" alt="step 107: after: click at 694,712">

108. after: click at 155,324<br>
   <img src="step-108.png" width="512" alt="step 108: after: click at 155,324">

109. after: click at 155,324<br>
   <img src="step-109.png" width="512" alt="step 109: after: click at 155,324">

110. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-110.png" width="512" alt="step 110: 👁 watched, 1.1 s after click at 227,508">

111. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-111.png" width="512" alt="step 111: 👁 watched, 2.1 s after click at 227,508">

112. 👁 watched, 3.1 s after click at 227,508<br>
   <img src="step-112.png" width="512" alt="step 112: 👁 watched, 3.1 s after click at 227,508">

113. 👁 watched, 4.1 s after click at 227,508<br>
   <img src="step-113.png" width="512" alt="step 113: 👁 watched, 4.1 s after click at 227,508">

114. 👁 watched, 5.1 s after click at 227,508<br>
   <img src="step-114.png" width="512" alt="step 114: 👁 watched, 5.1 s after click at 227,508">

115. 👁 watched, 6.1 s after click at 227,508<br>
   <img src="step-115.png" width="512" alt="step 115: 👁 watched, 6.1 s after click at 227,508">

116. 👁 watched, 7.1 s after click at 227,508<br>
   <img src="step-116.png" width="512" alt="step 116: 👁 watched, 7.1 s after click at 227,508">

117. 👁 watched, 8.1 s after click at 227,508<br>
   <img src="step-117.png" width="512" alt="step 117: 👁 watched, 8.1 s after click at 227,508">

118. 👁 watched, 9.1 s after click at 227,508<br>
   <img src="step-118.png" width="512" alt="step 118: 👁 watched, 9.1 s after click at 227,508">

119. 👁 watched, 10.1 s after click at 227,508<br>
   <img src="step-119.png" width="512" alt="step 119: 👁 watched, 10.1 s after click at 227,508">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="moving a feed's time back ten minutes: the final screen">
