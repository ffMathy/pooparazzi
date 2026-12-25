# WidgetReceipt · a second tap within two seconds changes nothing

✅ **Holds.** After the second tap within two seconds, the 4×2 widget's status row read "Already asleep since 11:59 AM" (watched screens 3 to 11, 0.8 s to 2.8 s) while the button stayed "Woke up" with "Asleep &lt;1m", so the sleep kept running. About two seconds later (screen 12, 3.1 s) the row read "Sleep started at 11:59 AM" with Undo again, and it still does now, with the button still "Woke up".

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

- a fresh US phone with a sleep logged from 3 h ago to 1 h ago (8:55 to 10:55 AM), so the baby was awake
- an earlier sleep started on the widget at 11:55 AM and ended there at 11:58 AM
- a sleep started on the 4×2 widget at 11:59 AM, its sleep button tapped again within two seconds

**Steps** (194)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 710,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 710,712">

3. after: click at 830,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 830,712">

4. after: click at 830,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 830,712">

5. 👁 watched, 0.6 s after click at 264,82<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 264,82">

6. 👁 watched, 1.1 s after click at 264,82<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 264,82">

7. 👁 watched, 1.6 s after click at 264,82<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.6 s after click at 264,82">

8. 👁 watched, 2.1 s after click at 264,82<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 264,82">

9. 👁 watched, 2.6 s after click at 264,82<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.6 s after click at 264,82">

10. 👁 watched, click at 830,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 830,712">

11. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 830,712">

12. 👁 watched, 1.1 s after click at 830,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 830,712">

13. 👁 watched, 1.6 s after click at 830,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.6 s after click at 830,712">

14. 👁 watched, click at 830,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 830,712">

15. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.6 s after click at 830,712">

16. 👁 watched, 1.1 s after click at 830,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 830,712">

17. 👁 watched, 1.6 s after click at 830,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.6 s after click at 830,712">

18. 👁 watched, click at 830,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 830,712">

19. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.6 s after click at 830,712">

20. 👁 watched, 1.1 s after click at 830,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 830,712">

21. 👁 watched, 1.6 s after click at 830,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.6 s after click at 830,712">

22. 👁 watched, click at 830,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 830,712">

23. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 0.6 s after click at 830,712">

24. 👁 watched, 1.1 s after click at 830,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.1 s after click at 830,712">

25. 👁 watched, 1.6 s after click at 830,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.6 s after click at 830,712">

26. 👁 watched, click at 710,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 710,712">

27. 👁 watched, 0.6 s after click at 710,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.6 s after click at 710,712">

28. 👁 watched, 1.1 s after click at 710,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.1 s after click at 710,712">

29. 👁 watched, 1.6 s after click at 710,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.6 s after click at 710,712">

30. 👁 watched, 2.1 s after click at 710,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 2.1 s after click at 710,712">

31. 👁 watched, 2.6 s after click at 710,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 2.6 s after click at 710,712">

32. 👁 watched, click at 710,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, click at 710,712">

33. 👁 watched, 0.6 s after click at 710,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 0.6 s after click at 710,712">

34. 👁 watched, 1.1 s after click at 710,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.1 s after click at 710,712">

35. 👁 watched, 1.6 s after click at 710,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.6 s after click at 710,712">

36. 👁 watched, 2.1 s after click at 710,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 2.1 s after click at 710,712">

37. 👁 watched, 2.6 s after click at 710,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 2.6 s after click at 710,712">

38. 👁 watched, 3.1 s after click at 710,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 3.1 s after click at 710,712">

39. 👁 watched, 3.6 s after click at 710,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 3.6 s after click at 710,712">

40. 👁 watched, double-click at 252,163<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, double-click at 252,163">

41. 👁 watched, 0.6 s after double-click at 252,163<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 0.6 s after double-click at 252,163">

42. 👁 watched, 1.1 s after double-click at 252,163<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 1.1 s after double-click at 252,163">

43. 👁 watched, 1.6 s after double-click at 252,163<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 1.6 s after double-click at 252,163">

44. 👁 watched, 2.1 s after double-click at 252,163<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 2.1 s after double-click at 252,163">

45. 👁 watched, 2.6 s after double-click at 252,163<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 2.6 s after double-click at 252,163">

46. 👁 watched, 3.1 s after double-click at 252,163<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 3.1 s after double-click at 252,163">

47. 👁 watched, 3.6 s after double-click at 252,163<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 3.6 s after double-click at 252,163">

48. 👁 watched, 4.1 s after double-click at 252,163<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 4.1 s after double-click at 252,163">

49. 👁 watched, 4.6 s after double-click at 252,163<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 4.6 s after double-click at 252,163">

50. 👁 watched, 5.1 s after double-click at 252,163<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 5.1 s after double-click at 252,163">

51. 👁 watched, 5.6 s after double-click at 252,163<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 5.6 s after double-click at 252,163">

52. 👁 watched, 6.1 s after double-click at 252,163<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 6.1 s after double-click at 252,163">

53. 👁 watched, 6.6 s after double-click at 252,163<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 6.6 s after double-click at 252,163">

54. 👁 watched, click at 264,82<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, click at 264,82">

55. 👁 watched, 0.6 s after click at 264,82<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 0.6 s after click at 264,82">

56. 👁 watched, 1.1 s after click at 264,82<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 1.1 s after click at 264,82">

57. 👁 watched, 1.6 s after click at 264,82<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 1.6 s after click at 264,82">

58. 👁 watched, 2.1 s after click at 264,82<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 2.1 s after click at 264,82">

59. 👁 watched, 2.6 s after click at 264,82<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 2.6 s after click at 264,82">

60. 👁 watched, 3.1 s after click at 264,82<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 3.1 s after click at 264,82">

61. 👁 watched, 3.6 s after click at 264,82<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 3.6 s after click at 264,82">

62. 👁 watched, 4.1 s after click at 264,82<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 4.1 s after click at 264,82">

63. 👁 watched, 4.6 s after click at 264,82<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, 4.6 s after click at 264,82">

64. 👁 watched, click at 264,59<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, click at 264,59">

65. 👁 watched, 0.6 s after click at 264,59<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 0.6 s after click at 264,59">

66. 👁 watched, 1.1 s after click at 264,59<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, 1.1 s after click at 264,59">

67. 👁 watched, 1.6 s after click at 264,59<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, 1.6 s after click at 264,59">

68. 👁 watched, click at 160,712<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, click at 160,712">

69. 👁 watched, 0.6 s after click at 160,712<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, 0.6 s after click at 160,712">

70. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-70.png" width="512" alt="step 70: 👁 watched, 1.1 s after click at 160,712">

71. 👁 watched, 1.6 s after click at 160,712<br>
   <img src="step-71.png" width="512" alt="step 71: 👁 watched, 1.6 s after click at 160,712">

72. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-72.png" width="512" alt="step 72: 👁 watched, 2.1 s after click at 160,712">

73. after: click at 264,82<br>
   <img src="step-73.png" width="512" alt="step 73: after: click at 264,82">

74. after: click at 710,712<br>
   <img src="step-74.png" width="512" alt="step 74: after: click at 710,712">

75. after: click at 710,712<br>
   <img src="step-75.png" width="512" alt="step 75: after: click at 710,712">

76. after: click at 830,712<br>
   <img src="step-76.png" width="512" alt="step 76: after: click at 830,712">

77. 👁 watched, 0.4 s after click at 252,163<br>
   <img src="step-77.png" width="512" alt="step 77: 👁 watched, 0.4 s after click at 252,163">

78. 👁 watched, 0.7 s after click at 252,163<br>
   <img src="step-78.png" width="512" alt="step 78: 👁 watched, 0.7 s after click at 252,163">

79. 👁 watched, 1 s after click at 252,163<br>
   <img src="step-79.png" width="512" alt="step 79: 👁 watched, 1 s after click at 252,163">

80. 👁 watched, 1.3 s after click at 252,163<br>
   <img src="step-80.png" width="512" alt="step 80: 👁 watched, 1.3 s after click at 252,163">

81. 👁 watched, click at 710,712<br>
   <img src="step-81.png" width="512" alt="step 81: 👁 watched, click at 710,712">

82. 👁 watched, 0.4 s after click at 710,712<br>
   <img src="step-82.png" width="512" alt="step 82: 👁 watched, 0.4 s after click at 710,712">

83. 👁 watched, 0.7 s after click at 710,712<br>
   <img src="step-83.png" width="512" alt="step 83: 👁 watched, 0.7 s after click at 710,712">

84. 👁 watched, 1 s after click at 710,712<br>
   <img src="step-84.png" width="512" alt="step 84: 👁 watched, 1 s after click at 710,712">

85. 👁 watched, 1.3 s after click at 710,712<br>
   <img src="step-85.png" width="512" alt="step 85: 👁 watched, 1.3 s after click at 710,712">

86. 👁 watched, 1.6 s after click at 710,712<br>
   <img src="step-86.png" width="512" alt="step 86: 👁 watched, 1.6 s after click at 710,712">

87. 👁 watched, 1.9 s after click at 710,712<br>
   <img src="step-87.png" width="512" alt="step 87: 👁 watched, 1.9 s after click at 710,712">

88. 👁 watched, 2.2 s after click at 710,712<br>
   <img src="step-88.png" width="512" alt="step 88: 👁 watched, 2.2 s after click at 710,712">

89. 👁 watched, 2.5 s after click at 710,712<br>
   <img src="step-89.png" width="512" alt="step 89: 👁 watched, 2.5 s after click at 710,712">

90. 👁 watched, 2.8 s after click at 710,712<br>
   <img src="step-90.png" width="512" alt="step 90: 👁 watched, 2.8 s after click at 710,712">

91. 👁 watched, 3.1 s after click at 710,712<br>
   <img src="step-91.png" width="512" alt="step 91: 👁 watched, 3.1 s after click at 710,712">

92. 👁 watched, 3.4 s after click at 710,712<br>
   <img src="step-92.png" width="512" alt="step 92: 👁 watched, 3.4 s after click at 710,712">

93. 👁 watched, 3.7 s after click at 710,712<br>
   <img src="step-93.png" width="512" alt="step 93: 👁 watched, 3.7 s after click at 710,712">

94. 👁 watched, 4 s after click at 710,712<br>
   <img src="step-94.png" width="512" alt="step 94: 👁 watched, 4 s after click at 710,712">

95. 👁 watched, 4.3 s after click at 710,712<br>
   <img src="step-95.png" width="512" alt="step 95: 👁 watched, 4.3 s after click at 710,712">

96. 👁 watched, 4.6 s after click at 710,712<br>
   <img src="step-96.png" width="512" alt="step 96: 👁 watched, 4.6 s after click at 710,712">

97. 👁 watched, click at 359,712<br>
   <img src="step-97.png" width="512" alt="step 97: 👁 watched, click at 359,712">

98. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-98.png" width="512" alt="step 98: 👁 watched, 2.1 s after click at 359,712">

99. 👁 watched, 4.2 s after click at 359,712<br>
   <img src="step-99.png" width="512" alt="step 99: 👁 watched, 4.2 s after click at 359,712">

100. 👁 watched, 6.2 s after click at 359,712<br>
   <img src="step-100.png" width="512" alt="step 100: 👁 watched, 6.2 s after click at 359,712">

101. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-101.png" width="512" alt="step 101: 👁 watched, 8.1 s after click at 359,712">

102. 👁 watched, click at 160,712<br>
   <img src="step-102.png" width="512" alt="step 102: 👁 watched, click at 160,712">

103. 👁 watched, 0.6 s after click at 160,712<br>
   <img src="step-103.png" width="512" alt="step 103: 👁 watched, 0.6 s after click at 160,712">

104. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-104.png" width="512" alt="step 104: 👁 watched, 1.1 s after click at 160,712">

105. 👁 watched, 1.6 s after click at 160,712<br>
   <img src="step-105.png" width="512" alt="step 105: 👁 watched, 1.6 s after click at 160,712">

106. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-106.png" width="512" alt="step 106: 👁 watched, 2.1 s after click at 160,712">

107. after: click at 252,163<br>
   <img src="step-107.png" width="512" alt="step 107: after: click at 252,163">

108. after: click at 710,712<br>
   <img src="step-108.png" width="512" alt="step 108: after: click at 710,712">

109. after: click at 710,712<br>
   <img src="step-109.png" width="512" alt="step 109: after: click at 710,712">

110. after: click at 830,712<br>
   <img src="step-110.png" width="512" alt="step 110: after: click at 830,712">

111. 👁 watched, 0.6 s after click at 252,163<br>
   <img src="step-111.png" width="512" alt="step 111: 👁 watched, 0.6 s after click at 252,163">

112. 👁 watched, 1.1 s after click at 252,163<br>
   <img src="step-112.png" width="512" alt="step 112: 👁 watched, 1.1 s after click at 252,163">

113. 👁 watched, click at 830,712<br>
   <img src="step-113.png" width="512" alt="step 113: 👁 watched, click at 830,712">

114. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-114.png" width="512" alt="step 114: 👁 watched, 0.6 s after click at 830,712">

115. 👁 watched, click at 830,712<br>
   <img src="step-115.png" width="512" alt="step 115: 👁 watched, click at 830,712">

116. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-116.png" width="512" alt="step 116: 👁 watched, 0.6 s after click at 830,712">

117. 👁 watched, click at 830,712<br>
   <img src="step-117.png" width="512" alt="step 117: 👁 watched, click at 830,712">

118. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-118.png" width="512" alt="step 118: 👁 watched, 0.6 s after click at 830,712">

119. 👁 watched, click at 830,712<br>
   <img src="step-119.png" width="512" alt="step 119: 👁 watched, click at 830,712">

120. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-120.png" width="512" alt="step 120: 👁 watched, 0.6 s after click at 830,712">

121. 👁 watched, click at 830,712<br>
   <img src="step-121.png" width="512" alt="step 121: 👁 watched, click at 830,712">

122. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-122.png" width="512" alt="step 122: 👁 watched, 0.6 s after click at 830,712">

123. 👁 watched, click at 830,712<br>
   <img src="step-123.png" width="512" alt="step 123: 👁 watched, click at 830,712">

124. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-124.png" width="512" alt="step 124: 👁 watched, 0.6 s after click at 830,712">

125. 👁 watched, click at 830,712<br>
   <img src="step-125.png" width="512" alt="step 125: 👁 watched, click at 830,712">

126. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-126.png" width="512" alt="step 126: 👁 watched, 0.6 s after click at 830,712">

127. 👁 watched, click at 830,712<br>
   <img src="step-127.png" width="512" alt="step 127: 👁 watched, click at 830,712">

128. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-128.png" width="512" alt="step 128: 👁 watched, 0.6 s after click at 830,712">

129. 👁 watched, click at 830,712<br>
   <img src="step-129.png" width="512" alt="step 129: 👁 watched, click at 830,712">

130. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-130.png" width="512" alt="step 130: 👁 watched, 0.6 s after click at 830,712">

131. 👁 watched, click at 830,712<br>
   <img src="step-131.png" width="512" alt="step 131: 👁 watched, click at 830,712">

132. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-132.png" width="512" alt="step 132: 👁 watched, 0.6 s after click at 830,712">

133. 👁 watched, 1.1 s after click at 830,712<br>
   <img src="step-133.png" width="512" alt="step 133: 👁 watched, 1.1 s after click at 830,712">

134. 👁 watched, 1.6 s after click at 830,712<br>
   <img src="step-134.png" width="512" alt="step 134: 👁 watched, 1.6 s after click at 830,712">

135. 👁 watched, 2.1 s after click at 830,712<br>
   <img src="step-135.png" width="512" alt="step 135: 👁 watched, 2.1 s after click at 830,712">

136. 👁 watched, 2.6 s after click at 830,712<br>
   <img src="step-136.png" width="512" alt="step 136: 👁 watched, 2.6 s after click at 830,712">

137. 👁 watched, click at 830,712<br>
   <img src="step-137.png" width="512" alt="step 137: 👁 watched, click at 830,712">

138. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-138.png" width="512" alt="step 138: 👁 watched, 0.6 s after click at 830,712">

139. 👁 watched, 1.1 s after click at 830,712<br>
   <img src="step-139.png" width="512" alt="step 139: 👁 watched, 1.1 s after click at 830,712">

140. 👁 watched, 1.6 s after click at 830,712<br>
   <img src="step-140.png" width="512" alt="step 140: 👁 watched, 1.6 s after click at 830,712">

141. 👁 watched, 2.1 s after click at 830,712<br>
   <img src="step-141.png" width="512" alt="step 141: 👁 watched, 2.1 s after click at 830,712">

142. 👁 watched, 2.6 s after click at 830,712<br>
   <img src="step-142.png" width="512" alt="step 142: 👁 watched, 2.6 s after click at 830,712">

143. 👁 watched, double-click at 830,712<br>
   <img src="step-143.png" width="512" alt="step 143: 👁 watched, double-click at 830,712">

144. 👁 watched, 0.6 s after double-click at 830,712<br>
   <img src="step-144.png" width="512" alt="step 144: 👁 watched, 0.6 s after double-click at 830,712">

145. 👁 watched, 1.1 s after double-click at 830,712<br>
   <img src="step-145.png" width="512" alt="step 145: 👁 watched, 1.1 s after double-click at 830,712">

146. 👁 watched, 1.6 s after double-click at 830,712<br>
   <img src="step-146.png" width="512" alt="step 146: 👁 watched, 1.6 s after double-click at 830,712">

147. 👁 watched, 2.1 s after double-click at 830,712<br>
   <img src="step-147.png" width="512" alt="step 147: 👁 watched, 2.1 s after double-click at 830,712">

148. 👁 watched, 2.6 s after double-click at 830,712<br>
   <img src="step-148.png" width="512" alt="step 148: 👁 watched, 2.6 s after double-click at 830,712">

149. 👁 watched, double-click at 830,712<br>
   <img src="step-149.png" width="512" alt="step 149: 👁 watched, double-click at 830,712">

150. 👁 watched, 0.6 s after double-click at 830,712<br>
   <img src="step-150.png" width="512" alt="step 150: 👁 watched, 0.6 s after double-click at 830,712">

151. 👁 watched, 1.1 s after double-click at 830,712<br>
   <img src="step-151.png" width="512" alt="step 151: 👁 watched, 1.1 s after double-click at 830,712">

152. 👁 watched, 1.6 s after double-click at 830,712<br>
   <img src="step-152.png" width="512" alt="step 152: 👁 watched, 1.6 s after double-click at 830,712">

153. 👁 watched, 2.1 s after double-click at 830,712<br>
   <img src="step-153.png" width="512" alt="step 153: 👁 watched, 2.1 s after double-click at 830,712">

154. 👁 watched, 2.6 s after double-click at 830,712<br>
   <img src="step-154.png" width="512" alt="step 154: 👁 watched, 2.6 s after double-click at 830,712">

155. 👁 watched, click at 710,712<br>
   <img src="step-155.png" width="512" alt="step 155: 👁 watched, click at 710,712">

156. 👁 watched, 0.3 s after click at 710,712<br>
   <img src="step-156.png" width="512" alt="step 156: 👁 watched, 0.3 s after click at 710,712">

157. 👁 watched, 0.5 s after click at 710,712<br>
   <img src="step-157.png" width="512" alt="step 157: 👁 watched, 0.5 s after click at 710,712">

158. 👁 watched, 0.7 s after click at 710,712<br>
   <img src="step-158.png" width="512" alt="step 158: 👁 watched, 0.7 s after click at 710,712">

159. 👁 watched, 0.9 s after click at 710,712<br>
   <img src="step-159.png" width="512" alt="step 159: 👁 watched, 0.9 s after click at 710,712">

160. 👁 watched, 1.1 s after click at 710,712<br>
   <img src="step-160.png" width="512" alt="step 160: 👁 watched, 1.1 s after click at 710,712">

161. 👁 watched, 1.3 s after click at 710,712<br>
   <img src="step-161.png" width="512" alt="step 161: 👁 watched, 1.3 s after click at 710,712">

162. 👁 watched, 1.5 s after click at 710,712<br>
   <img src="step-162.png" width="512" alt="step 162: 👁 watched, 1.5 s after click at 710,712">

163. 👁 watched, 1.7 s after click at 710,712<br>
   <img src="step-163.png" width="512" alt="step 163: 👁 watched, 1.7 s after click at 710,712">

164. 👁 watched, 1.9 s after click at 710,712<br>
   <img src="step-164.png" width="512" alt="step 164: 👁 watched, 1.9 s after click at 710,712">

165. 👁 watched, 2.1 s after click at 710,712<br>
   <img src="step-165.png" width="512" alt="step 165: 👁 watched, 2.1 s after click at 710,712">

166. 👁 watched, 2.3 s after click at 710,712<br>
   <img src="step-166.png" width="512" alt="step 166: 👁 watched, 2.3 s after click at 710,712">

167. 👁 watched, 2.5 s after click at 710,712<br>
   <img src="step-167.png" width="512" alt="step 167: 👁 watched, 2.5 s after click at 710,712">

168. 👁 watched, 2.7 s after click at 710,712<br>
   <img src="step-168.png" width="512" alt="step 168: 👁 watched, 2.7 s after click at 710,712">

169. 👁 watched, 2.9 s after click at 710,712<br>
   <img src="step-169.png" width="512" alt="step 169: 👁 watched, 2.9 s after click at 710,712">

170. 👁 watched, 3.1 s after click at 710,712<br>
   <img src="step-170.png" width="512" alt="step 170: 👁 watched, 3.1 s after click at 710,712">

171. 👁 watched, click at 252,163<br>
   <img src="step-171.png" width="512" alt="step 171: 👁 watched, click at 252,163">

172. 👁 watched, 0.6 s after click at 252,163<br>
   <img src="step-172.png" width="512" alt="step 172: 👁 watched, 0.6 s after click at 252,163">

173. 👁 watched, 1.1 s after click at 252,163<br>
   <img src="step-173.png" width="512" alt="step 173: 👁 watched, 1.1 s after click at 252,163">

174. 👁 watched, 1.6 s after click at 252,163<br>
   <img src="step-174.png" width="512" alt="step 174: 👁 watched, 1.6 s after click at 252,163">

175. 👁 watched, 2.1 s after click at 252,163<br>
   <img src="step-175.png" width="512" alt="step 175: 👁 watched, 2.1 s after click at 252,163">

176. 👁 watched, 2.6 s after click at 252,163<br>
   <img src="step-176.png" width="512" alt="step 176: 👁 watched, 2.6 s after click at 252,163">

177. 👁 watched, wait 11 s<br>
   <img src="step-177.png" width="512" alt="step 177: 👁 watched, wait 11 s">

178. after: click at 252,163<br>
   <img src="step-178.png" width="512" alt="step 178: after: click at 252,163">

179. 👁 watched, 0.3 s after double-click at 252,163<br>
   <img src="step-179.png" width="512" alt="step 179: 👁 watched, 0.3 s after double-click at 252,163">

180. 👁 watched, 0.6 s after double-click at 252,163<br>
   <img src="step-180.png" width="512" alt="step 180: 👁 watched, 0.6 s after double-click at 252,163">

181. 👁 watched, 0.8 s after double-click at 252,163<br>
   <img src="step-181.png" width="512" alt="step 181: 👁 watched, 0.8 s after double-click at 252,163">

182. 👁 watched, 1.1 s after double-click at 252,163<br>
   <img src="step-182.png" width="512" alt="step 182: 👁 watched, 1.1 s after double-click at 252,163">

183. 👁 watched, 1.3 s after double-click at 252,163<br>
   <img src="step-183.png" width="512" alt="step 183: 👁 watched, 1.3 s after double-click at 252,163">

184. 👁 watched, 1.6 s after double-click at 252,163<br>
   <img src="step-184.png" width="512" alt="step 184: 👁 watched, 1.6 s after double-click at 252,163">

185. 👁 watched, 1.8 s after double-click at 252,163<br>
   <img src="step-185.png" width="512" alt="step 185: 👁 watched, 1.8 s after double-click at 252,163">

186. 👁 watched, 2.1 s after double-click at 252,163<br>
   <img src="step-186.png" width="512" alt="step 186: 👁 watched, 2.1 s after double-click at 252,163">

187. 👁 watched, 2.3 s after double-click at 252,163<br>
   <img src="step-187.png" width="512" alt="step 187: 👁 watched, 2.3 s after double-click at 252,163">

188. 👁 watched, 2.6 s after double-click at 252,163<br>
   <img src="step-188.png" width="512" alt="step 188: 👁 watched, 2.6 s after double-click at 252,163">

189. 👁 watched, 2.8 s after double-click at 252,163<br>
   <img src="step-189.png" width="512" alt="step 189: 👁 watched, 2.8 s after double-click at 252,163">

190. 👁 watched, 3.1 s after double-click at 252,163<br>
   <img src="step-190.png" width="512" alt="step 190: 👁 watched, 3.1 s after double-click at 252,163">

191. 👁 watched, 3.3 s after double-click at 252,163<br>
   <img src="step-191.png" width="512" alt="step 191: 👁 watched, 3.3 s after double-click at 252,163">

192. 👁 watched, 3.6 s after double-click at 252,163<br>
   <img src="step-192.png" width="512" alt="step 192: 👁 watched, 3.6 s after double-click at 252,163">

193. 👁 watched, 3.8 s after double-click at 252,163<br>
   <img src="step-193.png" width="512" alt="step 193: 👁 watched, 3.8 s after double-click at 252,163">

194. 👁 watched, 4.1 s after double-click at 252,163<br>
   <img src="step-194.png" width="512" alt="step 194: 👁 watched, 4.1 s after double-click at 252,163">

**The screen it ended on**, after: double-click at 252,163

<img src="final.png" width="512" alt="a second tap within two seconds changes nothing: the final screen">
