# WatchTile · the tile's background opens logged with undo at once

✅ **Holds.** Tapping the Tile's background just after Start sleep opened Logged "Asleep at 6:26 PM" with Undo, which took a tap at once. It showed "Undone", then Main, which now reads "No feeds yet", "No diapers yet" and "Start sleep" with no sleep running. The simulator's clock was slowed to 0.85 s a step to tap Undo before Logged closed, then set back to real time, when "Undone" gave way to Main.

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

- a new watch with nothing logged
- a sleep started from the Tile at 6:26 PM, then taken back with Undo on Logged

**Steps** (104)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 364,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 364,712">

4. 👁 watched, 0.6 s after click at 227,464<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.6 s after click at 227,464">

5. 👁 watched, 1.1 s after click at 227,464<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 227,464">

6. 👁 watched, click at 227,150<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 227,150">

7. 👁 watched, 0.6 s after click at 227,150<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 227,150">

8. 👁 watched, 1.1 s after click at 227,150<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 227,150">

9. after: click at 227,464<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,464">

10. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 227,508">

11. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 227,508">

12. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.6 s after click at 227,508">

13. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after click at 227,508">

14. 👁 watched, 2.6 s after click at 227,508<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.6 s after click at 227,508">

15. 👁 watched, 3.1 s after click at 227,508<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 3.1 s after click at 227,508">

16. 👁 watched, 3.6 s after click at 227,508<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 3.6 s after click at 227,508">

17. 👁 watched, 4.1 s after click at 227,508<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 4.1 s after click at 227,508">

18. 👁 watched, 4.6 s after click at 227,508<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 4.6 s after click at 227,508">

19. 👁 watched, 5.1 s after click at 227,508<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 5.1 s after click at 227,508">

20. after: click at 227,508<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 227,508">

21. after: click at 572,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 572,712">

22. after: click at 364,712<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 364,712">

23. after: click at 227,464<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 227,464">

24. after: click at 227,150<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 227,150">

25. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 0.6 s after click at 227,508">

26. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.1 s after click at 227,508">

27. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.6 s after click at 227,508">

28. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 2.1 s after click at 227,508">

29. 👁 watched, 2.6 s after click at 227,508<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 2.6 s after click at 227,508">

30. 👁 watched, 3.1 s after click at 227,508<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 3.1 s after click at 227,508">

31. 👁 watched, 3.6 s after click at 227,508<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 3.6 s after click at 227,508">

32. 👁 watched, 4.1 s after click at 227,508<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 4.1 s after click at 227,508">

33. 👁 watched, 4.6 s after click at 227,508<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 4.6 s after click at 227,508">

34. 👁 watched, 5.1 s after click at 227,508<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 5.1 s after click at 227,508">

35. after: click at 227,508<br>
   <img src="step-35.png" width="512" alt="step 35: after: click at 227,508">

36. after: click at 840,712<br>
   <img src="step-36.png" width="512" alt="step 36: after: click at 840,712">

37. after: click at 572,712<br>
   <img src="step-37.png" width="512" alt="step 37: after: click at 572,712">

38. after: click at 840,712<br>
   <img src="step-38.png" width="512" alt="step 38: after: click at 840,712">

39. after: wait 2 s<br>
   <img src="step-39.png" width="512" alt="step 39: after: wait 2 s">

40. after: wait 1 s<br>
   <img src="step-40.png" width="512" alt="step 40: after: wait 1 s">

41. after: click at 840,712<br>
   <img src="step-41.png" width="512" alt="step 41: after: click at 840,712">

42. after: click at 227,464<br>
   <img src="step-42.png" width="512" alt="step 42: after: click at 227,464">

43. 👁 watched, 0.6 s after wait 1 s<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 0.6 s after wait 1 s">

44. 👁 watched, 1.1 s after wait 1 s<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 1.1 s after wait 1 s">

45. 👁 watched, 1.6 s after wait 1 s<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 1.6 s after wait 1 s">

46. 👁 watched, 2.1 s after wait 1 s<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 2.1 s after wait 1 s">

47. 👁 watched, 2.6 s after wait 1 s<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 2.6 s after wait 1 s">

48. 👁 watched, click at 950,712<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, click at 950,712">

49. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 0.6 s after click at 950,712">

50. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 1.1 s after click at 950,712">

51. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 1.6 s after click at 950,712">

52. 👁 watched, click at 227,464<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, click at 227,464">

53. 👁 watched, 1.1 s after click at 227,464<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 1.1 s after click at 227,464">

54. 👁 watched, 2.1 s after click at 227,464<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 2.1 s after click at 227,464">

55. 👁 watched, 3.1 s after click at 227,464<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 3.1 s after click at 227,464">

56. 👁 watched, 4.1 s after click at 227,464<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 4.1 s after click at 227,464">

57. 👁 watched, 5.1 s after click at 227,464<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 5.1 s after click at 227,464">

58. 👁 watched, click at 840,712<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, click at 840,712">

59. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 1.1 s after click at 840,712">

60. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 2.1 s after click at 840,712">

61. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 3.1 s after click at 840,712">

62. 👁 watched, click at 572,712<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, click at 572,712">

63. after: wait 1 s<br>
   <img src="step-63.png" width="512" alt="step 63: after: wait 1 s">

64. after: click at 364,712<br>
   <img src="step-64.png" width="512" alt="step 64: after: click at 364,712">

65. after: click at 840,712<br>
   <img src="step-65.png" width="512" alt="step 65: after: click at 840,712">

66. after: click at 227,150<br>
   <img src="step-66.png" width="512" alt="step 66: after: click at 227,150">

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

74. 👁 watched, 4.1 s after click at 227,508<br>
   <img src="step-74.png" width="512" alt="step 74: 👁 watched, 4.1 s after click at 227,508">

75. 👁 watched, 4.6 s after click at 227,508<br>
   <img src="step-75.png" width="512" alt="step 75: 👁 watched, 4.6 s after click at 227,508">

76. 👁 watched, wait 1 s<br>
   <img src="step-76.png" width="512" alt="step 76: 👁 watched, wait 1 s">

77. 👁 watched, 0.6 s after wait 1 s<br>
   <img src="step-77.png" width="512" alt="step 77: 👁 watched, 0.6 s after wait 1 s">

78. 👁 watched, 1.1 s after wait 1 s<br>
   <img src="step-78.png" width="512" alt="step 78: 👁 watched, 1.1 s after wait 1 s">

79. 👁 watched, 1.6 s after wait 1 s<br>
   <img src="step-79.png" width="512" alt="step 79: 👁 watched, 1.6 s after wait 1 s">

80. 👁 watched, 2.1 s after wait 1 s<br>
   <img src="step-80.png" width="512" alt="step 80: 👁 watched, 2.1 s after wait 1 s">

81. 👁 watched, 2.6 s after wait 1 s<br>
   <img src="step-81.png" width="512" alt="step 81: 👁 watched, 2.6 s after wait 1 s">

82. 👁 watched, 3.1 s after wait 1 s<br>
   <img src="step-82.png" width="512" alt="step 82: 👁 watched, 3.1 s after wait 1 s">

83. 👁 watched, 3.6 s after wait 1 s<br>
   <img src="step-83.png" width="512" alt="step 83: 👁 watched, 3.6 s after wait 1 s">

84. 👁 watched, 4.1 s after wait 1 s<br>
   <img src="step-84.png" width="512" alt="step 84: 👁 watched, 4.1 s after wait 1 s">

85. 👁 watched, 4.6 s after wait 1 s<br>
   <img src="step-85.png" width="512" alt="step 85: 👁 watched, 4.6 s after wait 1 s">

86. 👁 watched, click at 840,712<br>
   <img src="step-86.png" width="512" alt="step 86: 👁 watched, click at 840,712">

87. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-87.png" width="512" alt="step 87: 👁 watched, 0.6 s after click at 840,712">

88. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-88.png" width="512" alt="step 88: 👁 watched, 1.1 s after click at 840,712">

89. 👁 watched, 1.6 s after click at 840,712<br>
   <img src="step-89.png" width="512" alt="step 89: 👁 watched, 1.6 s after click at 840,712">

90. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-90.png" width="512" alt="step 90: 👁 watched, 2.1 s after click at 840,712">

91. 👁 watched, 2.6 s after click at 840,712<br>
   <img src="step-91.png" width="512" alt="step 91: 👁 watched, 2.6 s after click at 840,712">

92. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-92.png" width="512" alt="step 92: 👁 watched, 3.1 s after click at 840,712">

93. 👁 watched, 3.6 s after click at 840,712<br>
   <img src="step-93.png" width="512" alt="step 93: 👁 watched, 3.6 s after click at 840,712">

94. 👁 watched, click at 840,712<br>
   <img src="step-94.png" width="512" alt="step 94: 👁 watched, click at 840,712">

95. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-95.png" width="512" alt="step 95: 👁 watched, 0.6 s after click at 840,712">

96. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-96.png" width="512" alt="step 96: 👁 watched, 1.1 s after click at 840,712">

97. 👁 watched, 1.6 s after click at 840,712<br>
   <img src="step-97.png" width="512" alt="step 97: 👁 watched, 1.6 s after click at 840,712">

98. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-98.png" width="512" alt="step 98: 👁 watched, 2.1 s after click at 840,712">

99. 👁 watched, 2.6 s after click at 840,712<br>
   <img src="step-99.png" width="512" alt="step 99: 👁 watched, 2.6 s after click at 840,712">

100. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-100.png" width="512" alt="step 100: 👁 watched, 3.1 s after click at 840,712">

101. 👁 watched, 3.6 s after click at 840,712<br>
   <img src="step-101.png" width="512" alt="step 101: 👁 watched, 3.6 s after click at 840,712">

102. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-102.png" width="512" alt="step 102: 👁 watched, 4.1 s after click at 840,712">

103. 👁 watched, 4.6 s after click at 840,712<br>
   <img src="step-103.png" width="512" alt="step 103: 👁 watched, 4.6 s after click at 840,712">

104. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-104.png" width="512" alt="step 104: 👁 watched, 5.1 s after click at 840,712">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="the tile's background opens logged with undo at once: the final screen">
