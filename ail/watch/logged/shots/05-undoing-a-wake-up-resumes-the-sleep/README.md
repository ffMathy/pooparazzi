# WatchLogged · undoing a wake-up resumes the sleep

❌ **Does not hold.** not decided after 60 actions

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undoing a wake-up resumes the sleep
Given a sleep that started 10 minutes ago, just ended with Woke up
When the parent taps Undo on its Logged
Then Main shows the sleep running again: the title reads "Asleep" and how long since its start in clock minutes ("Asleep 10m" right then) and the sleep edge button "Woke up"
```

**Test data**

- typed “sleep 10m to now”

**Steps** (110)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 0.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 0.5 s">

3. after: click at 227,382<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,382">

4. after: click at 155,324<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 155,324">

5. after: wait 0.3 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 0.3 s">

6. after: wait 0.3 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 0.3 s">

7. after: click at 227,250<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,250">

8. after: click at 227,480<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,480">

9. 👁 watched, 0.6 s after click at 240,508<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after click at 240,508">

10. 👁 watched, 1.1 s after click at 240,508<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 240,508">

11. 👁 watched, 1.6 s after click at 240,508<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.6 s after click at 240,508">

12. 👁 watched, 2.1 s after click at 240,508<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.1 s after click at 240,508">

13. 👁 watched, 2.6 s after click at 240,508<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.6 s after click at 240,508">

14. 👁 watched, click at 240,508<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 240,508">

15. 👁 watched, 0.6 s after click at 240,508<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.6 s after click at 240,508">

16. 👁 watched, 1.1 s after click at 240,508<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 240,508">

17. 👁 watched, 1.6 s after click at 240,508<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.6 s after click at 240,508">

18. 👁 watched, 2.1 s after click at 240,508<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 2.1 s after click at 240,508">

19. 👁 watched, 2.6 s after click at 240,508<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 2.6 s after click at 240,508">

20. 👁 watched, 3.1 s after click at 240,508<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 3.1 s after click at 240,508">

21. 👁 watched, 3.6 s after click at 240,508<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 3.6 s after click at 240,508">

22. 👁 watched, wait 1 s<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, wait 1 s">

23. 👁 watched, 0.6 s after wait 1 s<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 0.6 s after wait 1 s">

24. 👁 watched, 1.1 s after wait 1 s<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.1 s after wait 1 s">

25. 👁 watched, 1.6 s after wait 1 s<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.6 s after wait 1 s">

26. 👁 watched, 2.1 s after wait 1 s<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 2.1 s after wait 1 s">

27. 👁 watched, 2.6 s after wait 1 s<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 2.6 s after wait 1 s">

28. 👁 watched, wait 1 s<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, wait 1 s">

29. 👁 watched, 0.6 s after wait 1 s<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 0.6 s after wait 1 s">

30. 👁 watched, 1.1 s after wait 1 s<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.1 s after wait 1 s">

31. 👁 watched, 1.6 s after wait 1 s<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.6 s after wait 1 s">

32. 👁 watched, 2.1 s after wait 1 s<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 2.1 s after wait 1 s">

33. 👁 watched, 2.6 s after wait 1 s<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 2.6 s after wait 1 s">

34. 👁 watched, wait 1 s<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, wait 1 s">

35. 👁 watched, 0.6 s after wait 1 s<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 0.6 s after wait 1 s">

36. 👁 watched, 1.1 s after wait 1 s<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.1 s after wait 1 s">

37. 👁 watched, 1.6 s after wait 1 s<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 1.6 s after wait 1 s">

38. 👁 watched, 2.1 s after wait 1 s<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 2.1 s after wait 1 s">

39. 👁 watched, 2.6 s after wait 1 s<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 2.6 s after wait 1 s">

40. 👁 watched, click at 716,300<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, click at 716,300">

41. 👁 watched, 0.6 s after click at 716,300<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 0.6 s after click at 716,300">

42. 👁 watched, 1.1 s after click at 716,300<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 1.1 s after click at 716,300">

43. 👁 watched, 1.6 s after click at 716,300<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 1.6 s after click at 716,300">

44. 👁 watched, 2.1 s after click at 716,300<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 2.1 s after click at 716,300">

45. 👁 watched, 2.6 s after click at 716,300<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 2.6 s after click at 716,300">

46. 👁 watched, click at 840,712<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, click at 840,712">

47. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 0.6 s after click at 840,712">

48. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 1.1 s after click at 840,712">

49. 👁 watched, 1.6 s after click at 840,712<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 1.6 s after click at 840,712">

50. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 2.1 s after click at 840,712">

51. 👁 watched, 2.6 s after click at 840,712<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 2.6 s after click at 840,712">

52. 👁 watched, click at 840,712<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, click at 840,712">

53. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 0.6 s after click at 840,712">

54. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 1.1 s after click at 840,712">

55. 👁 watched, 1.6 s after click at 840,712<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 1.6 s after click at 840,712">

56. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 2.1 s after click at 840,712">

57. 👁 watched, 2.6 s after click at 840,712<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 2.6 s after click at 840,712">

58. 👁 watched, wait 3 s<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, wait 3 s">

59. 👁 watched, click at 227,480<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, click at 227,480">

60. 👁 watched, 1.1 s after click at 227,480<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 1.1 s after click at 227,480">

61. 👁 watched, 2.1 s after click at 227,480<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 2.1 s after click at 227,480">

62. 👁 watched, 3.1 s after click at 227,480<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 3.1 s after click at 227,480">

63. 👁 watched, 4.1 s after click at 227,480<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, 4.1 s after click at 227,480">

64. 👁 watched, 5.1 s after click at 227,480<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, 5.1 s after click at 227,480">

65. 👁 watched, 6.1 s after click at 227,480<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 6.1 s after click at 227,480">

66. 👁 watched, click at 227,480<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, click at 227,480">

67. 👁 watched, 0.6 s after click at 227,480<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, 0.6 s after click at 227,480">

68. 👁 watched, 1.1 s after click at 227,480<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, 1.1 s after click at 227,480">

69. 👁 watched, 1.6 s after click at 227,480<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, 1.6 s after click at 227,480">

70. after: click at 240,508<br>
   <img src="step-70.png" width="512" alt="step 70: after: click at 240,508">

71. after: click at 840,712<br>
   <img src="step-71.png" width="512" alt="step 71: after: click at 840,712">

72. after: drag from 900,712 to 500,712<br>
   <img src="step-72.png" width="512" alt="step 72: after: drag from 900,712 to 500,712">

73. after: click at 912,712<br>
   <img src="step-73.png" width="512" alt="step 73: after: click at 912,712">

74. after: click at 494,712<br>
   <img src="step-74.png" width="512" alt="step 74: after: click at 494,712">

75. after: type “sleep 10m to now” at 620,496<br>
   <img src="step-75.png" width="512" alt="step 75: after: type “sleep 10m to now” at 620,496">

76. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-76.png" width="512" alt="step 76: 👁 watched, 2.1 s after click at 359,712">

77. 👁 watched, 4.2 s after click at 359,712<br>
   <img src="step-77.png" width="512" alt="step 77: 👁 watched, 4.2 s after click at 359,712">

78. 👁 watched, 6.2 s after click at 359,712<br>
   <img src="step-78.png" width="512" alt="step 78: 👁 watched, 6.2 s after click at 359,712">

79. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-79.png" width="512" alt="step 79: 👁 watched, 8.1 s after click at 359,712">

80. 👁 watched, click at 710,712<br>
   <img src="step-80.png" width="512" alt="step 80: 👁 watched, click at 710,712">

81. after: click at 359,712<br>
   <img src="step-81.png" width="512" alt="step 81: after: click at 359,712">

82. after: click at 912,712<br>
   <img src="step-82.png" width="512" alt="step 82: after: click at 912,712">

83. after: click at 227,480<br>
   <img src="step-83.png" width="512" alt="step 83: after: click at 227,480">

84. 👁 watched, 0.6 s after click at 240,508<br>
   <img src="step-84.png" width="512" alt="step 84: 👁 watched, 0.6 s after click at 240,508">

85. 👁 watched, 1.1 s after click at 240,508<br>
   <img src="step-85.png" width="512" alt="step 85: 👁 watched, 1.1 s after click at 240,508">

86. 👁 watched, 1.6 s after click at 240,508<br>
   <img src="step-86.png" width="512" alt="step 86: 👁 watched, 1.6 s after click at 240,508">

87. 👁 watched, 2.1 s after click at 240,508<br>
   <img src="step-87.png" width="512" alt="step 87: 👁 watched, 2.1 s after click at 240,508">

88. 👁 watched, 2.6 s after click at 240,508<br>
   <img src="step-88.png" width="512" alt="step 88: 👁 watched, 2.6 s after click at 240,508">

89. 👁 watched, 3.1 s after click at 240,508<br>
   <img src="step-89.png" width="512" alt="step 89: 👁 watched, 3.1 s after click at 240,508">

90. 👁 watched, 3.6 s after click at 240,508<br>
   <img src="step-90.png" width="512" alt="step 90: 👁 watched, 3.6 s after click at 240,508">

91. 👁 watched, 4.1 s after click at 240,508<br>
   <img src="step-91.png" width="512" alt="step 91: 👁 watched, 4.1 s after click at 240,508">

92. after: click at 240,508<br>
   <img src="step-92.png" width="512" alt="step 92: after: click at 240,508">

93. after: click at 494,712<br>
   <img src="step-93.png" width="512" alt="step 93: after: click at 494,712">

94. 👁 watched, 2.6 s after click at 359,712<br>
   <img src="step-94.png" width="512" alt="step 94: 👁 watched, 2.6 s after click at 359,712">

95. 👁 watched, 5.2 s after click at 359,712<br>
   <img src="step-95.png" width="512" alt="step 95: 👁 watched, 5.2 s after click at 359,712">

96. 👁 watched, 7.6 s after click at 359,712<br>
   <img src="step-96.png" width="512" alt="step 96: 👁 watched, 7.6 s after click at 359,712">

97. 👁 watched, click at 912,712<br>
   <img src="step-97.png" width="512" alt="step 97: 👁 watched, click at 912,712">

98. after: click at 359,712<br>
   <img src="step-98.png" width="512" alt="step 98: after: click at 359,712">

99. after: click at 840,712<br>
   <img src="step-99.png" width="512" alt="step 99: after: click at 840,712">

100. after: click at 950,712<br>
   <img src="step-100.png" width="512" alt="step 100: after: click at 950,712">

101. 👁 watched, 0.5 s after click at 240,508<br>
   <img src="step-101.png" width="512" alt="step 101: 👁 watched, 0.5 s after click at 240,508">

102. 👁 watched, 0.9 s after click at 240,508<br>
   <img src="step-102.png" width="512" alt="step 102: 👁 watched, 0.9 s after click at 240,508">

103. 👁 watched, 1.3 s after click at 240,508<br>
   <img src="step-103.png" width="512" alt="step 103: 👁 watched, 1.3 s after click at 240,508">

104. 👁 watched, 1.7 s after click at 240,508<br>
   <img src="step-104.png" width="512" alt="step 104: 👁 watched, 1.7 s after click at 240,508">

105. 👁 watched, click at 950,712<br>
   <img src="step-105.png" width="512" alt="step 105: 👁 watched, click at 950,712">

106. 👁 watched, 0.5 s after click at 950,712<br>
   <img src="step-106.png" width="512" alt="step 106: 👁 watched, 0.5 s after click at 950,712">

107. 👁 watched, 0.9 s after click at 950,712<br>
   <img src="step-107.png" width="512" alt="step 107: 👁 watched, 0.9 s after click at 950,712">

108. 👁 watched, 1.3 s after click at 950,712<br>
   <img src="step-108.png" width="512" alt="step 108: 👁 watched, 1.3 s after click at 950,712">

109. 👁 watched, 1.7 s after click at 950,712<br>
   <img src="step-109.png" width="512" alt="step 109: 👁 watched, 1.7 s after click at 950,712">

110. 👁 watched, 2.1 s after click at 950,712<br>
   <img src="step-110.png" width="512" alt="step 110: 👁 watched, 2.1 s after click at 950,712">

**The screen it ended on**, after: click at 240,508

<img src="final.png" width="512" alt="undoing a wake-up resumes the sleep: the final screen">
