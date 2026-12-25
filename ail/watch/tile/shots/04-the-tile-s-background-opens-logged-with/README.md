# WatchTile · the tile's background opens logged with undo at once

❌ **Does not hold.** not decided after 60 actions

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the tile's background opens logged with undo at once
Given a sleep just started from the Tile
When the parent taps the Tile's background
Then the app opens on Logged "Asleep at" the sleep's start, where Undo can be tapped at once
And a tap on Undo there takes the sleep back: "Undone", then Main with "Start sleep" and nothing running
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (124)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 364,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 364,712">

3. after: click at 227,480<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,480">

4. after: wait 11 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 11 s">

5. after: click at 227,464<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,464">

6. after: click at 227,196<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,196">

7. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 227,508">

8. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 227,508">

9. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 227,508">

10. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 227,508">

11. 👁 watched, 2.6 s after click at 227,508<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.6 s after click at 227,508">

12. 👁 watched, 3.1 s after click at 227,508<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 3.1 s after click at 227,508">

13. 👁 watched, 3.6 s after click at 227,508<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 3.6 s after click at 227,508">

14. 👁 watched, 4.1 s after click at 227,508<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 4.1 s after click at 227,508">

15. 👁 watched, 4.6 s after click at 227,508<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 4.6 s after click at 227,508">

16. 👁 watched, 5.1 s after click at 227,508<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 5.1 s after click at 227,508">

17. after: click at 227,508<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 227,508">

18. after: click at 840,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 840,712">

19. 👁 watched, 0.6 s after click at 364,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.6 s after click at 364,712">

20. 👁 watched, 1.1 s after click at 364,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 364,712">

21. 👁 watched, 1.6 s after click at 364,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.6 s after click at 364,712">

22. 👁 watched, wait 0.5 s<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, wait 0.5 s">

23. after: click at 364,712<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 364,712">

24. after: click at 840,712<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 840,712">

25. 👁 watched, 0.6 s after click at 227,480<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 0.6 s after click at 227,480">

26. 👁 watched, 1.1 s after click at 227,480<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.1 s after click at 227,480">

27. 👁 watched, 1.6 s after click at 227,480<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.6 s after click at 227,480">

28. 👁 watched, 2.1 s after click at 227,480<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 2.1 s after click at 227,480">

29. 👁 watched, 2.6 s after click at 227,480<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 2.6 s after click at 227,480">

30. 👁 watched, click at 950,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, click at 950,712">

31. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 0.6 s after click at 950,712">

32. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.1 s after click at 950,712">

33. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.6 s after click at 950,712">

34. 👁 watched, click at 364,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, click at 364,712">

35. 👁 watched, 0.6 s after click at 364,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 0.6 s after click at 364,712">

36. 👁 watched, 1.1 s after click at 364,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.1 s after click at 364,712">

37. 👁 watched, 1.6 s after click at 364,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 1.6 s after click at 364,712">

38. 👁 watched, 2.1 s after click at 364,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 2.1 s after click at 364,712">

39. 👁 watched, 2.6 s after click at 364,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 2.6 s after click at 364,712">

40. 👁 watched, click at 227,480<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, click at 227,480">

41. 👁 watched, 1.1 s after click at 227,480<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 1.1 s after click at 227,480">

42. 👁 watched, 2.1 s after click at 227,480<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 2.1 s after click at 227,480">

43. 👁 watched, 3.1 s after click at 227,480<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 3.1 s after click at 227,480">

44. 👁 watched, 4.1 s after click at 227,480<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 4.1 s after click at 227,480">

45. 👁 watched, click at 227,464<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, click at 227,464">

46. 👁 watched, 0.6 s after click at 227,464<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 0.6 s after click at 227,464">

47. 👁 watched, 1.1 s after click at 227,464<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 1.1 s after click at 227,464">

48. 👁 watched, wait 1.5 s<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, wait 1.5 s">

49. 👁 watched, 0.6 s after wait 1.5 s<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 0.6 s after wait 1.5 s">

50. 👁 watched, 1.1 s after wait 1.5 s<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 1.1 s after wait 1.5 s">

51. 👁 watched, 1.6 s after wait 1.5 s<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 1.6 s after wait 1.5 s">

52. 👁 watched, click at 364,712<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, click at 364,712">

53. 👁 watched, 0.6 s after click at 364,712<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 0.6 s after click at 364,712">

54. 👁 watched, click at 227,464<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, click at 227,464">

55. 👁 watched, 0.6 s after click at 227,464<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 0.6 s after click at 227,464">

56. 👁 watched, wait 0.5 s<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, wait 0.5 s">

57. 👁 watched, 0.6 s after wait 0.5 s<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 0.6 s after wait 0.5 s">

58. 👁 watched, 1.1 s after wait 0.5 s<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 1.1 s after wait 0.5 s">

59. 👁 watched, 1.6 s after wait 0.5 s<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 1.6 s after wait 0.5 s">

60. 👁 watched, 2.1 s after wait 0.5 s<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 2.1 s after wait 0.5 s">

61. 👁 watched, 2.6 s after wait 0.5 s<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 2.6 s after wait 0.5 s">

62. 👁 watched, click at 227,196<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, click at 227,196">

63. 👁 watched, 0.6 s after click at 227,196<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, 0.6 s after click at 227,196">

64. 👁 watched, 1.1 s after click at 227,196<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, 1.1 s after click at 227,196">

65. 👁 watched, 1.6 s after click at 227,196<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 1.6 s after click at 227,196">

66. 👁 watched, click at 840,712<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, click at 840,712">

67. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, 0.6 s after click at 840,712">

68. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, 1.1 s after click at 840,712">

69. 👁 watched, 1.6 s after click at 840,712<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, 1.6 s after click at 840,712">

70. 👁 watched, click at 227,464<br>
   <img src="step-70.png" width="512" alt="step 70: 👁 watched, click at 227,464">

71. after: click at 227,480<br>
   <img src="step-71.png" width="512" alt="step 71: after: click at 227,480">

72. after: wait 0.3 s<br>
   <img src="step-72.png" width="512" alt="step 72: after: wait 0.3 s">

73. after: click at 227,480<br>
   <img src="step-73.png" width="512" alt="step 73: after: click at 227,480">

74. after: click at 840,712<br>
   <img src="step-74.png" width="512" alt="step 74: after: click at 840,712">

75. after: click at 227,196<br>
   <img src="step-75.png" width="512" alt="step 75: after: click at 227,196">

76. after: click at 840,712<br>
   <img src="step-76.png" width="512" alt="step 76: after: click at 840,712">

77. 👁 watched, 0.6 s after click at 227,480<br>
   <img src="step-77.png" width="512" alt="step 77: 👁 watched, 0.6 s after click at 227,480">

78. 👁 watched, 1.1 s after click at 227,480<br>
   <img src="step-78.png" width="512" alt="step 78: 👁 watched, 1.1 s after click at 227,480">

79. 👁 watched, 1.6 s after click at 227,480<br>
   <img src="step-79.png" width="512" alt="step 79: 👁 watched, 1.6 s after click at 227,480">

80. 👁 watched, 2.1 s after click at 227,480<br>
   <img src="step-80.png" width="512" alt="step 80: 👁 watched, 2.1 s after click at 227,480">

81. 👁 watched, 2.6 s after click at 227,480<br>
   <img src="step-81.png" width="512" alt="step 81: 👁 watched, 2.6 s after click at 227,480">

82. 👁 watched, click at 364,712<br>
   <img src="step-82.png" width="512" alt="step 82: 👁 watched, click at 364,712">

83. after: click at 227,480<br>
   <img src="step-83.png" width="512" alt="step 83: after: click at 227,480">

84. after: click at 227,464<br>
   <img src="step-84.png" width="512" alt="step 84: after: click at 227,464">

85. after: click at 840,712<br>
   <img src="step-85.png" width="512" alt="step 85: after: click at 840,712">

86. after: click at 227,480<br>
   <img src="step-86.png" width="512" alt="step 86: after: click at 227,480">

87. after: wait 11 s<br>
   <img src="step-87.png" width="512" alt="step 87: after: wait 11 s">

88. after: click at 227,464<br>
   <img src="step-88.png" width="512" alt="step 88: after: click at 227,464">

89. after: click at 227,196<br>
   <img src="step-89.png" width="512" alt="step 89: after: click at 227,196">

90. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-90.png" width="512" alt="step 90: 👁 watched, 0.6 s after click at 227,508">

91. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-91.png" width="512" alt="step 91: 👁 watched, 1.1 s after click at 227,508">

92. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-92.png" width="512" alt="step 92: 👁 watched, 1.6 s after click at 227,508">

93. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-93.png" width="512" alt="step 93: 👁 watched, 2.1 s after click at 227,508">

94. 👁 watched, 2.6 s after click at 227,508<br>
   <img src="step-94.png" width="512" alt="step 94: 👁 watched, 2.6 s after click at 227,508">

95. 👁 watched, 3.1 s after click at 227,508<br>
   <img src="step-95.png" width="512" alt="step 95: 👁 watched, 3.1 s after click at 227,508">

96. 👁 watched, 3.6 s after click at 227,508<br>
   <img src="step-96.png" width="512" alt="step 96: 👁 watched, 3.6 s after click at 227,508">

97. 👁 watched, 4.1 s after click at 227,508<br>
   <img src="step-97.png" width="512" alt="step 97: 👁 watched, 4.1 s after click at 227,508">

98. 👁 watched, 4.6 s after click at 227,508<br>
   <img src="step-98.png" width="512" alt="step 98: 👁 watched, 4.6 s after click at 227,508">

99. 👁 watched, 5.1 s after click at 227,508<br>
   <img src="step-99.png" width="512" alt="step 99: 👁 watched, 5.1 s after click at 227,508">

100. 👁 watched, 5.6 s after click at 227,508<br>
   <img src="step-100.png" width="512" alt="step 100: 👁 watched, 5.6 s after click at 227,508">

101. 👁 watched, click at 364,712<br>
   <img src="step-101.png" width="512" alt="step 101: 👁 watched, click at 364,712">

102. after: click at 227,508<br>
   <img src="step-102.png" width="512" alt="step 102: after: click at 227,508">

103. after: click at 227,464<br>
   <img src="step-103.png" width="512" alt="step 103: after: click at 227,464">

104. after: click at 227,196<br>
   <img src="step-104.png" width="512" alt="step 104: after: click at 227,196">

105. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-105.png" width="512" alt="step 105: 👁 watched, 0.6 s after click at 227,508">

106. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-106.png" width="512" alt="step 106: 👁 watched, 1.1 s after click at 227,508">

107. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-107.png" width="512" alt="step 107: 👁 watched, 1.6 s after click at 227,508">

108. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-108.png" width="512" alt="step 108: 👁 watched, 2.1 s after click at 227,508">

109. 👁 watched, 2.6 s after click at 227,508<br>
   <img src="step-109.png" width="512" alt="step 109: 👁 watched, 2.6 s after click at 227,508">

110. 👁 watched, 3.1 s after click at 227,508<br>
   <img src="step-110.png" width="512" alt="step 110: 👁 watched, 3.1 s after click at 227,508">

111. 👁 watched, 3.6 s after click at 227,508<br>
   <img src="step-111.png" width="512" alt="step 111: 👁 watched, 3.6 s after click at 227,508">

112. 👁 watched, 4.1 s after click at 227,508<br>
   <img src="step-112.png" width="512" alt="step 112: 👁 watched, 4.1 s after click at 227,508">

113. 👁 watched, 4.6 s after click at 227,508<br>
   <img src="step-113.png" width="512" alt="step 113: 👁 watched, 4.6 s after click at 227,508">

114. 👁 watched, 5.1 s after click at 227,508<br>
   <img src="step-114.png" width="512" alt="step 114: 👁 watched, 5.1 s after click at 227,508">

115. 👁 watched, 5.6 s after click at 227,508<br>
   <img src="step-115.png" width="512" alt="step 115: 👁 watched, 5.6 s after click at 227,508">

116. 👁 watched, click at 840,712<br>
   <img src="step-116.png" width="512" alt="step 116: 👁 watched, click at 840,712">

117. after: click at 227,508<br>
   <img src="step-117.png" width="512" alt="step 117: after: click at 227,508">

118. after: click at 840,712<br>
   <img src="step-118.png" width="512" alt="step 118: after: click at 840,712">

119. after: click at 364,712<br>
   <img src="step-119.png" width="512" alt="step 119: after: click at 364,712">

120. after: click at 227,196<br>
   <img src="step-120.png" width="512" alt="step 120: after: click at 227,196">

121. after: click at 840,712<br>
   <img src="step-121.png" width="512" alt="step 121: after: click at 840,712">

122. after: click at 227,508<br>
   <img src="step-122.png" width="512" alt="step 122: after: click at 227,508">

123. after: click at 227,480<br>
   <img src="step-123.png" width="512" alt="step 123: after: click at 227,480">

124. after: click at 364,712<br>
   <img src="step-124.png" width="512" alt="step 124: after: click at 364,712">

**The screen it ended on**, after: click at 227,464

<img src="final.png" width="512" alt="the tile's background opens logged with undo at once: the final screen">
