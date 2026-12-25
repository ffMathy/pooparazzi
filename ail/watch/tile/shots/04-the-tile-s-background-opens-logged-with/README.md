# WatchTile · the tile's background opens logged with undo at once

✅ **Holds.** With a sleep just started from the Tile (title "Asleep · Undo"), a tap on the Tile's background opened the app on Logged "Asleep at 10:26 AM" with Undo. A tap on Undo there showed "Undone", and then Main followed, reading "Pee 7m ago" with "Start sleep" and no sleep running. The clock was slowed to 0.85 s a step while Undo was tapped, because in real time Logged closed before my tap reached it, then set back to real time.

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

- a sleep started from the Tile at 10:26 AM, taken back with Undo on Logged
- earlier sleeps started from the Tile between 10:22 and 10:26 AM, each ended with Woke up before the final try
- a food feed and a pee at 10:20 AM, already logged before this scenario

**Steps** (94)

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

6. 👁 watched, 0.6 s after click at 227,196<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.6 s after click at 227,196">

7. 👁 watched, 1.1 s after click at 227,196<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 227,196">

8. 👁 watched, 1.6 s after click at 227,196<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.6 s after click at 227,196">

9. after: click at 227,196<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,196">

10. after: click at 840,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 840,712">

11. after: wait 1.5 s<br>
   <img src="step-11.png" width="512" alt="step 11: after: wait 1.5 s">

12. after: wait 1.5 s<br>
   <img src="step-12.png" width="512" alt="step 12: after: wait 1.5 s">

13. 👁 watched, 0.6 s after wait 1 s<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after wait 1 s">

14. 👁 watched, 1.1 s after wait 1 s<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after wait 1 s">

15. 👁 watched, 1.6 s after wait 1 s<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.6 s after wait 1 s">

16. 👁 watched, 2.1 s after wait 1 s<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.1 s after wait 1 s">

17. 👁 watched, 2.6 s after wait 1 s<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.6 s after wait 1 s">

18. 👁 watched, click at 227,464<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 227,464">

19. 👁 watched, 0.6 s after click at 227,464<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.6 s after click at 227,464">

20. 👁 watched, 1.1 s after click at 227,464<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 227,464">

21. 👁 watched, click at 840,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 840,712">

22. after: wait 1 s<br>
   <img src="step-22.png" width="512" alt="step 22: after: wait 1 s">

23. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 0.6 s after click at 840,712">

24. 👁 watched, click at 227,464<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, click at 227,464">

25. after: click at 840,712<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 840,712">

26. after: click at 227,196<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 227,196">

27. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.6 s after click at 227,508">

28. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.1 s after click at 227,508">

29. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.6 s after click at 227,508">

30. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 2.1 s after click at 227,508">

31. 👁 watched, 2.6 s after click at 227,508<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 2.6 s after click at 227,508">

32. 👁 watched, 3.1 s after click at 227,508<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 3.1 s after click at 227,508">

33. 👁 watched, 3.6 s after click at 227,508<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 3.6 s after click at 227,508">

34. 👁 watched, 4.1 s after click at 227,508<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 4.1 s after click at 227,508">

35. after: click at 227,508<br>
   <img src="step-35.png" width="512" alt="step 35: after: click at 227,508">

36. after: click at 840,712<br>
   <img src="step-36.png" width="512" alt="step 36: after: click at 840,712">

37. after: click at 950,712<br>
   <img src="step-37.png" width="512" alt="step 37: after: click at 950,712">

38. after: click at 950,712<br>
   <img src="step-38.png" width="512" alt="step 38: after: click at 950,712">

39. 👁 watched, 0.6 s after click at 227,480<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 0.6 s after click at 227,480">

40. 👁 watched, 1.1 s after click at 227,480<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 1.1 s after click at 227,480">

41. 👁 watched, click at 840,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, click at 840,712">

42. after: click at 227,480<br>
   <img src="step-42.png" width="512" alt="step 42: after: click at 227,480">

43. after: click at 840,712<br>
   <img src="step-43.png" width="512" alt="step 43: after: click at 840,712">

44. after: click at 227,464<br>
   <img src="step-44.png" width="512" alt="step 44: after: click at 227,464">

45. after: click at 227,196<br>
   <img src="step-45.png" width="512" alt="step 45: after: click at 227,196">

46. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 0.6 s after click at 227,508">

47. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 1.1 s after click at 227,508">

48. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 1.6 s after click at 227,508">

49. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 2.1 s after click at 227,508">

50. 👁 watched, 2.6 s after click at 227,508<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 2.6 s after click at 227,508">

51. 👁 watched, 3.1 s after click at 227,508<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 3.1 s after click at 227,508">

52. after: click at 227,508<br>
   <img src="step-52.png" width="512" alt="step 52: after: click at 227,508">

53. after: click at 364,712<br>
   <img src="step-53.png" width="512" alt="step 53: after: click at 364,712">

54. after: click at 227,464<br>
   <img src="step-54.png" width="512" alt="step 54: after: click at 227,464">

55. after: click at 227,196<br>
   <img src="step-55.png" width="512" alt="step 55: after: click at 227,196">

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

62. after: click at 227,508<br>
   <img src="step-62.png" width="512" alt="step 62: after: click at 227,508">

63. after: click at 364,712<br>
   <img src="step-63.png" width="512" alt="step 63: after: click at 364,712">

64. after: click at 227,464<br>
   <img src="step-64.png" width="512" alt="step 64: after: click at 227,464">

65. after: click at 840,712<br>
   <img src="step-65.png" width="512" alt="step 65: after: click at 840,712">

66. after: click at 227,196<br>
   <img src="step-66.png" width="512" alt="step 66: after: click at 227,196">

67. after: wait 1 s<br>
   <img src="step-67.png" width="512" alt="step 67: after: wait 1 s">

68. 👁 watched, 0.6 s after wait 0.3 s<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, 0.6 s after wait 0.3 s">

69. 👁 watched, 1.1 s after wait 0.3 s<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, 1.1 s after wait 0.3 s">

70. 👁 watched, click at 227,508<br>
   <img src="step-70.png" width="512" alt="step 70: 👁 watched, click at 227,508">

71. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-71.png" width="512" alt="step 71: 👁 watched, 0.6 s after click at 227,508">

72. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-72.png" width="512" alt="step 72: 👁 watched, 1.1 s after click at 227,508">

73. 👁 watched, 1.5 s after click at 227,508<br>
   <img src="step-73.png" width="512" alt="step 73: 👁 watched, 1.5 s after click at 227,508">

74. 👁 watched, 2 s after click at 227,508<br>
   <img src="step-74.png" width="512" alt="step 74: 👁 watched, 2 s after click at 227,508">

75. 👁 watched, 2.5 s after click at 227,508<br>
   <img src="step-75.png" width="512" alt="step 75: 👁 watched, 2.5 s after click at 227,508">

76. 👁 watched, 3 s after click at 227,508<br>
   <img src="step-76.png" width="512" alt="step 76: 👁 watched, 3 s after click at 227,508">

77. 👁 watched, 3.5 s after click at 227,508<br>
   <img src="step-77.png" width="512" alt="step 77: 👁 watched, 3.5 s after click at 227,508">

78. 👁 watched, click at 840,712<br>
   <img src="step-78.png" width="512" alt="step 78: 👁 watched, click at 840,712">

79. 👁 watched, 0.5 s after click at 840,712<br>
   <img src="step-79.png" width="512" alt="step 79: 👁 watched, 0.5 s after click at 840,712">

80. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-80.png" width="512" alt="step 80: 👁 watched, 1.1 s after click at 840,712">

81. 👁 watched, 1.6 s after click at 840,712<br>
   <img src="step-81.png" width="512" alt="step 81: 👁 watched, 1.6 s after click at 840,712">

82. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-82.png" width="512" alt="step 82: 👁 watched, 2.1 s after click at 840,712">

83. 👁 watched, 2.5 s after click at 840,712<br>
   <img src="step-83.png" width="512" alt="step 83: 👁 watched, 2.5 s after click at 840,712">

84. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-84.png" width="512" alt="step 84: 👁 watched, 3.1 s after click at 840,712">

85. 👁 watched, 3.6 s after click at 840,712<br>
   <img src="step-85.png" width="512" alt="step 85: 👁 watched, 3.6 s after click at 840,712">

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

94. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-94.png" width="512" alt="step 94: 👁 watched, 4.1 s after click at 840,712">

**The screen it ended on**, after: wait 0.3 s

<img src="final.png" width="512" alt="the tile's background opens logged with undo at once: the final screen">
