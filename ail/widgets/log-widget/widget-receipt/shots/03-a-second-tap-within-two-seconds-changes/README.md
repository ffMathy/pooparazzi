# WidgetReceipt · a second tap within two seconds changes nothing

❌ **Does not hold.** The status row never read "Already asleep since" the sleep's start. On real time, as the spec asks, I double-tapped the 4×2 widget's sleep button four times (three on the widget, one in the close-up) and watched for several seconds each time. The row only ever read "Sleep started at" the time, e.g. "Sleep started at 3:22 AM". Two stepped-clock tries, at 0.3 s and 0.85 s a step, showed no notice either, though the spec says that clock can lose the second tap. The screen now, after the last of these, reads "Sleep started at 3:24 AM" with the button on "Woke up", &lt;1m. The sleep did keep running, but the guard notice the scenario requires was not shown. The screen does not reveal whether the second tap was ignored without a notice or never reached the widget.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a second tap within two seconds changes nothing
Given a sleep just started on the widget
When the parent taps its Woke up within two seconds
Then the status row reads "Already asleep since" the sleep's start, and the sleep keeps running
And two seconds later the status row reads "Sleep started at" that time again
```

**Test data**

- a fresh US phone (New: US) with onboarding skipped and the baby awake
- several sleeps started from the 4×2 widget between 3:20 AM and 3:24 AM, each deleted or ended before the next try
- the last sleep, started on the widget at 3:24 AM and still running

**Steps** (145)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 0.5 s after double-click at 252,164<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 0.5 s after double-click at 252,164">

3. 👁 watched, 0.9 s after double-click at 252,164<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.9 s after double-click at 252,164">

4. 👁 watched, 1.3 s after double-click at 252,164<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.3 s after double-click at 252,164">

5. 👁 watched, 1.7 s after double-click at 252,164<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.7 s after double-click at 252,164">

6. 👁 watched, 2.1 s after double-click at 252,164<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.1 s after double-click at 252,164">

7. 👁 watched, 2.5 s after double-click at 252,164<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.5 s after double-click at 252,164">

8. 👁 watched, 2.9 s after double-click at 252,164<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.9 s after double-click at 252,164">

9. 👁 watched, 3.3 s after double-click at 252,164<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 3.3 s after double-click at 252,164">

10. 👁 watched, 3.7 s after double-click at 252,164<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 3.7 s after double-click at 252,164">

11. 👁 watched, 4.1 s after double-click at 252,164<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 4.1 s after double-click at 252,164">

12. 👁 watched, 4.5 s after double-click at 252,164<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 4.5 s after double-click at 252,164">

13. 👁 watched, 4.9 s after double-click at 252,164<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 4.9 s after double-click at 252,164">

14. 👁 watched, 5.3 s after double-click at 252,164<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 5.3 s after double-click at 252,164">

15. 👁 watched, 5.7 s after double-click at 252,164<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 5.7 s after double-click at 252,164">

16. 👁 watched, click at 359,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 359,712">

17. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.1 s after click at 359,712">

18. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 4.1 s after click at 359,712">

19. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 6.1 s after click at 359,712">

20. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 8.1 s after click at 359,712">

21. 👁 watched, click at 160,429<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 160,429">

22. after: double-click at 252,164<br>
   <img src="step-22.png" width="512" alt="step 22: after: double-click at 252,164">

23. after: click at 288,23<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 288,23">

24. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.1 s after click at 160,712">

25. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 2.1 s after click at 160,712">

26. after: click at 160,712<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 160,712">

27. 👁 watched, 0.5 s after double-click at 252,164<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.5 s after double-click at 252,164">

28. 👁 watched, 0.9 s after double-click at 252,164<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 0.9 s after double-click at 252,164">

29. 👁 watched, 1.3 s after double-click at 252,164<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.3 s after double-click at 252,164">

30. 👁 watched, 1.7 s after double-click at 252,164<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.7 s after double-click at 252,164">

31. 👁 watched, 2.1 s after double-click at 252,164<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 2.1 s after double-click at 252,164">

32. 👁 watched, 2.5 s after double-click at 252,164<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 2.5 s after double-click at 252,164">

33. 👁 watched, 2.9 s after double-click at 252,164<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 2.9 s after double-click at 252,164">

34. 👁 watched, 3.3 s after double-click at 252,164<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 3.3 s after double-click at 252,164">

35. 👁 watched, 3.7 s after double-click at 252,164<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 3.7 s after double-click at 252,164">

36. 👁 watched, 4.1 s after double-click at 252,164<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 4.1 s after double-click at 252,164">

37. 👁 watched, 4.5 s after double-click at 252,164<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 4.5 s after double-click at 252,164">

38. 👁 watched, 4.9 s after double-click at 252,164<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 4.9 s after double-click at 252,164">

39. 👁 watched, 5.3 s after double-click at 252,164<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 5.3 s after double-click at 252,164">

40. 👁 watched, 5.7 s after double-click at 252,164<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 5.7 s after double-click at 252,164">

41. 👁 watched, click at 264,82<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, click at 264,82">

42. 👁 watched, 0.9 s after click at 264,82<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 0.9 s after click at 264,82">

43. 👁 watched, 1.7 s after click at 264,82<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 1.7 s after click at 264,82">

44. 👁 watched, 2.5 s after click at 264,82<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 2.5 s after click at 264,82">

45. 👁 watched, 3.3 s after click at 264,82<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 3.3 s after click at 264,82">

46. 👁 watched, click at 264,59<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, click at 264,59">

47. 👁 watched, 0.9 s after click at 264,59<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 0.9 s after click at 264,59">

48. 👁 watched, click at 160,712<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, click at 160,712">

49. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 1.1 s after click at 160,712">

50. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 2.1 s after click at 160,712">

51. after: double-click at 252,164<br>
   <img src="step-51.png" width="512" alt="step 51: after: double-click at 252,164">

52. 👁 watched, 0.4 s after double-click at 252,164<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 0.4 s after double-click at 252,164">

53. 👁 watched, 0.7 s after double-click at 252,164<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 0.7 s after double-click at 252,164">

54. 👁 watched, 1 s after double-click at 252,164<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 1 s after double-click at 252,164">

55. 👁 watched, 1.3 s after double-click at 252,164<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 1.3 s after double-click at 252,164">

56. 👁 watched, 1.6 s after double-click at 252,164<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 1.6 s after double-click at 252,164">

57. 👁 watched, 1.9 s after double-click at 252,164<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 1.9 s after double-click at 252,164">

58. 👁 watched, 2.2 s after double-click at 252,164<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 2.2 s after double-click at 252,164">

59. 👁 watched, 2.5 s after double-click at 252,164<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 2.5 s after double-click at 252,164">

60. 👁 watched, 2.8 s after double-click at 252,164<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 2.8 s after double-click at 252,164">

61. 👁 watched, 3.1 s after double-click at 252,164<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 3.1 s after double-click at 252,164">

62. 👁 watched, 3.4 s after double-click at 252,164<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 3.4 s after double-click at 252,164">

63. 👁 watched, 3.7 s after double-click at 252,164<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, 3.7 s after double-click at 252,164">

64. 👁 watched, 4 s after double-click at 252,164<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, 4 s after double-click at 252,164">

65. 👁 watched, 4.3 s after double-click at 252,164<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 4.3 s after double-click at 252,164">

66. 👁 watched, 4.6 s after double-click at 252,164<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, 4.6 s after double-click at 252,164">

67. 👁 watched, click at 252,164<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, click at 252,164">

68. 👁 watched, 0.6 s after click at 252,164<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, 0.6 s after click at 252,164">

69. 👁 watched, 1.1 s after click at 252,164<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, 1.1 s after click at 252,164">

70. 👁 watched, 1.6 s after click at 252,164<br>
   <img src="step-70.png" width="512" alt="step 70: 👁 watched, 1.6 s after click at 252,164">

71. 👁 watched, 2.1 s after click at 252,164<br>
   <img src="step-71.png" width="512" alt="step 71: 👁 watched, 2.1 s after click at 252,164">

72. 👁 watched, 2.6 s after click at 252,164<br>
   <img src="step-72.png" width="512" alt="step 72: 👁 watched, 2.6 s after click at 252,164">

73. 👁 watched, click at 252,164<br>
   <img src="step-73.png" width="512" alt="step 73: 👁 watched, click at 252,164">

74. after: double-click at 252,164<br>
   <img src="step-74.png" width="512" alt="step 74: after: double-click at 252,164">

75. 👁 watched, 0.3 s after click at 252,164<br>
   <img src="step-75.png" width="512" alt="step 75: 👁 watched, 0.3 s after click at 252,164">

76. 👁 watched, 0.6 s after click at 252,164<br>
   <img src="step-76.png" width="512" alt="step 76: 👁 watched, 0.6 s after click at 252,164">

77. 👁 watched, 0.8 s after click at 252,164<br>
   <img src="step-77.png" width="512" alt="step 77: 👁 watched, 0.8 s after click at 252,164">

78. 👁 watched, 1.1 s after click at 252,164<br>
   <img src="step-78.png" width="512" alt="step 78: 👁 watched, 1.1 s after click at 252,164">

79. 👁 watched, 1.3 s after click at 252,164<br>
   <img src="step-79.png" width="512" alt="step 79: 👁 watched, 1.3 s after click at 252,164">

80. 👁 watched, 1.6 s after click at 252,164<br>
   <img src="step-80.png" width="512" alt="step 80: 👁 watched, 1.6 s after click at 252,164">

81. 👁 watched, 1.8 s after click at 252,164<br>
   <img src="step-81.png" width="512" alt="step 81: 👁 watched, 1.8 s after click at 252,164">

82. 👁 watched, 2.1 s after click at 252,164<br>
   <img src="step-82.png" width="512" alt="step 82: 👁 watched, 2.1 s after click at 252,164">

83. 👁 watched, 2.3 s after click at 252,164<br>
   <img src="step-83.png" width="512" alt="step 83: 👁 watched, 2.3 s after click at 252,164">

84. 👁 watched, 2.6 s after click at 252,164<br>
   <img src="step-84.png" width="512" alt="step 84: 👁 watched, 2.6 s after click at 252,164">

85. 👁 watched, 2.8 s after click at 252,164<br>
   <img src="step-85.png" width="512" alt="step 85: 👁 watched, 2.8 s after click at 252,164">

86. 👁 watched, 3.1 s after click at 252,164<br>
   <img src="step-86.png" width="512" alt="step 86: 👁 watched, 3.1 s after click at 252,164">

87. 👁 watched, 3.3 s after click at 252,164<br>
   <img src="step-87.png" width="512" alt="step 87: 👁 watched, 3.3 s after click at 252,164">

88. 👁 watched, 3.6 s after click at 252,164<br>
   <img src="step-88.png" width="512" alt="step 88: 👁 watched, 3.6 s after click at 252,164">

89. 👁 watched, 3.8 s after click at 252,164<br>
   <img src="step-89.png" width="512" alt="step 89: 👁 watched, 3.8 s after click at 252,164">

90. 👁 watched, double-click at 792,340<br>
   <img src="step-90.png" width="512" alt="step 90: 👁 watched, double-click at 792,340">

91. 👁 watched, 0.3 s after double-click at 792,340<br>
   <img src="step-91.png" width="512" alt="step 91: 👁 watched, 0.3 s after double-click at 792,340">

92. 👁 watched, 0.6 s after double-click at 792,340<br>
   <img src="step-92.png" width="512" alt="step 92: 👁 watched, 0.6 s after double-click at 792,340">

93. 👁 watched, 0.8 s after double-click at 792,340<br>
   <img src="step-93.png" width="512" alt="step 93: 👁 watched, 0.8 s after double-click at 792,340">

94. 👁 watched, 1.1 s after double-click at 792,340<br>
   <img src="step-94.png" width="512" alt="step 94: 👁 watched, 1.1 s after double-click at 792,340">

95. 👁 watched, 1.3 s after double-click at 792,340<br>
   <img src="step-95.png" width="512" alt="step 95: 👁 watched, 1.3 s after double-click at 792,340">

96. 👁 watched, 1.6 s after double-click at 792,340<br>
   <img src="step-96.png" width="512" alt="step 96: 👁 watched, 1.6 s after double-click at 792,340">

97. 👁 watched, 1.8 s after double-click at 792,340<br>
   <img src="step-97.png" width="512" alt="step 97: 👁 watched, 1.8 s after double-click at 792,340">

98. 👁 watched, 2.1 s after double-click at 792,340<br>
   <img src="step-98.png" width="512" alt="step 98: 👁 watched, 2.1 s after double-click at 792,340">

99. 👁 watched, 2.3 s after double-click at 792,340<br>
   <img src="step-99.png" width="512" alt="step 99: 👁 watched, 2.3 s after double-click at 792,340">

100. 👁 watched, 2.6 s after double-click at 792,340<br>
   <img src="step-100.png" width="512" alt="step 100: 👁 watched, 2.6 s after double-click at 792,340">

101. 👁 watched, 2.8 s after double-click at 792,340<br>
   <img src="step-101.png" width="512" alt="step 101: 👁 watched, 2.8 s after double-click at 792,340">

102. 👁 watched, 3.1 s after double-click at 792,340<br>
   <img src="step-102.png" width="512" alt="step 102: 👁 watched, 3.1 s after double-click at 792,340">

103. 👁 watched, 3.3 s after double-click at 792,340<br>
   <img src="step-103.png" width="512" alt="step 103: 👁 watched, 3.3 s after double-click at 792,340">

104. 👁 watched, 3.6 s after double-click at 792,340<br>
   <img src="step-104.png" width="512" alt="step 104: 👁 watched, 3.6 s after double-click at 792,340">

105. 👁 watched, 3.8 s after double-click at 792,340<br>
   <img src="step-105.png" width="512" alt="step 105: 👁 watched, 3.8 s after double-click at 792,340">

106. 👁 watched, click at 252,164<br>
   <img src="step-106.png" width="512" alt="step 106: 👁 watched, click at 252,164">

107. 👁 watched, 0.6 s after click at 252,164<br>
   <img src="step-107.png" width="512" alt="step 107: 👁 watched, 0.6 s after click at 252,164">

108. 👁 watched, 1.1 s after click at 252,164<br>
   <img src="step-108.png" width="512" alt="step 108: 👁 watched, 1.1 s after click at 252,164">

109. 👁 watched, 1.6 s after click at 252,164<br>
   <img src="step-109.png" width="512" alt="step 109: 👁 watched, 1.6 s after click at 252,164">

110. 👁 watched, 2.1 s after click at 252,164<br>
   <img src="step-110.png" width="512" alt="step 110: 👁 watched, 2.1 s after click at 252,164">

111. 👁 watched, 2.6 s after click at 252,164<br>
   <img src="step-111.png" width="512" alt="step 111: 👁 watched, 2.6 s after click at 252,164">

112. 👁 watched, click at 711,712<br>
   <img src="step-112.png" width="512" alt="step 112: 👁 watched, click at 711,712">

113. after: click at 252,164<br>
   <img src="step-113.png" width="512" alt="step 113: after: click at 252,164">

114. after: click at 711,712<br>
   <img src="step-114.png" width="512" alt="step 114: after: click at 711,712">

115. after: click at 831,712<br>
   <img src="step-115.png" width="512" alt="step 115: after: click at 831,712">

116. 👁 watched, 0.4 s after click at 831,712<br>
   <img src="step-116.png" width="512" alt="step 116: 👁 watched, 0.4 s after click at 831,712">

117. 👁 watched, 0.7 s after click at 831,712<br>
   <img src="step-117.png" width="512" alt="step 117: 👁 watched, 0.7 s after click at 831,712">

118. 👁 watched, 1 s after click at 831,712<br>
   <img src="step-118.png" width="512" alt="step 118: 👁 watched, 1 s after click at 831,712">

119. 👁 watched, 1.3 s after click at 831,712<br>
   <img src="step-119.png" width="512" alt="step 119: 👁 watched, 1.3 s after click at 831,712">

120. 👁 watched, click at 711,712<br>
   <img src="step-120.png" width="512" alt="step 120: 👁 watched, click at 711,712">

121. 👁 watched, 0.3 s after click at 711,712<br>
   <img src="step-121.png" width="512" alt="step 121: 👁 watched, 0.3 s after click at 711,712">

122. 👁 watched, 0.6 s after click at 711,712<br>
   <img src="step-122.png" width="512" alt="step 122: 👁 watched, 0.6 s after click at 711,712">

123. 👁 watched, 0.8 s after click at 711,712<br>
   <img src="step-123.png" width="512" alt="step 123: 👁 watched, 0.8 s after click at 711,712">

124. 👁 watched, 1.1 s after click at 711,712<br>
   <img src="step-124.png" width="512" alt="step 124: 👁 watched, 1.1 s after click at 711,712">

125. 👁 watched, 1.3 s after click at 711,712<br>
   <img src="step-125.png" width="512" alt="step 125: 👁 watched, 1.3 s after click at 711,712">

126. 👁 watched, 1.6 s after click at 711,712<br>
   <img src="step-126.png" width="512" alt="step 126: 👁 watched, 1.6 s after click at 711,712">

127. 👁 watched, 1.8 s after click at 711,712<br>
   <img src="step-127.png" width="512" alt="step 127: 👁 watched, 1.8 s after click at 711,712">

128. 👁 watched, 2.1 s after click at 711,712<br>
   <img src="step-128.png" width="512" alt="step 128: 👁 watched, 2.1 s after click at 711,712">

129. 👁 watched, 2.3 s after click at 711,712<br>
   <img src="step-129.png" width="512" alt="step 129: 👁 watched, 2.3 s after click at 711,712">

130. 👁 watched, 2.6 s after click at 711,712<br>
   <img src="step-130.png" width="512" alt="step 130: 👁 watched, 2.6 s after click at 711,712">

131. 👁 watched, 2.8 s after click at 711,712<br>
   <img src="step-131.png" width="512" alt="step 131: 👁 watched, 2.8 s after click at 711,712">

132. 👁 watched, 3.1 s after click at 711,712<br>
   <img src="step-132.png" width="512" alt="step 132: 👁 watched, 3.1 s after click at 711,712">

133. 👁 watched, 3.3 s after click at 711,712<br>
   <img src="step-133.png" width="512" alt="step 133: 👁 watched, 3.3 s after click at 711,712">

134. 👁 watched, 3.6 s after click at 711,712<br>
   <img src="step-134.png" width="512" alt="step 134: 👁 watched, 3.6 s after click at 711,712">

135. 👁 watched, 3.8 s after click at 711,712<br>
   <img src="step-135.png" width="512" alt="step 135: 👁 watched, 3.8 s after click at 711,712">

136. 👁 watched, click at 252,164<br>
   <img src="step-136.png" width="512" alt="step 136: 👁 watched, click at 252,164">

137. 👁 watched, 0.6 s after click at 252,164<br>
   <img src="step-137.png" width="512" alt="step 137: 👁 watched, 0.6 s after click at 252,164">

138. 👁 watched, 1.1 s after click at 252,164<br>
   <img src="step-138.png" width="512" alt="step 138: 👁 watched, 1.1 s after click at 252,164">

139. 👁 watched, 1.6 s after click at 252,164<br>
   <img src="step-139.png" width="512" alt="step 139: 👁 watched, 1.6 s after click at 252,164">

140. after: click at 831,712<br>
   <img src="step-140.png" width="512" alt="step 140: after: click at 831,712">

141. after: click at 711,712<br>
   <img src="step-141.png" width="512" alt="step 141: after: click at 711,712">

142. after: click at 831,712<br>
   <img src="step-142.png" width="512" alt="step 142: after: click at 831,712">

143. 👁 watched, 0.6 s after click at 831,712<br>
   <img src="step-143.png" width="512" alt="step 143: 👁 watched, 0.6 s after click at 831,712">

144. 👁 watched, 1.1 s after click at 831,712<br>
   <img src="step-144.png" width="512" alt="step 144: 👁 watched, 1.1 s after click at 831,712">

145. 👁 watched, 1.6 s after click at 831,712<br>
   <img src="step-145.png" width="512" alt="step 145: 👁 watched, 1.6 s after click at 831,712">

**The screen it ended on**, after: click at 831,712

<img src="final.png" width="512" alt="a second tap within two seconds changes nothing: the final screen">
