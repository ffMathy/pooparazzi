# WatchTime · a feed moved to before the sleep began leaves it running

✅ **Holds.** After −5m twice and Done, Logged read "Food at 3:11 PM", 10 minutes before the logged 3:21 PM, and "Woke up too" was gone. With Logged closed, the sleep still runs: Main's title reads "Asleep 8m" (since 3:16 PM) and the edge button "Woke up". The title read "Asleep 6m" when Logged closed, not the example's 5m, because stepping the test clock took extra minutes. Caveat: the watch's clock text shows 3:23 while the title and the Feed row (13m since 3:11 PM) both fit 3:24; it also showed 3:23 while the title said 6m. I put this down to the test clock being stepped and then switched to real time, which I did not confirm.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed moved to before the sleep began leaves it running
Given a sleep that started 5 minutes ago, and Logged for a food feed logged just now, reading "Woke up too"
When the parent opens Time from its Logged, taps −5m twice and Done
Then Logged reads "Food at" the time 10 minutes ago, and "Woke up too" is gone
And once Logged has closed, Main's title reads "Asleep" and how long since its start ("Asleep 5m" right then), and the sleep edge button "Woke up"
```

**Test data**

- a sleep started on the watch, its start moved to 3:16 PM, 5 minutes before the feed was logged
- a food feed logged at 3:21 PM during that sleep, moved back 10 minutes to 3:11 PM

**Steps** (116)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 0.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 0.5 s">

3. 👁 watched, 0.6 s after click at 250,381<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after click at 250,381">

4. 👁 watched, 1.1 s after click at 250,381<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 250,381">

5. 👁 watched, click at 250,381<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 250,381">

6. 👁 watched, 0.5 s after click at 250,381<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.5 s after click at 250,381">

7. 👁 watched, 0.9 s after click at 250,381<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.9 s after click at 250,381">

8. 👁 watched, click at 155,324<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 155,324">

9. 👁 watched, 0.4 s after click at 155,324<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.4 s after click at 155,324">

10. 👁 watched, 0.7 s after click at 155,324<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.7 s after click at 155,324">

11. 👁 watched, click at 227,508<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 227,508">

12. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.6 s after click at 227,508">

13. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 227,508">

14. 👁 watched, wait 4 s<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, wait 4 s">

15. 👁 watched, 0.6 s after wait 4 s<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.6 s after wait 4 s">

16. 👁 watched, 1.1 s after wait 4 s<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after wait 4 s">

17. 👁 watched, 1.6 s after wait 4 s<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.6 s after wait 4 s">

18. 👁 watched, 2.1 s after wait 4 s<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 2.1 s after wait 4 s">

19. 👁 watched, 2.6 s after wait 4 s<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 2.6 s after wait 4 s">

20. 👁 watched, click at 825,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 825,712">

21. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.6 s after click at 825,712">

22. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 825,712">

23. 👁 watched, click at 825,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 825,712">

24. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.6 s after click at 825,712">

25. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 825,712">

26. 👁 watched, click at 825,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 825,712">

27. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.6 s after click at 825,712">

28. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.1 s after click at 825,712">

29. 👁 watched, click at 825,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, click at 825,712">

30. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 0.6 s after click at 825,712">

31. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.1 s after click at 825,712">

32. 👁 watched, click at 825,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, click at 825,712">

33. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 0.6 s after click at 825,712">

34. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.1 s after click at 825,712">

35. 👁 watched, click at 825,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, click at 825,712">

36. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 0.6 s after click at 825,712">

37. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 1.1 s after click at 825,712">

38. 👁 watched, click at 228,191<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, click at 228,191">

39. 👁 watched, 0.6 s after click at 228,191<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 0.6 s after click at 228,191">

40. 👁 watched, 1.1 s after click at 228,191<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 1.1 s after click at 228,191">

41. 👁 watched, scroll down at 227,400<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, scroll down at 227,400">

42. 👁 watched, 0.6 s after scroll down at 227,400<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 0.6 s after scroll down at 227,400">

43. 👁 watched, 1.1 s after scroll down at 227,400<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 1.1 s after scroll down at 227,400">

44. 👁 watched, 1.6 s after scroll down at 227,400<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 1.6 s after scroll down at 227,400">

45. after: click at 250,381<br>
   <img src="step-45.png" width="512" alt="step 45: after: click at 250,381">

46. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 0.6 s after click at 227,508">

47. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 1.1 s after click at 227,508">

48. 👁 watched, click at 227,271<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, click at 227,271">

49. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 0.6 s after click at 227,271">

50. 👁 watched, 1.1 s after click at 227,271<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 1.1 s after click at 227,271">

51. 👁 watched, click at 227,484<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, click at 227,484">

52. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 0.6 s after click at 227,484">

53. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 1.1 s after click at 227,484">

54. 👁 watched, click at 825,712<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, click at 825,712">

55. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 0.6 s after click at 825,712">

56. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 1.1 s after click at 825,712">

57. 👁 watched, click at 250,360<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, click at 250,360">

58. 👁 watched, 0.6 s after click at 250,360<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 0.6 s after click at 250,360">

59. 👁 watched, 1.1 s after click at 250,360<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 1.1 s after click at 250,360">

60. 👁 watched, click at 155,324<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, click at 155,324">

61. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 0.6 s after click at 155,324">

62. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 1.1 s after click at 155,324">

63. 👁 watched, 1.6 s after click at 155,324<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, 1.6 s after click at 155,324">

64. after: click at 227,508<br>
   <img src="step-64.png" width="512" alt="step 64: after: click at 227,508">

65. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 0.6 s after click at 155,324">

66. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, 1.1 s after click at 155,324">

67. 👁 watched, 1.6 s after click at 155,324<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, 1.6 s after click at 155,324">

68. after: click at 155,324<br>
   <img src="step-68.png" width="512" alt="step 68: after: click at 155,324">

69. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, 0.6 s after click at 227,508">

70. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-70.png" width="512" alt="step 70: 👁 watched, 1.1 s after click at 227,508">

71. 👁 watched, click at 825,712<br>
   <img src="step-71.png" width="512" alt="step 71: 👁 watched, click at 825,712">

72. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-72.png" width="512" alt="step 72: 👁 watched, 0.6 s after click at 825,712">

73. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-73.png" width="512" alt="step 73: 👁 watched, 1.1 s after click at 825,712">

74. 👁 watched, click at 825,712<br>
   <img src="step-74.png" width="512" alt="step 74: 👁 watched, click at 825,712">

75. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-75.png" width="512" alt="step 75: 👁 watched, 0.6 s after click at 825,712">

76. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-76.png" width="512" alt="step 76: 👁 watched, 1.1 s after click at 825,712">

77. 👁 watched, click at 825,712<br>
   <img src="step-77.png" width="512" alt="step 77: 👁 watched, click at 825,712">

78. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-78.png" width="512" alt="step 78: 👁 watched, 0.6 s after click at 825,712">

79. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-79.png" width="512" alt="step 79: 👁 watched, 1.1 s after click at 825,712">

80. 👁 watched, click at 825,712<br>
   <img src="step-80.png" width="512" alt="step 80: 👁 watched, click at 825,712">

81. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-81.png" width="512" alt="step 81: 👁 watched, 0.6 s after click at 825,712">

82. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-82.png" width="512" alt="step 82: 👁 watched, 1.1 s after click at 825,712">

83. 👁 watched, click at 825,712<br>
   <img src="step-83.png" width="512" alt="step 83: 👁 watched, click at 825,712">

84. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-84.png" width="512" alt="step 84: 👁 watched, 0.6 s after click at 825,712">

85. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-85.png" width="512" alt="step 85: 👁 watched, 1.1 s after click at 825,712">

86. 👁 watched, click at 825,712<br>
   <img src="step-86.png" width="512" alt="step 86: 👁 watched, click at 825,712">

87. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-87.png" width="512" alt="step 87: 👁 watched, 0.6 s after click at 825,712">

88. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-88.png" width="512" alt="step 88: 👁 watched, 1.1 s after click at 825,712">

89. 👁 watched, click at 825,712<br>
   <img src="step-89.png" width="512" alt="step 89: 👁 watched, click at 825,712">

90. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-90.png" width="512" alt="step 90: 👁 watched, 0.6 s after click at 825,712">

91. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-91.png" width="512" alt="step 91: 👁 watched, 1.1 s after click at 825,712">

92. 👁 watched, click at 694,712<br>
   <img src="step-92.png" width="512" alt="step 92: 👁 watched, click at 694,712">

93. 👁 watched, 0.6 s after click at 694,712<br>
   <img src="step-93.png" width="512" alt="step 93: 👁 watched, 0.6 s after click at 694,712">

94. 👁 watched, 1.1 s after click at 694,712<br>
   <img src="step-94.png" width="512" alt="step 94: 👁 watched, 1.1 s after click at 694,712">

95. 👁 watched, 1.6 s after click at 694,712<br>
   <img src="step-95.png" width="512" alt="step 95: 👁 watched, 1.6 s after click at 694,712">

96. 👁 watched, 2.1 s after click at 694,712<br>
   <img src="step-96.png" width="512" alt="step 96: 👁 watched, 2.1 s after click at 694,712">

97. 👁 watched, 2.6 s after click at 694,712<br>
   <img src="step-97.png" width="512" alt="step 97: 👁 watched, 2.6 s after click at 694,712">

98. 👁 watched, click at 694,712<br>
   <img src="step-98.png" width="512" alt="step 98: 👁 watched, click at 694,712">

99. 👁 watched, 0.6 s after click at 694,712<br>
   <img src="step-99.png" width="512" alt="step 99: 👁 watched, 0.6 s after click at 694,712">

100. 👁 watched, 1.1 s after click at 694,712<br>
   <img src="step-100.png" width="512" alt="step 100: 👁 watched, 1.1 s after click at 694,712">

101. 👁 watched, 1.6 s after click at 694,712<br>
   <img src="step-101.png" width="512" alt="step 101: 👁 watched, 1.6 s after click at 694,712">

102. 👁 watched, 2.1 s after click at 694,712<br>
   <img src="step-102.png" width="512" alt="step 102: 👁 watched, 2.1 s after click at 694,712">

103. 👁 watched, 2.6 s after click at 694,712<br>
   <img src="step-103.png" width="512" alt="step 103: 👁 watched, 2.6 s after click at 694,712">

104. 👁 watched, wait 3 s<br>
   <img src="step-104.png" width="512" alt="step 104: 👁 watched, wait 3 s">

105. 👁 watched, 1.1 s after wait 3 s<br>
   <img src="step-105.png" width="512" alt="step 105: 👁 watched, 1.1 s after wait 3 s">

106. 👁 watched, 2.1 s after wait 3 s<br>
   <img src="step-106.png" width="512" alt="step 106: 👁 watched, 2.1 s after wait 3 s">

107. 👁 watched, 3.1 s after wait 3 s<br>
   <img src="step-107.png" width="512" alt="step 107: 👁 watched, 3.1 s after wait 3 s">

108. 👁 watched, 4.1 s after wait 3 s<br>
   <img src="step-108.png" width="512" alt="step 108: 👁 watched, 4.1 s after wait 3 s">

109. 👁 watched, 5.1 s after wait 3 s<br>
   <img src="step-109.png" width="512" alt="step 109: 👁 watched, 5.1 s after wait 3 s">

110. 👁 watched, wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-110.png" width="512" alt="step 110: 👁 watched, wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several">

111. 👁 watched, 5.1 s after wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-111.png" width="512" alt="step 111: 👁 watched, 5.1 s after wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several">

112. 👁 watched, wait 5 s<br>
   <img src="step-112.png" width="512" alt="step 112: 👁 watched, wait 5 s">

113. 👁 watched, 2.6 s after wait 5 s<br>
   <img src="step-113.png" width="512" alt="step 113: 👁 watched, 2.6 s after wait 5 s">

114. 👁 watched, 5.1 s after wait 5 s<br>
   <img src="step-114.png" width="512" alt="step 114: 👁 watched, 5.1 s after wait 5 s">

115. 👁 watched, 7.6 s after wait 5 s<br>
   <img src="step-115.png" width="512" alt="step 115: 👁 watched, 7.6 s after wait 5 s">

116. 👁 watched, 10.1 s after wait 5 s<br>
   <img src="step-116.png" width="512" alt="step 116: 👁 watched, 10.1 s after wait 5 s">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="a feed moved to before the sleep began leaves it running: the final screen">
