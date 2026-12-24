# WatchTile · the tile's background opens logged with undo at once

✅ **Holds.** With a sleep just started from the Tile (title "Asleep 1:20 PM · Undo"), tapping the Tile's background opened Logged "Asleep at 1:20 PM" with Undo, which took a tap at once. It showed "Undone", then Main with "Start sleep", the title "Pee 8m ago" and "Awake since 1:17 PM", so no sleep is running.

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

- a sleep started from the Tile at 1:20 PM, then taken back with Undo on Logged
- earlier sleeps started from the Tile between 1:14 PM and 1:20 PM while setting up, each ended or cancelled with Woke up
- the simulator's clock slowed to 0.85 s a step so that Undo could be tapped before Logged closed, then moved on once with Wait one after "Undone"

**Steps** (128)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,480<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,480">

3. after: wait 10 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 10 s">

4. after: click at 227,464<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,464">

5. 👁 watched, 0.6 s after click at 227,197<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 227,197">

6. 👁 watched, 1.1 s after click at 227,197<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 227,197">

7. 👁 watched, 1.6 s after click at 227,197<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.6 s after click at 227,197">

8. after: click at 227,197<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,197">

9. after: click at 840,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 840,712">

10. after: wait 1 s<br>
   <img src="step-10.png" width="512" alt="step 10: after: wait 1 s">

11. after: wait 1 s<br>
   <img src="step-11.png" width="512" alt="step 11: after: wait 1 s">

12. after: click at 227,464<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 227,464">

13. after: wait 0.5 s<br>
   <img src="step-13.png" width="512" alt="step 13: after: wait 0.5 s">

14. 👁 watched, 0.6 s after click at 227,480<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after click at 227,480">

15. 👁 watched, 1.1 s after click at 227,480<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 227,480">

16. 👁 watched, 1.6 s after click at 227,480<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.6 s after click at 227,480">

17. 👁 watched, click at 363,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 363,712">

18. 👁 watched, 0.6 s after click at 363,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.6 s after click at 363,712">

19. 👁 watched, 1.1 s after click at 363,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 363,712">

20. 👁 watched, 1.6 s after click at 363,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.6 s after click at 363,712">

21. 👁 watched, click at 950,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 950,712">

22. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.6 s after click at 950,712">

23. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.1 s after click at 950,712">

24. 👁 watched, click at 227,480<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, click at 227,480">

25. 👁 watched, 0.6 s after click at 227,480<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 0.6 s after click at 227,480">

26. 👁 watched, 1.1 s after click at 227,480<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.1 s after click at 227,480">

27. 👁 watched, click at 363,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, click at 363,712">

28. 👁 watched, 0.6 s after click at 363,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 0.6 s after click at 363,712">

29. 👁 watched, 1.1 s after click at 363,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.1 s after click at 363,712">

30. 👁 watched, 1.6 s after click at 363,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.6 s after click at 363,712">

31. 👁 watched, click at 227,464<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, click at 227,464">

32. 👁 watched, 0.6 s after click at 227,464<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 0.6 s after click at 227,464">

33. 👁 watched, wait 0.5 s<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, wait 0.5 s">

34. 👁 watched, 0.6 s after wait 0.5 s<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 0.6 s after wait 0.5 s">

35. 👁 watched, 1.1 s after wait 0.5 s<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.1 s after wait 0.5 s">

36. 👁 watched, 1.6 s after wait 0.5 s<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.6 s after wait 0.5 s">

37. 👁 watched, click at 840,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, click at 840,712">

38. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 0.6 s after click at 840,712">

39. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 1.1 s after click at 840,712">

40. 👁 watched, click at 363,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, click at 363,712">

41. 👁 watched, 0.6 s after click at 363,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 0.6 s after click at 363,712">

42. 👁 watched, 1.1 s after click at 363,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 1.1 s after click at 363,712">

43. 👁 watched, click at 227,464<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, click at 227,464">

44. 👁 watched, 0.6 s after click at 227,464<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 0.6 s after click at 227,464">

45. 👁 watched, wait 1.5 s<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, wait 1.5 s">

46. 👁 watched, 0.6 s after wait 1.5 s<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 0.6 s after wait 1.5 s">

47. 👁 watched, 1.1 s after wait 1.5 s<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 1.1 s after wait 1.5 s">

48. 👁 watched, 1.6 s after wait 1.5 s<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 1.6 s after wait 1.5 s">

49. 👁 watched, click at 840,712<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, click at 840,712">

50. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 0.6 s after click at 840,712">

51. 👁 watched, click at 227,480<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, click at 227,480">

52. after: click at 227,480<br>
   <img src="step-52.png" width="512" alt="step 52: after: click at 227,480">

53. after: wait 11 s<br>
   <img src="step-53.png" width="512" alt="step 53: after: wait 11 s">

54. after: click at 227,464<br>
   <img src="step-54.png" width="512" alt="step 54: after: click at 227,464">

55. after: click at 227,197<br>
   <img src="step-55.png" width="512" alt="step 55: after: click at 227,197">

56. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 0.6 s after click at 227,508">

57. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 1.1 s after click at 227,508">

58. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 1.6 s after click at 227,508">

59. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 2.1 s after click at 227,508">

60. 👁 watched, 2.6 s after click at 227,508<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 2.6 s after click at 227,508">

61. 👁 watched, 3.1 s after click at 227,508<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 3.1 s after click at 227,508">

62. 👁 watched, 3.6 s after click at 227,508<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 3.6 s after click at 227,508">

63. 👁 watched, 4.1 s after click at 227,508<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, 4.1 s after click at 227,508">

64. after: click at 227,508<br>
   <img src="step-64.png" width="512" alt="step 64: after: click at 227,508">

65. after: click at 363,712<br>
   <img src="step-65.png" width="512" alt="step 65: after: click at 363,712">

66. after: click at 227,464<br>
   <img src="step-66.png" width="512" alt="step 66: after: click at 227,464">

67. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, 0.6 s after click at 227,508">

68. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, 1.1 s after click at 227,508">

69. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, 1.6 s after click at 227,508">

70. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-70.png" width="512" alt="step 70: 👁 watched, 2.1 s after click at 227,508">

71. 👁 watched, 2.6 s after click at 227,508<br>
   <img src="step-71.png" width="512" alt="step 71: 👁 watched, 2.6 s after click at 227,508">

72. 👁 watched, 3.1 s after click at 227,508<br>
   <img src="step-72.png" width="512" alt="step 72: 👁 watched, 3.1 s after click at 227,508">

73. 👁 watched, 3.6 s after click at 227,508<br>
   <img src="step-73.png" width="512" alt="step 73: 👁 watched, 3.6 s after click at 227,508">

74. 👁 watched, click at 227,464<br>
   <img src="step-74.png" width="512" alt="step 74: 👁 watched, click at 227,464">

75. after: click at 227,508<br>
   <img src="step-75.png" width="512" alt="step 75: after: click at 227,508">

76. after: click at 227,197<br>
   <img src="step-76.png" width="512" alt="step 76: after: click at 227,197">

77. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-77.png" width="512" alt="step 77: 👁 watched, 0.6 s after click at 227,508">

78. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-78.png" width="512" alt="step 78: 👁 watched, 1.1 s after click at 227,508">

79. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-79.png" width="512" alt="step 79: 👁 watched, 1.6 s after click at 227,508">

80. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-80.png" width="512" alt="step 80: 👁 watched, 2.1 s after click at 227,508">

81. 👁 watched, 2.6 s after click at 227,508<br>
   <img src="step-81.png" width="512" alt="step 81: 👁 watched, 2.6 s after click at 227,508">

82. 👁 watched, 3.1 s after click at 227,508<br>
   <img src="step-82.png" width="512" alt="step 82: 👁 watched, 3.1 s after click at 227,508">

83. 👁 watched, 3.6 s after click at 227,508<br>
   <img src="step-83.png" width="512" alt="step 83: 👁 watched, 3.6 s after click at 227,508">

84. 👁 watched, 4.1 s after click at 227,508<br>
   <img src="step-84.png" width="512" alt="step 84: 👁 watched, 4.1 s after click at 227,508">

85. after: click at 227,508<br>
   <img src="step-85.png" width="512" alt="step 85: after: click at 227,508">

86. after: click at 363,712<br>
   <img src="step-86.png" width="512" alt="step 86: after: click at 363,712">

87. after: click at 227,464<br>
   <img src="step-87.png" width="512" alt="step 87: after: click at 227,464">

88. after: click at 227,197<br>
   <img src="step-88.png" width="512" alt="step 88: after: click at 227,197">

89. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-89.png" width="512" alt="step 89: 👁 watched, 0.6 s after click at 227,508">

90. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-90.png" width="512" alt="step 90: 👁 watched, 1.1 s after click at 227,508">

91. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-91.png" width="512" alt="step 91: 👁 watched, 1.6 s after click at 227,508">

92. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-92.png" width="512" alt="step 92: 👁 watched, 2.1 s after click at 227,508">

93. 👁 watched, 2.6 s after click at 227,508<br>
   <img src="step-93.png" width="512" alt="step 93: 👁 watched, 2.6 s after click at 227,508">

94. 👁 watched, 3.1 s after click at 227,508<br>
   <img src="step-94.png" width="512" alt="step 94: 👁 watched, 3.1 s after click at 227,508">

95. 👁 watched, 3.6 s after click at 227,508<br>
   <img src="step-95.png" width="512" alt="step 95: 👁 watched, 3.6 s after click at 227,508">

96. 👁 watched, 4.1 s after click at 227,508<br>
   <img src="step-96.png" width="512" alt="step 96: 👁 watched, 4.1 s after click at 227,508">

97. after: click at 227,508<br>
   <img src="step-97.png" width="512" alt="step 97: after: click at 227,508">

98. after: click at 363,712<br>
   <img src="step-98.png" width="512" alt="step 98: after: click at 363,712">

99. after: click at 227,464<br>
   <img src="step-99.png" width="512" alt="step 99: after: click at 227,464">

100. after: click at 840,712<br>
   <img src="step-100.png" width="512" alt="step 100: after: click at 840,712">

101. after: wait 0.3 s<br>
   <img src="step-101.png" width="512" alt="step 101: after: wait 0.3 s">

102. 👁 watched, 0.6 s after click at 227,197<br>
   <img src="step-102.png" width="512" alt="step 102: 👁 watched, 0.6 s after click at 227,197">

103. 👁 watched, 1.1 s after click at 227,197<br>
   <img src="step-103.png" width="512" alt="step 103: 👁 watched, 1.1 s after click at 227,197">

104. 👁 watched, click at 227,508<br>
   <img src="step-104.png" width="512" alt="step 104: 👁 watched, click at 227,508">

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

112. 👁 watched, wait 1 s<br>
   <img src="step-112.png" width="512" alt="step 112: 👁 watched, wait 1 s">

113. 👁 watched, 0.6 s after wait 1 s<br>
   <img src="step-113.png" width="512" alt="step 113: 👁 watched, 0.6 s after wait 1 s">

114. 👁 watched, 1.1 s after wait 1 s<br>
   <img src="step-114.png" width="512" alt="step 114: 👁 watched, 1.1 s after wait 1 s">

115. 👁 watched, 1.6 s after wait 1 s<br>
   <img src="step-115.png" width="512" alt="step 115: 👁 watched, 1.6 s after wait 1 s">

116. 👁 watched, 2.1 s after wait 1 s<br>
   <img src="step-116.png" width="512" alt="step 116: 👁 watched, 2.1 s after wait 1 s">

117. 👁 watched, 2.6 s after wait 1 s<br>
   <img src="step-117.png" width="512" alt="step 117: 👁 watched, 2.6 s after wait 1 s">

118. 👁 watched, 3.1 s after wait 1 s<br>
   <img src="step-118.png" width="512" alt="step 118: 👁 watched, 3.1 s after wait 1 s">

119. 👁 watched, 3.6 s after wait 1 s<br>
   <img src="step-119.png" width="512" alt="step 119: 👁 watched, 3.6 s after wait 1 s">

120. 👁 watched, click at 950,712<br>
   <img src="step-120.png" width="512" alt="step 120: 👁 watched, click at 950,712">

121. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-121.png" width="512" alt="step 121: 👁 watched, 0.6 s after click at 950,712">

122. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-122.png" width="512" alt="step 122: 👁 watched, 1.1 s after click at 950,712">

123. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-123.png" width="512" alt="step 123: 👁 watched, 1.6 s after click at 950,712">

124. 👁 watched, 2.1 s after click at 950,712<br>
   <img src="step-124.png" width="512" alt="step 124: 👁 watched, 2.1 s after click at 950,712">

125. 👁 watched, 2.6 s after click at 950,712<br>
   <img src="step-125.png" width="512" alt="step 125: 👁 watched, 2.6 s after click at 950,712">

126. 👁 watched, 3.1 s after click at 950,712<br>
   <img src="step-126.png" width="512" alt="step 126: 👁 watched, 3.1 s after click at 950,712">

127. 👁 watched, 3.6 s after click at 950,712<br>
   <img src="step-127.png" width="512" alt="step 127: 👁 watched, 3.6 s after click at 950,712">

128. 👁 watched, 4.1 s after click at 950,712<br>
   <img src="step-128.png" width="512" alt="step 128: 👁 watched, 4.1 s after click at 950,712">

**The screen it ended on**, after: click at 227,197

<img src="final.png" width="512" alt="the tile's background opens logged with undo at once: the final screen">
