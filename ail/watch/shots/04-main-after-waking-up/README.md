# Watch · main after waking up

❌ **Does not hold.** After Woke up, Main's edge button reads "Start sleep" over "just now", in the state "Awake since 6:18 PM", and the title line is empty, as the spec says. But the watch's own clock reads 6:19, and "just now" stayed for all of the 10 s watched in real time. The spec says how long awake is in clock minutes, with "just now" only within the wake-up's minute (6:18), so at 6:19 it should read "1m". An earlier run did the same: "just now" at 6:13 after waking at 6:12 PM, turning to "1m" only later.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: main after waking up
Given a sleep that started 10 minutes ago and has just ended with Woke up
When the parent is back on Main
Then the sleep edge button reads "Start sleep" over how long awake in clock minutes ("just now" within the wake-up's minute), in the state "Awake since" the wake-up's time
And the title line says nothing
```

**Test data**

- a sleep started on the watch at 6:16 PM, with its start set back 10 minutes to 6:06 PM
- that sleep ended with Woke up at 6:18 PM
- an earlier run: a sleep with its start set back to 6:02 PM, ended with Woke up at 6:12 PM, then cleared with New watch

**Steps** (148)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,494<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,494">

4. after: click at 227,382<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,382">

5. after: wait 1 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 1 s">

6. after: click at 695,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 695,712">

7. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 825,712">

8. 👁 watched, 2.1 s after click at 825,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 825,712">

9. 👁 watched, click at 572,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 572,712">

10. after: click at 825,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 825,712">

11. after: click at 695,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 695,712">

12. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.6 s after click at 825,712">

13. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 825,712">

14. 👁 watched, click at 240,382<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 240,382">

15. 👁 watched, 0.6 s after click at 240,382<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.6 s after click at 240,382">

16. 👁 watched, 1.1 s after click at 240,382<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 240,382">

17. 👁 watched, click at 155,324<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 155,324">

18. 👁 watched, 0.5 s after click at 155,324<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.5 s after click at 155,324">

19. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 155,324">

20. 👁 watched, 1.6 s after click at 155,324<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.6 s after click at 155,324">

21. after: click at 825,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 825,712">

22. 👁 watched, 0.5 s after click at 155,324<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.5 s after click at 155,324">

23. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.1 s after click at 155,324">

24. 👁 watched, 1.6 s after click at 155,324<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.6 s after click at 155,324">

25. after: click at 155,324<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 155,324">

26. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 0.6 s after click at 227,508">

27. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.1 s after click at 227,508">

28. 👁 watched, click at 825,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, click at 825,712">

29. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 0.6 s after click at 825,712">

30. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.1 s after click at 825,712">

31. 👁 watched, click at 227,250<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, click at 227,250">

32. 👁 watched, 0.6 s after click at 227,250<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 0.6 s after click at 227,250">

33. 👁 watched, 1.1 s after click at 227,250<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.1 s after click at 227,250">

34. 👁 watched, click at 227,490<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, click at 227,490">

35. 👁 watched, 0.6 s after click at 227,490<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 0.6 s after click at 227,490">

36. 👁 watched, 1.1 s after click at 227,490<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.1 s after click at 227,490">

37. 👁 watched, click at 825,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, click at 825,712">

38. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 0.6 s after click at 825,712">

39. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 1.1 s after click at 825,712">

40. 👁 watched, click at 227,236<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, click at 227,236">

41. 👁 watched, 0.6 s after click at 227,236<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 0.6 s after click at 227,236">

42. 👁 watched, 1.1 s after click at 227,236<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 1.1 s after click at 227,236">

43. 👁 watched, click at 825,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, click at 825,712">

44. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 0.6 s after click at 825,712">

45. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 1.1 s after click at 825,712">

46. 👁 watched, 1.6 s after click at 825,712<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 1.6 s after click at 825,712">

47. 👁 watched, click at 825,712<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, click at 825,712">

48. 👁 watched, 0.5 s after click at 825,712<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 0.5 s after click at 825,712">

49. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 1.1 s after click at 825,712">

50. 👁 watched, 1.6 s after click at 825,712<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 1.6 s after click at 825,712">

51. 👁 watched, 2.1 s after click at 825,712<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 2.1 s after click at 825,712">

52. 👁 watched, 2.6 s after click at 825,712<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 2.6 s after click at 825,712">

53. 👁 watched, click at 695,712<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, click at 695,712">

54. 👁 watched, 0.6 s after click at 695,712<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 0.6 s after click at 695,712">

55. 👁 watched, 1.1 s after click at 695,712<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 1.1 s after click at 695,712">

56. 👁 watched, 1.6 s after click at 695,712<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 1.6 s after click at 695,712">

57. 👁 watched, 2.1 s after click at 695,712<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 2.1 s after click at 695,712">

58. 👁 watched, 2.6 s after click at 695,712<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 2.6 s after click at 695,712">

59. 👁 watched, 3.1 s after click at 695,712<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 3.1 s after click at 695,712">

60. 👁 watched, 3.6 s after click at 695,712<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 3.6 s after click at 695,712">

61. 👁 watched, click at 695,712<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, click at 695,712">

62. 👁 watched, 0.6 s after click at 695,712<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 0.6 s after click at 695,712">

63. 👁 watched, 1.1 s after click at 695,712<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, 1.1 s after click at 695,712">

64. 👁 watched, 1.6 s after click at 695,712<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, 1.6 s after click at 695,712">

65. 👁 watched, 2.1 s after click at 695,712<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 2.1 s after click at 695,712">

66. 👁 watched, 2.6 s after click at 695,712<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, 2.6 s after click at 695,712">

67. 👁 watched, 3.1 s after click at 695,712<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, 3.1 s after click at 695,712">

68. 👁 watched, 3.6 s after click at 695,712<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, 3.6 s after click at 695,712">

69. 👁 watched, wait 1 s<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, wait 1 s">

70. 👁 watched, 5.1 s after wait 1 s<br>
   <img src="step-70.png" width="512" alt="step 70: 👁 watched, 5.1 s after wait 1 s">

71. 👁 watched, wait 1 s<br>
   <img src="step-71.png" width="512" alt="step 71: 👁 watched, wait 1 s">

72. 👁 watched, 5.1 s after wait 1 s<br>
   <img src="step-72.png" width="512" alt="step 72: 👁 watched, 5.1 s after wait 1 s">

73. 👁 watched, wait 1 s<br>
   <img src="step-73.png" width="512" alt="step 73: 👁 watched, wait 1 s">

74. 👁 watched, 5.1 s after wait 1 s<br>
   <img src="step-74.png" width="512" alt="step 74: 👁 watched, 5.1 s after wait 1 s">

75. 👁 watched, wait 1 s<br>
   <img src="step-75.png" width="512" alt="step 75: 👁 watched, wait 1 s">

76. 👁 watched, 5.1 s after wait 1 s<br>
   <img src="step-76.png" width="512" alt="step 76: 👁 watched, 5.1 s after wait 1 s">

77. 👁 watched, wait 1 s<br>
   <img src="step-77.png" width="512" alt="step 77: 👁 watched, wait 1 s">

78. 👁 watched, 5.1 s after wait 1 s<br>
   <img src="step-78.png" width="512" alt="step 78: 👁 watched, 5.1 s after wait 1 s">

79. 👁 watched, wait 1 s<br>
   <img src="step-79.png" width="512" alt="step 79: 👁 watched, wait 1 s">

80. 👁 watched, 2.1 s after wait 1 s<br>
   <img src="step-80.png" width="512" alt="step 80: 👁 watched, 2.1 s after wait 1 s">

81. 👁 watched, 4.1 s after wait 1 s<br>
   <img src="step-81.png" width="512" alt="step 81: 👁 watched, 4.1 s after wait 1 s">

82. 👁 watched, 6.1 s after wait 1 s<br>
   <img src="step-82.png" width="512" alt="step 82: 👁 watched, 6.1 s after wait 1 s">

83. 👁 watched, 8.1 s after wait 1 s<br>
   <img src="step-83.png" width="512" alt="step 83: 👁 watched, 8.1 s after wait 1 s">

84. 👁 watched, click at 572,712<br>
   <img src="step-84.png" width="512" alt="step 84: 👁 watched, click at 572,712">

85. 👁 watched, 1.1 s after click at 572,712<br>
   <img src="step-85.png" width="512" alt="step 85: 👁 watched, 1.1 s after click at 572,712">

86. 👁 watched, 2.1 s after click at 572,712<br>
   <img src="step-86.png" width="512" alt="step 86: 👁 watched, 2.1 s after click at 572,712">

87. 👁 watched, click at 494,712<br>
   <img src="step-87.png" width="512" alt="step 87: 👁 watched, click at 494,712">

88. 👁 watched, 1.1 s after click at 494,712<br>
   <img src="step-88.png" width="512" alt="step 88: 👁 watched, 1.1 s after click at 494,712">

89. 👁 watched, click at 912,712<br>
   <img src="step-89.png" width="512" alt="step 89: 👁 watched, click at 912,712">

90. 👁 watched, 1.1 s after click at 912,712<br>
   <img src="step-90.png" width="512" alt="step 90: 👁 watched, 1.1 s after click at 912,712">

91. 👁 watched, click at 695,712<br>
   <img src="step-91.png" width="512" alt="step 91: 👁 watched, click at 695,712">

92. after: click at 227,508<br>
   <img src="step-92.png" width="512" alt="step 92: after: click at 227,508">

93. 👁 watched, 0.6 s after click at 227,494<br>
   <img src="step-93.png" width="512" alt="step 93: 👁 watched, 0.6 s after click at 227,494">

94. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-94.png" width="512" alt="step 94: 👁 watched, 1.1 s after click at 227,494">

95. 👁 watched, click at 825,712<br>
   <img src="step-95.png" width="512" alt="step 95: 👁 watched, click at 825,712">

96. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-96.png" width="512" alt="step 96: 👁 watched, 0.6 s after click at 825,712">

97. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-97.png" width="512" alt="step 97: 👁 watched, 1.1 s after click at 825,712">

98. 👁 watched, click at 240,382<br>
   <img src="step-98.png" width="512" alt="step 98: 👁 watched, click at 240,382">

99. 👁 watched, 0.6 s after click at 240,382<br>
   <img src="step-99.png" width="512" alt="step 99: 👁 watched, 0.6 s after click at 240,382">

100. 👁 watched, 1.1 s after click at 240,382<br>
   <img src="step-100.png" width="512" alt="step 100: 👁 watched, 1.1 s after click at 240,382">

101. 👁 watched, click at 155,324<br>
   <img src="step-101.png" width="512" alt="step 101: 👁 watched, click at 155,324">

102. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-102.png" width="512" alt="step 102: 👁 watched, 0.6 s after click at 155,324">

103. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-103.png" width="512" alt="step 103: 👁 watched, 1.1 s after click at 155,324">

104. 👁 watched, 1.6 s after click at 155,324<br>
   <img src="step-104.png" width="512" alt="step 104: 👁 watched, 1.6 s after click at 155,324">

105. after: click at 227,494<br>
   <img src="step-105.png" width="512" alt="step 105: after: click at 227,494">

106. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-106.png" width="512" alt="step 106: 👁 watched, 0.6 s after click at 155,324">

107. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-107.png" width="512" alt="step 107: 👁 watched, 1.1 s after click at 155,324">

108. 👁 watched, 1.6 s after click at 155,324<br>
   <img src="step-108.png" width="512" alt="step 108: 👁 watched, 1.6 s after click at 155,324">

109. after: click at 155,324<br>
   <img src="step-109.png" width="512" alt="step 109: after: click at 155,324">

110. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-110.png" width="512" alt="step 110: 👁 watched, 0.6 s after click at 227,508">

111. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-111.png" width="512" alt="step 111: 👁 watched, 1.1 s after click at 227,508">

112. 👁 watched, click at 825,712<br>
   <img src="step-112.png" width="512" alt="step 112: 👁 watched, click at 825,712">

113. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-113.png" width="512" alt="step 113: 👁 watched, 0.6 s after click at 825,712">

114. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-114.png" width="512" alt="step 114: 👁 watched, 1.1 s after click at 825,712">

115. 👁 watched, click at 227,250<br>
   <img src="step-115.png" width="512" alt="step 115: 👁 watched, click at 227,250">

116. 👁 watched, 0.6 s after click at 227,250<br>
   <img src="step-116.png" width="512" alt="step 116: 👁 watched, 0.6 s after click at 227,250">

117. 👁 watched, 1.1 s after click at 227,250<br>
   <img src="step-117.png" width="512" alt="step 117: 👁 watched, 1.1 s after click at 227,250">

118. 👁 watched, click at 695,712<br>
   <img src="step-118.png" width="512" alt="step 118: 👁 watched, click at 695,712">

119. 👁 watched, 0.6 s after click at 695,712<br>
   <img src="step-119.png" width="512" alt="step 119: 👁 watched, 0.6 s after click at 695,712">

120. 👁 watched, 1.1 s after click at 695,712<br>
   <img src="step-120.png" width="512" alt="step 120: 👁 watched, 1.1 s after click at 695,712">

121. 👁 watched, click at 695,712<br>
   <img src="step-121.png" width="512" alt="step 121: 👁 watched, click at 695,712">

122. 👁 watched, 1.1 s after click at 695,712<br>
   <img src="step-122.png" width="512" alt="step 122: 👁 watched, 1.1 s after click at 695,712">

123. 👁 watched, 2.1 s after click at 695,712<br>
   <img src="step-123.png" width="512" alt="step 123: 👁 watched, 2.1 s after click at 695,712">

124. 👁 watched, wait 1 s<br>
   <img src="step-124.png" width="512" alt="step 124: 👁 watched, wait 1 s">

125. 👁 watched, 4.1 s after wait 1 s<br>
   <img src="step-125.png" width="512" alt="step 125: 👁 watched, 4.1 s after wait 1 s">

126. 👁 watched, wait 15 s<br>
   <img src="step-126.png" width="512" alt="step 126: 👁 watched, wait 15 s">

127. 👁 watched, 4.1 s after wait 15 s<br>
   <img src="step-127.png" width="512" alt="step 127: 👁 watched, 4.1 s after wait 15 s">

128. 👁 watched, wait 15 s<br>
   <img src="step-128.png" width="512" alt="step 128: 👁 watched, wait 15 s">

129. 👁 watched, 4.1 s after wait 15 s<br>
   <img src="step-129.png" width="512" alt="step 129: 👁 watched, 4.1 s after wait 15 s">

130. 👁 watched, click at 227,490<br>
   <img src="step-130.png" width="512" alt="step 130: 👁 watched, click at 227,490">

131. 👁 watched, 1.1 s after click at 227,490<br>
   <img src="step-131.png" width="512" alt="step 131: 👁 watched, 1.1 s after click at 227,490">

132. 👁 watched, 2.1 s after click at 227,490<br>
   <img src="step-132.png" width="512" alt="step 132: 👁 watched, 2.1 s after click at 227,490">

133. 👁 watched, 3.1 s after click at 227,490<br>
   <img src="step-133.png" width="512" alt="step 133: 👁 watched, 3.1 s after click at 227,490">

134. 👁 watched, 4.1 s after click at 227,490<br>
   <img src="step-134.png" width="512" alt="step 134: 👁 watched, 4.1 s after click at 227,490">

135. 👁 watched, 5.1 s after click at 227,490<br>
   <img src="step-135.png" width="512" alt="step 135: 👁 watched, 5.1 s after click at 227,490">

136. 👁 watched, 6.1 s after click at 227,490<br>
   <img src="step-136.png" width="512" alt="step 136: 👁 watched, 6.1 s after click at 227,490">

137. 👁 watched, 7.1 s after click at 227,490<br>
   <img src="step-137.png" width="512" alt="step 137: 👁 watched, 7.1 s after click at 227,490">

138. 👁 watched, wait 1 s<br>
   <img src="step-138.png" width="512" alt="step 138: 👁 watched, wait 1 s">

139. 👁 watched, 1.1 s after wait 1 s<br>
   <img src="step-139.png" width="512" alt="step 139: 👁 watched, 1.1 s after wait 1 s">

140. 👁 watched, 2.1 s after wait 1 s<br>
   <img src="step-140.png" width="512" alt="step 140: 👁 watched, 2.1 s after wait 1 s">

141. 👁 watched, 3.1 s after wait 1 s<br>
   <img src="step-141.png" width="512" alt="step 141: 👁 watched, 3.1 s after wait 1 s">

142. 👁 watched, 4.1 s after wait 1 s<br>
   <img src="step-142.png" width="512" alt="step 142: 👁 watched, 4.1 s after wait 1 s">

143. 👁 watched, 5.1 s after wait 1 s<br>
   <img src="step-143.png" width="512" alt="step 143: 👁 watched, 5.1 s after wait 1 s">

144. 👁 watched, 6.1 s after wait 1 s<br>
   <img src="step-144.png" width="512" alt="step 144: 👁 watched, 6.1 s after wait 1 s">

145. 👁 watched, 7.1 s after wait 1 s<br>
   <img src="step-145.png" width="512" alt="step 145: 👁 watched, 7.1 s after wait 1 s">

146. 👁 watched, 8.1 s after wait 1 s<br>
   <img src="step-146.png" width="512" alt="step 146: 👁 watched, 8.1 s after wait 1 s">

147. 👁 watched, 9.1 s after wait 1 s<br>
   <img src="step-147.png" width="512" alt="step 147: 👁 watched, 9.1 s after wait 1 s">

148. 👁 watched, 10.1 s after wait 1 s<br>
   <img src="step-148.png" width="512" alt="step 148: 👁 watched, 10.1 s after wait 1 s">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="main after waking up: the final screen">
