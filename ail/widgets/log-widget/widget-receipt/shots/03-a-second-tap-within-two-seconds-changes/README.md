# WidgetReceipt · a second tap within two seconds changes nothing

❌ **Does not hold.** not decided after 60 actions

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

- nothing typed or made beyond what the steps below show

**Steps** (284)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 0.6 s after double-click at 252,165<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 0.6 s after double-click at 252,165">

3. 👁 watched, 1.1 s after double-click at 252,165<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.1 s after double-click at 252,165">

4. 👁 watched, 1.6 s after double-click at 252,165<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.6 s after double-click at 252,165">

5. 👁 watched, 2.1 s after double-click at 252,165<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 2.1 s after double-click at 252,165">

6. 👁 watched, 2.6 s after double-click at 252,165<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.6 s after double-click at 252,165">

7. 👁 watched, 3.1 s after double-click at 252,165<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 3.1 s after double-click at 252,165">

8. 👁 watched, 3.6 s after double-click at 252,165<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 3.6 s after double-click at 252,165">

9. 👁 watched, 4.1 s after double-click at 252,165<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 4.1 s after double-click at 252,165">

10. 👁 watched, 4.6 s after double-click at 252,165<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 4.6 s after double-click at 252,165">

11. 👁 watched, 5.1 s after double-click at 252,165<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 5.1 s after double-click at 252,165">

12. 👁 watched, 5.6 s after double-click at 252,165<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 5.6 s after double-click at 252,165">

13. 👁 watched, click at 252,165<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 252,165">

14. 👁 watched, 0.6 s after click at 252,165<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after click at 252,165">

15. 👁 watched, 1.1 s after click at 252,165<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 252,165">

16. 👁 watched, 1.6 s after click at 252,165<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.6 s after click at 252,165">

17. 👁 watched, 2.1 s after click at 252,165<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.1 s after click at 252,165">

18. 👁 watched, 2.6 s after click at 252,165<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 2.6 s after click at 252,165">

19. 👁 watched, double-click at 252,165<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, double-click at 252,165">

20. 👁 watched, 0.3 s after double-click at 252,165<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 0.3 s after double-click at 252,165">

21. 👁 watched, 0.6 s after double-click at 252,165<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.6 s after double-click at 252,165">

22. 👁 watched, 0.8 s after double-click at 252,165<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.8 s after double-click at 252,165">

23. 👁 watched, 1.1 s after double-click at 252,165<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.1 s after double-click at 252,165">

24. 👁 watched, 1.3 s after double-click at 252,165<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.3 s after double-click at 252,165">

25. 👁 watched, 1.6 s after double-click at 252,165<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.6 s after double-click at 252,165">

26. 👁 watched, 1.8 s after double-click at 252,165<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.8 s after double-click at 252,165">

27. 👁 watched, 2.1 s after double-click at 252,165<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 2.1 s after double-click at 252,165">

28. 👁 watched, 2.3 s after double-click at 252,165<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 2.3 s after double-click at 252,165">

29. 👁 watched, 2.6 s after double-click at 252,165<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 2.6 s after double-click at 252,165">

30. 👁 watched, 2.8 s after double-click at 252,165<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 2.8 s after double-click at 252,165">

31. 👁 watched, 3.1 s after double-click at 252,165<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 3.1 s after double-click at 252,165">

32. 👁 watched, 3.3 s after double-click at 252,165<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 3.3 s after double-click at 252,165">

33. 👁 watched, 3.6 s after double-click at 252,165<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 3.6 s after double-click at 252,165">

34. 👁 watched, 3.8 s after double-click at 252,165<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 3.8 s after double-click at 252,165">

35. 👁 watched, click at 264,82<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, click at 264,82">

36. 👁 watched, 0.6 s after click at 264,82<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 0.6 s after click at 264,82">

37. 👁 watched, 1.1 s after click at 264,82<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 1.1 s after click at 264,82">

38. 👁 watched, 1.6 s after click at 264,82<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 1.6 s after click at 264,82">

39. 👁 watched, 2.1 s after click at 264,82<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 2.1 s after click at 264,82">

40. 👁 watched, 2.6 s after click at 264,82<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 2.6 s after click at 264,82">

41. 👁 watched, click at 60,615<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, click at 60,615">

42. after: double-click at 252,165<br>
   <img src="step-42.png" width="512" alt="step 42: after: double-click at 252,165">

43. after: click at 160,712<br>
   <img src="step-43.png" width="512" alt="step 43: after: click at 160,712">

44. 👁 watched, 0.6 s after click at 252,165<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 0.6 s after click at 252,165">

45. 👁 watched, 1.1 s after click at 252,165<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 1.1 s after click at 252,165">

46. 👁 watched, 1.6 s after click at 252,165<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 1.6 s after click at 252,165">

47. 👁 watched, 2.1 s after click at 252,165<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 2.1 s after click at 252,165">

48. 👁 watched, 2.6 s after click at 252,165<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 2.6 s after click at 252,165">

49. 👁 watched, 3.1 s after click at 252,165<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 3.1 s after click at 252,165">

50. 👁 watched, 3.6 s after click at 252,165<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 3.6 s after click at 252,165">

51. 👁 watched, click at 252,165<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, click at 252,165">

52. after: click at 252,165<br>
   <img src="step-52.png" width="512" alt="step 52: after: click at 252,165">

53. 👁 watched, 0.3 s after click at 252,165<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 0.3 s after click at 252,165">

54. 👁 watched, 0.6 s after click at 252,165<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 0.6 s after click at 252,165">

55. 👁 watched, 0.8 s after click at 252,165<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 0.8 s after click at 252,165">

56. 👁 watched, 1.1 s after click at 252,165<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 1.1 s after click at 252,165">

57. 👁 watched, 1.3 s after click at 252,165<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 1.3 s after click at 252,165">

58. 👁 watched, 1.6 s after click at 252,165<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 1.6 s after click at 252,165">

59. 👁 watched, 1.8 s after click at 252,165<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 1.8 s after click at 252,165">

60. 👁 watched, 2.1 s after click at 252,165<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 2.1 s after click at 252,165">

61. 👁 watched, 2.3 s after click at 252,165<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 2.3 s after click at 252,165">

62. 👁 watched, 2.6 s after click at 252,165<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 2.6 s after click at 252,165">

63. 👁 watched, 2.8 s after click at 252,165<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, 2.8 s after click at 252,165">

64. 👁 watched, 3.1 s after click at 252,165<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, 3.1 s after click at 252,165">

65. 👁 watched, 3.3 s after click at 252,165<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 3.3 s after click at 252,165">

66. 👁 watched, 3.6 s after click at 252,165<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, 3.6 s after click at 252,165">

67. 👁 watched, 3.8 s after click at 252,165<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, 3.8 s after click at 252,165">

68. 👁 watched, double-click at 792,330<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, double-click at 792,330">

69. 👁 watched, 0.3 s after double-click at 792,330<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, 0.3 s after double-click at 792,330">

70. 👁 watched, 0.6 s after double-click at 792,330<br>
   <img src="step-70.png" width="512" alt="step 70: 👁 watched, 0.6 s after double-click at 792,330">

71. 👁 watched, 0.8 s after double-click at 792,330<br>
   <img src="step-71.png" width="512" alt="step 71: 👁 watched, 0.8 s after double-click at 792,330">

72. 👁 watched, 1.1 s after double-click at 792,330<br>
   <img src="step-72.png" width="512" alt="step 72: 👁 watched, 1.1 s after double-click at 792,330">

73. 👁 watched, 1.3 s after double-click at 792,330<br>
   <img src="step-73.png" width="512" alt="step 73: 👁 watched, 1.3 s after double-click at 792,330">

74. 👁 watched, 1.6 s after double-click at 792,330<br>
   <img src="step-74.png" width="512" alt="step 74: 👁 watched, 1.6 s after double-click at 792,330">

75. 👁 watched, 1.8 s after double-click at 792,330<br>
   <img src="step-75.png" width="512" alt="step 75: 👁 watched, 1.8 s after double-click at 792,330">

76. 👁 watched, 2.1 s after double-click at 792,330<br>
   <img src="step-76.png" width="512" alt="step 76: 👁 watched, 2.1 s after double-click at 792,330">

77. 👁 watched, 2.3 s after double-click at 792,330<br>
   <img src="step-77.png" width="512" alt="step 77: 👁 watched, 2.3 s after double-click at 792,330">

78. 👁 watched, 2.6 s after double-click at 792,330<br>
   <img src="step-78.png" width="512" alt="step 78: 👁 watched, 2.6 s after double-click at 792,330">

79. 👁 watched, 2.8 s after double-click at 792,330<br>
   <img src="step-79.png" width="512" alt="step 79: 👁 watched, 2.8 s after double-click at 792,330">

80. 👁 watched, 3.1 s after double-click at 792,330<br>
   <img src="step-80.png" width="512" alt="step 80: 👁 watched, 3.1 s after double-click at 792,330">

81. 👁 watched, 3.3 s after double-click at 792,330<br>
   <img src="step-81.png" width="512" alt="step 81: 👁 watched, 3.3 s after double-click at 792,330">

82. 👁 watched, 3.6 s after double-click at 792,330<br>
   <img src="step-82.png" width="512" alt="step 82: 👁 watched, 3.6 s after double-click at 792,330">

83. 👁 watched, 3.8 s after double-click at 792,330<br>
   <img src="step-83.png" width="512" alt="step 83: 👁 watched, 3.8 s after double-click at 792,330">

84. 👁 watched, click at 252,165<br>
   <img src="step-84.png" width="512" alt="step 84: 👁 watched, click at 252,165">

85. 👁 watched, 0.6 s after click at 252,165<br>
   <img src="step-85.png" width="512" alt="step 85: 👁 watched, 0.6 s after click at 252,165">

86. 👁 watched, 1.1 s after click at 252,165<br>
   <img src="step-86.png" width="512" alt="step 86: 👁 watched, 1.1 s after click at 252,165">

87. 👁 watched, 1.6 s after click at 252,165<br>
   <img src="step-87.png" width="512" alt="step 87: 👁 watched, 1.6 s after click at 252,165">

88. 👁 watched, 2.1 s after click at 252,165<br>
   <img src="step-88.png" width="512" alt="step 88: 👁 watched, 2.1 s after click at 252,165">

89. 👁 watched, 2.6 s after click at 252,165<br>
   <img src="step-89.png" width="512" alt="step 89: 👁 watched, 2.6 s after click at 252,165">

90. 👁 watched, click at 710,712<br>
   <img src="step-90.png" width="512" alt="step 90: 👁 watched, click at 710,712">

91. after: click at 252,165<br>
   <img src="step-91.png" width="512" alt="step 91: after: click at 252,165">

92. after: click at 710,712<br>
   <img src="step-92.png" width="512" alt="step 92: after: click at 710,712">

93. after: click at 830,712<br>
   <img src="step-93.png" width="512" alt="step 93: after: click at 830,712">

94. after: click at 830,712<br>
   <img src="step-94.png" width="512" alt="step 94: after: click at 830,712">

95. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-95.png" width="512" alt="step 95: 👁 watched, 0.6 s after click at 830,712">

96. 👁 watched, click at 830,712<br>
   <img src="step-96.png" width="512" alt="step 96: 👁 watched, click at 830,712">

97. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-97.png" width="512" alt="step 97: 👁 watched, 0.6 s after click at 830,712">

98. 👁 watched, click at 830,712<br>
   <img src="step-98.png" width="512" alt="step 98: 👁 watched, click at 830,712">

99. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-99.png" width="512" alt="step 99: 👁 watched, 0.6 s after click at 830,712">

100. 👁 watched, click at 830,712<br>
   <img src="step-100.png" width="512" alt="step 100: 👁 watched, click at 830,712">

101. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-101.png" width="512" alt="step 101: 👁 watched, 0.6 s after click at 830,712">

102. 👁 watched, click at 830,712<br>
   <img src="step-102.png" width="512" alt="step 102: 👁 watched, click at 830,712">

103. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-103.png" width="512" alt="step 103: 👁 watched, 0.6 s after click at 830,712">

104. 👁 watched, click at 830,712<br>
   <img src="step-104.png" width="512" alt="step 104: 👁 watched, click at 830,712">

105. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-105.png" width="512" alt="step 105: 👁 watched, 0.6 s after click at 830,712">

106. 👁 watched, click at 830,712<br>
   <img src="step-106.png" width="512" alt="step 106: 👁 watched, click at 830,712">

107. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-107.png" width="512" alt="step 107: 👁 watched, 0.6 s after click at 830,712">

108. 👁 watched, click at 830,712<br>
   <img src="step-108.png" width="512" alt="step 108: 👁 watched, click at 830,712">

109. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-109.png" width="512" alt="step 109: 👁 watched, 0.6 s after click at 830,712">

110. 👁 watched, click at 830,712<br>
   <img src="step-110.png" width="512" alt="step 110: 👁 watched, click at 830,712">

111. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-111.png" width="512" alt="step 111: 👁 watched, 0.6 s after click at 830,712">

112. 👁 watched, click at 710,712<br>
   <img src="step-112.png" width="512" alt="step 112: 👁 watched, click at 710,712">

113. 👁 watched, 0.3 s after click at 710,712<br>
   <img src="step-113.png" width="512" alt="step 113: 👁 watched, 0.3 s after click at 710,712">

114. 👁 watched, 0.6 s after click at 710,712<br>
   <img src="step-114.png" width="512" alt="step 114: 👁 watched, 0.6 s after click at 710,712">

115. 👁 watched, 0.8 s after click at 710,712<br>
   <img src="step-115.png" width="512" alt="step 115: 👁 watched, 0.8 s after click at 710,712">

116. 👁 watched, 1.1 s after click at 710,712<br>
   <img src="step-116.png" width="512" alt="step 116: 👁 watched, 1.1 s after click at 710,712">

117. 👁 watched, 1.3 s after click at 710,712<br>
   <img src="step-117.png" width="512" alt="step 117: 👁 watched, 1.3 s after click at 710,712">

118. 👁 watched, 1.6 s after click at 710,712<br>
   <img src="step-118.png" width="512" alt="step 118: 👁 watched, 1.6 s after click at 710,712">

119. 👁 watched, 1.8 s after click at 710,712<br>
   <img src="step-119.png" width="512" alt="step 119: 👁 watched, 1.8 s after click at 710,712">

120. 👁 watched, 2.1 s after click at 710,712<br>
   <img src="step-120.png" width="512" alt="step 120: 👁 watched, 2.1 s after click at 710,712">

121. 👁 watched, 2.3 s after click at 710,712<br>
   <img src="step-121.png" width="512" alt="step 121: 👁 watched, 2.3 s after click at 710,712">

122. 👁 watched, 2.6 s after click at 710,712<br>
   <img src="step-122.png" width="512" alt="step 122: 👁 watched, 2.6 s after click at 710,712">

123. 👁 watched, 2.8 s after click at 710,712<br>
   <img src="step-123.png" width="512" alt="step 123: 👁 watched, 2.8 s after click at 710,712">

124. 👁 watched, 3.1 s after click at 710,712<br>
   <img src="step-124.png" width="512" alt="step 124: 👁 watched, 3.1 s after click at 710,712">

125. 👁 watched, 3.3 s after click at 710,712<br>
   <img src="step-125.png" width="512" alt="step 125: 👁 watched, 3.3 s after click at 710,712">

126. 👁 watched, 3.6 s after click at 710,712<br>
   <img src="step-126.png" width="512" alt="step 126: 👁 watched, 3.6 s after click at 710,712">

127. 👁 watched, 3.8 s after click at 710,712<br>
   <img src="step-127.png" width="512" alt="step 127: 👁 watched, 3.8 s after click at 710,712">

128. 👁 watched, click at 252,165<br>
   <img src="step-128.png" width="512" alt="step 128: 👁 watched, click at 252,165">

129. 👁 watched, 0.6 s after click at 252,165<br>
   <img src="step-129.png" width="512" alt="step 129: 👁 watched, 0.6 s after click at 252,165">

130. 👁 watched, 1.1 s after click at 252,165<br>
   <img src="step-130.png" width="512" alt="step 130: 👁 watched, 1.1 s after click at 252,165">

131. 👁 watched, 1.6 s after click at 252,165<br>
   <img src="step-131.png" width="512" alt="step 131: 👁 watched, 1.6 s after click at 252,165">

132. 👁 watched, 2.1 s after click at 252,165<br>
   <img src="step-132.png" width="512" alt="step 132: 👁 watched, 2.1 s after click at 252,165">

133. 👁 watched, 2.6 s after click at 252,165<br>
   <img src="step-133.png" width="512" alt="step 133: 👁 watched, 2.6 s after click at 252,165">

134. 👁 watched, 3.1 s after click at 252,165<br>
   <img src="step-134.png" width="512" alt="step 134: 👁 watched, 3.1 s after click at 252,165">

135. 👁 watched, click at 710,712<br>
   <img src="step-135.png" width="512" alt="step 135: 👁 watched, click at 710,712">

136. after: click at 830,712<br>
   <img src="step-136.png" width="512" alt="step 136: after: click at 830,712">

137. after: click at 830,712<br>
   <img src="step-137.png" width="512" alt="step 137: after: click at 830,712">

138. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-138.png" width="512" alt="step 138: 👁 watched, 0.6 s after click at 830,712">

139. 👁 watched, click at 830,712<br>
   <img src="step-139.png" width="512" alt="step 139: 👁 watched, click at 830,712">

140. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-140.png" width="512" alt="step 140: 👁 watched, 0.6 s after click at 830,712">

141. 👁 watched, 1.1 s after click at 830,712<br>
   <img src="step-141.png" width="512" alt="step 141: 👁 watched, 1.1 s after click at 830,712">

142. after: click at 830,712<br>
   <img src="step-142.png" width="512" alt="step 142: after: click at 830,712">

143. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-143.png" width="512" alt="step 143: 👁 watched, 0.6 s after click at 830,712">

144. 👁 watched, click at 830,712<br>
   <img src="step-144.png" width="512" alt="step 144: 👁 watched, click at 830,712">

145. 👁 watched, 0.7 s after click at 830,712<br>
   <img src="step-145.png" width="512" alt="step 145: 👁 watched, 0.7 s after click at 830,712">

146. 👁 watched, click at 830,712<br>
   <img src="step-146.png" width="512" alt="step 146: 👁 watched, click at 830,712">

147. 👁 watched, 0.7 s after click at 830,712<br>
   <img src="step-147.png" width="512" alt="step 147: 👁 watched, 0.7 s after click at 830,712">

148. 👁 watched, double-click at 830,712<br>
   <img src="step-148.png" width="512" alt="step 148: 👁 watched, double-click at 830,712">

149. 👁 watched, 0.6 s after double-click at 830,712<br>
   <img src="step-149.png" width="512" alt="step 149: 👁 watched, 0.6 s after double-click at 830,712">

150. 👁 watched, 1.1 s after double-click at 830,712<br>
   <img src="step-150.png" width="512" alt="step 150: 👁 watched, 1.1 s after double-click at 830,712">

151. 👁 watched, 1.6 s after double-click at 830,712<br>
   <img src="step-151.png" width="512" alt="step 151: 👁 watched, 1.6 s after double-click at 830,712">

152. 👁 watched, click at 710,712<br>
   <img src="step-152.png" width="512" alt="step 152: 👁 watched, click at 710,712">

153. 👁 watched, 0.6 s after click at 710,712<br>
   <img src="step-153.png" width="512" alt="step 153: 👁 watched, 0.6 s after click at 710,712">

154. 👁 watched, 1.1 s after click at 710,712<br>
   <img src="step-154.png" width="512" alt="step 154: 👁 watched, 1.1 s after click at 710,712">

155. 👁 watched, 1.6 s after click at 710,712<br>
   <img src="step-155.png" width="512" alt="step 155: 👁 watched, 1.6 s after click at 710,712">

156. 👁 watched, 2.1 s after click at 710,712<br>
   <img src="step-156.png" width="512" alt="step 156: 👁 watched, 2.1 s after click at 710,712">

157. 👁 watched, 2.6 s after click at 710,712<br>
   <img src="step-157.png" width="512" alt="step 157: 👁 watched, 2.6 s after click at 710,712">

158. 👁 watched, 3.1 s after click at 710,712<br>
   <img src="step-158.png" width="512" alt="step 158: 👁 watched, 3.1 s after click at 710,712">

159. 👁 watched, 3.6 s after click at 710,712<br>
   <img src="step-159.png" width="512" alt="step 159: 👁 watched, 3.6 s after click at 710,712">

160. 👁 watched, click at 710,712<br>
   <img src="step-160.png" width="512" alt="step 160: 👁 watched, click at 710,712">

161. 👁 watched, 0.6 s after click at 710,712<br>
   <img src="step-161.png" width="512" alt="step 161: 👁 watched, 0.6 s after click at 710,712">

162. 👁 watched, 1.1 s after click at 710,712<br>
   <img src="step-162.png" width="512" alt="step 162: 👁 watched, 1.1 s after click at 710,712">

163. 👁 watched, 1.6 s after click at 710,712<br>
   <img src="step-163.png" width="512" alt="step 163: 👁 watched, 1.6 s after click at 710,712">

164. 👁 watched, 2.1 s after click at 710,712<br>
   <img src="step-164.png" width="512" alt="step 164: 👁 watched, 2.1 s after click at 710,712">

165. 👁 watched, 2.6 s after click at 710,712<br>
   <img src="step-165.png" width="512" alt="step 165: 👁 watched, 2.6 s after click at 710,712">

166. 👁 watched, 3.1 s after click at 710,712<br>
   <img src="step-166.png" width="512" alt="step 166: 👁 watched, 3.1 s after click at 710,712">

167. 👁 watched, 3.6 s after click at 710,712<br>
   <img src="step-167.png" width="512" alt="step 167: 👁 watched, 3.6 s after click at 710,712">

168. 👁 watched, double-click at 160,674<br>
   <img src="step-168.png" width="512" alt="step 168: 👁 watched, double-click at 160,674">

169. 👁 watched, 0.3 s after double-click at 160,674<br>
   <img src="step-169.png" width="512" alt="step 169: 👁 watched, 0.3 s after double-click at 160,674">

170. 👁 watched, 0.6 s after double-click at 160,674<br>
   <img src="step-170.png" width="512" alt="step 170: 👁 watched, 0.6 s after double-click at 160,674">

171. 👁 watched, 0.8 s after double-click at 160,674<br>
   <img src="step-171.png" width="512" alt="step 171: 👁 watched, 0.8 s after double-click at 160,674">

172. 👁 watched, 1.1 s after double-click at 160,674<br>
   <img src="step-172.png" width="512" alt="step 172: 👁 watched, 1.1 s after double-click at 160,674">

173. 👁 watched, 1.3 s after double-click at 160,674<br>
   <img src="step-173.png" width="512" alt="step 173: 👁 watched, 1.3 s after double-click at 160,674">

174. 👁 watched, 1.6 s after double-click at 160,674<br>
   <img src="step-174.png" width="512" alt="step 174: 👁 watched, 1.6 s after double-click at 160,674">

175. 👁 watched, 1.8 s after double-click at 160,674<br>
   <img src="step-175.png" width="512" alt="step 175: 👁 watched, 1.8 s after double-click at 160,674">

176. 👁 watched, 2.1 s after double-click at 160,674<br>
   <img src="step-176.png" width="512" alt="step 176: 👁 watched, 2.1 s after double-click at 160,674">

177. 👁 watched, 2.3 s after double-click at 160,674<br>
   <img src="step-177.png" width="512" alt="step 177: 👁 watched, 2.3 s after double-click at 160,674">

178. 👁 watched, 2.6 s after double-click at 160,674<br>
   <img src="step-178.png" width="512" alt="step 178: 👁 watched, 2.6 s after double-click at 160,674">

179. 👁 watched, 2.8 s after double-click at 160,674<br>
   <img src="step-179.png" width="512" alt="step 179: 👁 watched, 2.8 s after double-click at 160,674">

180. 👁 watched, 3.1 s after double-click at 160,674<br>
   <img src="step-180.png" width="512" alt="step 180: 👁 watched, 3.1 s after double-click at 160,674">

181. 👁 watched, 3.3 s after double-click at 160,674<br>
   <img src="step-181.png" width="512" alt="step 181: 👁 watched, 3.3 s after double-click at 160,674">

182. 👁 watched, 3.6 s after double-click at 160,674<br>
   <img src="step-182.png" width="512" alt="step 182: 👁 watched, 3.6 s after double-click at 160,674">

183. 👁 watched, 3.8 s after double-click at 160,674<br>
   <img src="step-183.png" width="512" alt="step 183: 👁 watched, 3.8 s after double-click at 160,674">

184. 👁 watched, click at 252,165<br>
   <img src="step-184.png" width="512" alt="step 184: 👁 watched, click at 252,165">

185. 👁 watched, 0.6 s after click at 252,165<br>
   <img src="step-185.png" width="512" alt="step 185: 👁 watched, 0.6 s after click at 252,165">

186. 👁 watched, 1.1 s after click at 252,165<br>
   <img src="step-186.png" width="512" alt="step 186: 👁 watched, 1.1 s after click at 252,165">

187. 👁 watched, 1.6 s after click at 252,165<br>
   <img src="step-187.png" width="512" alt="step 187: 👁 watched, 1.6 s after click at 252,165">

188. 👁 watched, 2.1 s after click at 252,165<br>
   <img src="step-188.png" width="512" alt="step 188: 👁 watched, 2.1 s after click at 252,165">

189. 👁 watched, 2.6 s after click at 252,165<br>
   <img src="step-189.png" width="512" alt="step 189: 👁 watched, 2.6 s after click at 252,165">

190. 👁 watched, double-click at 710,712<br>
   <img src="step-190.png" width="512" alt="step 190: 👁 watched, double-click at 710,712">

191. after: click at 830,712<br>
   <img src="step-191.png" width="512" alt="step 191: after: click at 830,712">

192. after: click at 830,712<br>
   <img src="step-192.png" width="512" alt="step 192: after: click at 830,712">

193. after: click at 830,712<br>
   <img src="step-193.png" width="512" alt="step 193: after: click at 830,712">

194. 👁 watched, 0.3 s after click at 710,712<br>
   <img src="step-194.png" width="512" alt="step 194: 👁 watched, 0.3 s after click at 710,712">

195. 👁 watched, 0.6 s after click at 710,712<br>
   <img src="step-195.png" width="512" alt="step 195: 👁 watched, 0.6 s after click at 710,712">

196. 👁 watched, 0.8 s after click at 710,712<br>
   <img src="step-196.png" width="512" alt="step 196: 👁 watched, 0.8 s after click at 710,712">

197. 👁 watched, 1.1 s after click at 710,712<br>
   <img src="step-197.png" width="512" alt="step 197: 👁 watched, 1.1 s after click at 710,712">

198. 👁 watched, 1.3 s after click at 710,712<br>
   <img src="step-198.png" width="512" alt="step 198: 👁 watched, 1.3 s after click at 710,712">

199. 👁 watched, 1.6 s after click at 710,712<br>
   <img src="step-199.png" width="512" alt="step 199: 👁 watched, 1.6 s after click at 710,712">

200. 👁 watched, 1.8 s after click at 710,712<br>
   <img src="step-200.png" width="512" alt="step 200: 👁 watched, 1.8 s after click at 710,712">

201. 👁 watched, 2.1 s after click at 710,712<br>
   <img src="step-201.png" width="512" alt="step 201: 👁 watched, 2.1 s after click at 710,712">

202. 👁 watched, 2.3 s after click at 710,712<br>
   <img src="step-202.png" width="512" alt="step 202: 👁 watched, 2.3 s after click at 710,712">

203. 👁 watched, 2.6 s after click at 710,712<br>
   <img src="step-203.png" width="512" alt="step 203: 👁 watched, 2.6 s after click at 710,712">

204. 👁 watched, 2.8 s after click at 710,712<br>
   <img src="step-204.png" width="512" alt="step 204: 👁 watched, 2.8 s after click at 710,712">

205. 👁 watched, 3.1 s after click at 710,712<br>
   <img src="step-205.png" width="512" alt="step 205: 👁 watched, 3.1 s after click at 710,712">

206. 👁 watched, 3.3 s after click at 710,712<br>
   <img src="step-206.png" width="512" alt="step 206: 👁 watched, 3.3 s after click at 710,712">

207. 👁 watched, 3.6 s after click at 710,712<br>
   <img src="step-207.png" width="512" alt="step 207: 👁 watched, 3.6 s after click at 710,712">

208. 👁 watched, 3.8 s after click at 710,712<br>
   <img src="step-208.png" width="512" alt="step 208: 👁 watched, 3.8 s after click at 710,712">

209. 👁 watched, double-click at 225,303<br>
   <img src="step-209.png" width="512" alt="step 209: 👁 watched, double-click at 225,303">

210. 👁 watched, 0.3 s after double-click at 225,303<br>
   <img src="step-210.png" width="512" alt="step 210: 👁 watched, 0.3 s after double-click at 225,303">

211. 👁 watched, 0.6 s after double-click at 225,303<br>
   <img src="step-211.png" width="512" alt="step 211: 👁 watched, 0.6 s after double-click at 225,303">

212. 👁 watched, 0.8 s after double-click at 225,303<br>
   <img src="step-212.png" width="512" alt="step 212: 👁 watched, 0.8 s after double-click at 225,303">

213. 👁 watched, 1.1 s after double-click at 225,303<br>
   <img src="step-213.png" width="512" alt="step 213: 👁 watched, 1.1 s after double-click at 225,303">

214. 👁 watched, 1.3 s after double-click at 225,303<br>
   <img src="step-214.png" width="512" alt="step 214: 👁 watched, 1.3 s after double-click at 225,303">

215. 👁 watched, 1.6 s after double-click at 225,303<br>
   <img src="step-215.png" width="512" alt="step 215: 👁 watched, 1.6 s after double-click at 225,303">

216. 👁 watched, 1.8 s after double-click at 225,303<br>
   <img src="step-216.png" width="512" alt="step 216: 👁 watched, 1.8 s after double-click at 225,303">

217. 👁 watched, 2.1 s after double-click at 225,303<br>
   <img src="step-217.png" width="512" alt="step 217: 👁 watched, 2.1 s after double-click at 225,303">

218. 👁 watched, 2.3 s after double-click at 225,303<br>
   <img src="step-218.png" width="512" alt="step 218: 👁 watched, 2.3 s after double-click at 225,303">

219. 👁 watched, 2.6 s after double-click at 225,303<br>
   <img src="step-219.png" width="512" alt="step 219: 👁 watched, 2.6 s after double-click at 225,303">

220. 👁 watched, 2.8 s after double-click at 225,303<br>
   <img src="step-220.png" width="512" alt="step 220: 👁 watched, 2.8 s after double-click at 225,303">

221. 👁 watched, 3.1 s after double-click at 225,303<br>
   <img src="step-221.png" width="512" alt="step 221: 👁 watched, 3.1 s after double-click at 225,303">

222. 👁 watched, 3.3 s after double-click at 225,303<br>
   <img src="step-222.png" width="512" alt="step 222: 👁 watched, 3.3 s after double-click at 225,303">

223. 👁 watched, 3.6 s after double-click at 225,303<br>
   <img src="step-223.png" width="512" alt="step 223: 👁 watched, 3.6 s after double-click at 225,303">

224. 👁 watched, 3.8 s after double-click at 225,303<br>
   <img src="step-224.png" width="512" alt="step 224: 👁 watched, 3.8 s after double-click at 225,303">

225. 👁 watched, 4.1 s after double-click at 225,303<br>
   <img src="step-225.png" width="512" alt="step 225: 👁 watched, 4.1 s after double-click at 225,303">

226. after: click at 710,712<br>
   <img src="step-226.png" width="512" alt="step 226: after: click at 710,712">

227. 👁 watched, 0.3 s after double-click at 225,303<br>
   <img src="step-227.png" width="512" alt="step 227: 👁 watched, 0.3 s after double-click at 225,303">

228. 👁 watched, 0.6 s after double-click at 225,303<br>
   <img src="step-228.png" width="512" alt="step 228: 👁 watched, 0.6 s after double-click at 225,303">

229. 👁 watched, 0.8 s after double-click at 225,303<br>
   <img src="step-229.png" width="512" alt="step 229: 👁 watched, 0.8 s after double-click at 225,303">

230. 👁 watched, 1.1 s after double-click at 225,303<br>
   <img src="step-230.png" width="512" alt="step 230: 👁 watched, 1.1 s after double-click at 225,303">

231. 👁 watched, 1.3 s after double-click at 225,303<br>
   <img src="step-231.png" width="512" alt="step 231: 👁 watched, 1.3 s after double-click at 225,303">

232. 👁 watched, 1.6 s after double-click at 225,303<br>
   <img src="step-232.png" width="512" alt="step 232: 👁 watched, 1.6 s after double-click at 225,303">

233. 👁 watched, 1.8 s after double-click at 225,303<br>
   <img src="step-233.png" width="512" alt="step 233: 👁 watched, 1.8 s after double-click at 225,303">

234. 👁 watched, 2.1 s after double-click at 225,303<br>
   <img src="step-234.png" width="512" alt="step 234: 👁 watched, 2.1 s after double-click at 225,303">

235. 👁 watched, 2.3 s after double-click at 225,303<br>
   <img src="step-235.png" width="512" alt="step 235: 👁 watched, 2.3 s after double-click at 225,303">

236. 👁 watched, 2.6 s after double-click at 225,303<br>
   <img src="step-236.png" width="512" alt="step 236: 👁 watched, 2.6 s after double-click at 225,303">

237. 👁 watched, 2.8 s after double-click at 225,303<br>
   <img src="step-237.png" width="512" alt="step 237: 👁 watched, 2.8 s after double-click at 225,303">

238. 👁 watched, 3.1 s after double-click at 225,303<br>
   <img src="step-238.png" width="512" alt="step 238: 👁 watched, 3.1 s after double-click at 225,303">

239. 👁 watched, 3.3 s after double-click at 225,303<br>
   <img src="step-239.png" width="512" alt="step 239: 👁 watched, 3.3 s after double-click at 225,303">

240. 👁 watched, 3.6 s after double-click at 225,303<br>
   <img src="step-240.png" width="512" alt="step 240: 👁 watched, 3.6 s after double-click at 225,303">

241. 👁 watched, 3.8 s after double-click at 225,303<br>
   <img src="step-241.png" width="512" alt="step 241: 👁 watched, 3.8 s after double-click at 225,303">

242. 👁 watched, double-click at 225,303<br>
   <img src="step-242.png" width="512" alt="step 242: 👁 watched, double-click at 225,303">

243. 👁 watched, 0.3 s after double-click at 225,303<br>
   <img src="step-243.png" width="512" alt="step 243: 👁 watched, 0.3 s after double-click at 225,303">

244. 👁 watched, 0.6 s after double-click at 225,303<br>
   <img src="step-244.png" width="512" alt="step 244: 👁 watched, 0.6 s after double-click at 225,303">

245. 👁 watched, 0.8 s after double-click at 225,303<br>
   <img src="step-245.png" width="512" alt="step 245: 👁 watched, 0.8 s after double-click at 225,303">

246. 👁 watched, 1.1 s after double-click at 225,303<br>
   <img src="step-246.png" width="512" alt="step 246: 👁 watched, 1.1 s after double-click at 225,303">

247. 👁 watched, 1.3 s after double-click at 225,303<br>
   <img src="step-247.png" width="512" alt="step 247: 👁 watched, 1.3 s after double-click at 225,303">

248. 👁 watched, 1.6 s after double-click at 225,303<br>
   <img src="step-248.png" width="512" alt="step 248: 👁 watched, 1.6 s after double-click at 225,303">

249. 👁 watched, 1.8 s after double-click at 225,303<br>
   <img src="step-249.png" width="512" alt="step 249: 👁 watched, 1.8 s after double-click at 225,303">

250. 👁 watched, 2.1 s after double-click at 225,303<br>
   <img src="step-250.png" width="512" alt="step 250: 👁 watched, 2.1 s after double-click at 225,303">

251. 👁 watched, 2.3 s after double-click at 225,303<br>
   <img src="step-251.png" width="512" alt="step 251: 👁 watched, 2.3 s after double-click at 225,303">

252. 👁 watched, 2.6 s after double-click at 225,303<br>
   <img src="step-252.png" width="512" alt="step 252: 👁 watched, 2.6 s after double-click at 225,303">

253. 👁 watched, 2.8 s after double-click at 225,303<br>
   <img src="step-253.png" width="512" alt="step 253: 👁 watched, 2.8 s after double-click at 225,303">

254. 👁 watched, 3.1 s after double-click at 225,303<br>
   <img src="step-254.png" width="512" alt="step 254: 👁 watched, 3.1 s after double-click at 225,303">

255. 👁 watched, 3.3 s after double-click at 225,303<br>
   <img src="step-255.png" width="512" alt="step 255: 👁 watched, 3.3 s after double-click at 225,303">

256. 👁 watched, 3.6 s after double-click at 225,303<br>
   <img src="step-256.png" width="512" alt="step 256: 👁 watched, 3.6 s after double-click at 225,303">

257. 👁 watched, 3.8 s after double-click at 225,303<br>
   <img src="step-257.png" width="512" alt="step 257: 👁 watched, 3.8 s after double-click at 225,303">

258. 👁 watched, double-click at 225,303<br>
   <img src="step-258.png" width="512" alt="step 258: 👁 watched, double-click at 225,303">

259. 👁 watched, 0.3 s after double-click at 225,303<br>
   <img src="step-259.png" width="512" alt="step 259: 👁 watched, 0.3 s after double-click at 225,303">

260. 👁 watched, 0.6 s after double-click at 225,303<br>
   <img src="step-260.png" width="512" alt="step 260: 👁 watched, 0.6 s after double-click at 225,303">

261. 👁 watched, 0.8 s after double-click at 225,303<br>
   <img src="step-261.png" width="512" alt="step 261: 👁 watched, 0.8 s after double-click at 225,303">

262. 👁 watched, 1.1 s after double-click at 225,303<br>
   <img src="step-262.png" width="512" alt="step 262: 👁 watched, 1.1 s after double-click at 225,303">

263. 👁 watched, 1.3 s after double-click at 225,303<br>
   <img src="step-263.png" width="512" alt="step 263: 👁 watched, 1.3 s after double-click at 225,303">

264. 👁 watched, 1.6 s after double-click at 225,303<br>
   <img src="step-264.png" width="512" alt="step 264: 👁 watched, 1.6 s after double-click at 225,303">

265. 👁 watched, 1.8 s after double-click at 225,303<br>
   <img src="step-265.png" width="512" alt="step 265: 👁 watched, 1.8 s after double-click at 225,303">

266. 👁 watched, 2.1 s after double-click at 225,303<br>
   <img src="step-266.png" width="512" alt="step 266: 👁 watched, 2.1 s after double-click at 225,303">

267. 👁 watched, 2.3 s after double-click at 225,303<br>
   <img src="step-267.png" width="512" alt="step 267: 👁 watched, 2.3 s after double-click at 225,303">

268. 👁 watched, 2.6 s after double-click at 225,303<br>
   <img src="step-268.png" width="512" alt="step 268: 👁 watched, 2.6 s after double-click at 225,303">

269. 👁 watched, 2.8 s after double-click at 225,303<br>
   <img src="step-269.png" width="512" alt="step 269: 👁 watched, 2.8 s after double-click at 225,303">

270. 👁 watched, 3.1 s after double-click at 225,303<br>
   <img src="step-270.png" width="512" alt="step 270: 👁 watched, 3.1 s after double-click at 225,303">

271. 👁 watched, 3.3 s after double-click at 225,303<br>
   <img src="step-271.png" width="512" alt="step 271: 👁 watched, 3.3 s after double-click at 225,303">

272. 👁 watched, 3.6 s after double-click at 225,303<br>
   <img src="step-272.png" width="512" alt="step 272: 👁 watched, 3.6 s after double-click at 225,303">

273. 👁 watched, 3.8 s after double-click at 225,303<br>
   <img src="step-273.png" width="512" alt="step 273: 👁 watched, 3.8 s after double-click at 225,303">

274. 👁 watched, click at 252,165<br>
   <img src="step-274.png" width="512" alt="step 274: 👁 watched, click at 252,165">

275. 👁 watched, 0.6 s after click at 252,165<br>
   <img src="step-275.png" width="512" alt="step 275: 👁 watched, 0.6 s after click at 252,165">

276. 👁 watched, 1.1 s after click at 252,165<br>
   <img src="step-276.png" width="512" alt="step 276: 👁 watched, 1.1 s after click at 252,165">

277. 👁 watched, 1.6 s after click at 252,165<br>
   <img src="step-277.png" width="512" alt="step 277: 👁 watched, 1.6 s after click at 252,165">

278. 👁 watched, 2.1 s after click at 252,165<br>
   <img src="step-278.png" width="512" alt="step 278: 👁 watched, 2.1 s after click at 252,165">

279. 👁 watched, 2.6 s after click at 252,165<br>
   <img src="step-279.png" width="512" alt="step 279: 👁 watched, 2.6 s after click at 252,165">

280. 👁 watched, double-click at 710,712<br>
   <img src="step-280.png" width="512" alt="step 280: 👁 watched, double-click at 710,712">

281. after: double-click at 225,303<br>
   <img src="step-281.png" width="512" alt="step 281: after: double-click at 225,303">

282. after: click at 830,712<br>
   <img src="step-282.png" width="512" alt="step 282: after: click at 830,712">

283. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-283.png" width="512" alt="step 283: 👁 watched, 0.6 s after click at 830,712">

284. 👁 watched, 1.1 s after click at 830,712<br>
   <img src="step-284.png" width="512" alt="step 284: 👁 watched, 1.1 s after click at 830,712">

**The screen it ended on**, after: click at 830,712

<img src="final.png" width="512" alt="a second tap within two seconds changes nothing: the final screen">
