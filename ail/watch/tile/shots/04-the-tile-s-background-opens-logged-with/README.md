# WatchTile · the tile's background opens logged with undo at once

✅ **Holds.** With a sleep just started from the Tile, tapping the Tile's background opened Logged on "Asleep at 8:27 AM" with Undo, and Undo took a tap at once. It showed "Undone", then Main with "No feeds yet", "No diapers yet" and "Start sleep", with no sleep running.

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

- a sleep started from the Tile at 8:27 AM on a watch with no feeds or diapers logged, then undone from Logged
- the preview's Clock set to 0.85 s a step, so Logged stayed open long enough to tap Undo

**Steps** (95)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 364,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 364,712">

4. after: click at 227,464<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,464">

5. 👁 watched, 0.6 s after click at 227,150<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 227,150">

6. 👁 watched, 1.1 s after click at 227,150<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 227,150">

7. 👁 watched, 1.6 s after click at 227,150<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.6 s after click at 227,150">

8. after: click at 227,150<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,150">

9. after: click at 840,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 840,712">

10. after: click at 572,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 572,712">

11. after: click at 840,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 840,712">

12. after: wait 1.5 s<br>
   <img src="step-12.png" width="512" alt="step 12: after: wait 1.5 s">

13. after: wait 0.5 s<br>
   <img src="step-13.png" width="512" alt="step 13: after: wait 0.5 s">

14. after: click at 572,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 572,712">

15. after: click at 364,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 364,712">

16. after: click at 227,464<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 227,464">

17. after: wait 0.2 s<br>
   <img src="step-17.png" width="512" alt="step 17: after: wait 0.2 s">

18. after: click at 572,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 572,712">

19. after: click at 364,712<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 364,712">

20. after: click at 227,464<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 227,464">

21. 👁 watched, 0.4 s after click at 227,150<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.4 s after click at 227,150">

22. 👁 watched, 0.7 s after click at 227,150<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.7 s after click at 227,150">

23. after: click at 227,150<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 227,150">

24. 👁 watched, 0.5 s after click at 227,508<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.5 s after click at 227,508">

25. 👁 watched, 0.9 s after click at 227,508<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 0.9 s after click at 227,508">

26. 👁 watched, 1.3 s after click at 227,508<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.3 s after click at 227,508">

27. 👁 watched, 1.7 s after click at 227,508<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.7 s after click at 227,508">

28. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 2.1 s after click at 227,508">

29. 👁 watched, 2.5 s after click at 227,508<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 2.5 s after click at 227,508">

30. 👁 watched, 2.9 s after click at 227,508<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 2.9 s after click at 227,508">

31. 👁 watched, 3.3 s after click at 227,508<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 3.3 s after click at 227,508">

32. 👁 watched, 3.7 s after click at 227,508<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 3.7 s after click at 227,508">

33. 👁 watched, 4.1 s after click at 227,508<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 4.1 s after click at 227,508">

34. after: click at 227,508<br>
   <img src="step-34.png" width="512" alt="step 34: after: click at 227,508">

35. after: click at 364,712<br>
   <img src="step-35.png" width="512" alt="step 35: after: click at 364,712">

36. after: click at 840,712<br>
   <img src="step-36.png" width="512" alt="step 36: after: click at 840,712">

37. 👁 watched, 0.3 s after click at 227,464<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 0.3 s after click at 227,464">

38. 👁 watched, click at 227,150<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, click at 227,150">

39. after: click at 227,464<br>
   <img src="step-39.png" width="512" alt="step 39: after: click at 227,464">

40. after: click at 227,150<br>
   <img src="step-40.png" width="512" alt="step 40: after: click at 227,150">

41. after: click at 227,480<br>
   <img src="step-41.png" width="512" alt="step 41: after: click at 227,480">

42. after: wait 0.3 s<br>
   <img src="step-42.png" width="512" alt="step 42: after: wait 0.3 s">

43. after: wait 0.2 s<br>
   <img src="step-43.png" width="512" alt="step 43: after: wait 0.2 s">

44. after: click at 840,712<br>
   <img src="step-44.png" width="512" alt="step 44: after: click at 840,712">

45. 👁 watched, 0.4 s after wait 0.3 s<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 0.4 s after wait 0.3 s">

46. 👁 watched, 0.7 s after wait 0.3 s<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 0.7 s after wait 0.3 s">

47. 👁 watched, 1 s after wait 0.3 s<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 1 s after wait 0.3 s">

48. 👁 watched, click at 716,330<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, click at 716,330">

49. 👁 watched, 0.4 s after click at 716,330<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 0.4 s after click at 716,330">

50. 👁 watched, click at 227,464<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, click at 227,464">

51. 👁 watched, 0.4 s after click at 227,464<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 0.4 s after click at 227,464">

52. 👁 watched, click at 572,712<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, click at 572,712">

53. after: wait 0.3 s<br>
   <img src="step-53.png" width="512" alt="step 53: after: wait 0.3 s">

54. after: click at 364,712<br>
   <img src="step-54.png" width="512" alt="step 54: after: click at 364,712">

55. after: click at 227,464<br>
   <img src="step-55.png" width="512" alt="step 55: after: click at 227,464">

56. after: click at 227,150<br>
   <img src="step-56.png" width="512" alt="step 56: after: click at 227,150">

57. 👁 watched, 0.5 s after click at 227,508<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 0.5 s after click at 227,508">

58. 👁 watched, 0.9 s after click at 227,508<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 0.9 s after click at 227,508">

59. 👁 watched, 1.3 s after click at 227,508<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 1.3 s after click at 227,508">

60. 👁 watched, 1.7 s after click at 227,508<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 1.7 s after click at 227,508">

61. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 2.1 s after click at 227,508">

62. 👁 watched, 2.5 s after click at 227,508<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 2.5 s after click at 227,508">

63. 👁 watched, 2.9 s after click at 227,508<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, 2.9 s after click at 227,508">

64. 👁 watched, 3.3 s after click at 227,508<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, 3.3 s after click at 227,508">

65. 👁 watched, 3.7 s after click at 227,508<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 3.7 s after click at 227,508">

66. 👁 watched, 4.1 s after click at 227,508<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, 4.1 s after click at 227,508">

67. after: click at 227,508<br>
   <img src="step-67.png" width="512" alt="step 67: after: click at 227,508">

68. after: click at 364,712<br>
   <img src="step-68.png" width="512" alt="step 68: after: click at 364,712">

69. after: click at 840,712<br>
   <img src="step-69.png" width="512" alt="step 69: after: click at 840,712">

70. after: click at 227,150<br>
   <img src="step-70.png" width="512" alt="step 70: after: click at 227,150">

71. 👁 watched, 0.5 s after click at 227,508<br>
   <img src="step-71.png" width="512" alt="step 71: 👁 watched, 0.5 s after click at 227,508">

72. 👁 watched, 0.9 s after click at 227,508<br>
   <img src="step-72.png" width="512" alt="step 72: 👁 watched, 0.9 s after click at 227,508">

73. 👁 watched, 1.3 s after click at 227,508<br>
   <img src="step-73.png" width="512" alt="step 73: 👁 watched, 1.3 s after click at 227,508">

74. 👁 watched, 1.7 s after click at 227,508<br>
   <img src="step-74.png" width="512" alt="step 74: 👁 watched, 1.7 s after click at 227,508">

75. 👁 watched, 2 s after click at 227,508<br>
   <img src="step-75.png" width="512" alt="step 75: 👁 watched, 2 s after click at 227,508">

76. 👁 watched, 2.4 s after click at 227,508<br>
   <img src="step-76.png" width="512" alt="step 76: 👁 watched, 2.4 s after click at 227,508">

77. 👁 watched, 2.9 s after click at 227,508<br>
   <img src="step-77.png" width="512" alt="step 77: 👁 watched, 2.9 s after click at 227,508">

78. 👁 watched, 3.3 s after click at 227,508<br>
   <img src="step-78.png" width="512" alt="step 78: 👁 watched, 3.3 s after click at 227,508">

79. 👁 watched, 3.6 s after click at 227,508<br>
   <img src="step-79.png" width="512" alt="step 79: 👁 watched, 3.6 s after click at 227,508">

80. 👁 watched, hover over at 716,330<br>
   <img src="step-80.png" width="512" alt="step 80: 👁 watched, hover over at 716,330">

81. 👁 watched, 0.6 s after hover over at 716,330<br>
   <img src="step-81.png" width="512" alt="step 81: 👁 watched, 0.6 s after hover over at 716,330">

82. 👁 watched, 1.1 s after hover over at 716,330<br>
   <img src="step-82.png" width="512" alt="step 82: 👁 watched, 1.1 s after hover over at 716,330">

83. 👁 watched, 1.6 s after hover over at 716,330<br>
   <img src="step-83.png" width="512" alt="step 83: 👁 watched, 1.6 s after hover over at 716,330">

84. 👁 watched, 2.1 s after hover over at 716,330<br>
   <img src="step-84.png" width="512" alt="step 84: 👁 watched, 2.1 s after hover over at 716,330">

85. 👁 watched, 2.6 s after hover over at 716,330<br>
   <img src="step-85.png" width="512" alt="step 85: 👁 watched, 2.6 s after hover over at 716,330">

86. 👁 watched, click at 716,330<br>
   <img src="step-86.png" width="512" alt="step 86: 👁 watched, click at 716,330">

87. 👁 watched, 0.6 s after click at 716,330<br>
   <img src="step-87.png" width="512" alt="step 87: 👁 watched, 0.6 s after click at 716,330">

88. 👁 watched, 1.1 s after click at 716,330<br>
   <img src="step-88.png" width="512" alt="step 88: 👁 watched, 1.1 s after click at 716,330">

89. 👁 watched, 1.6 s after click at 716,330<br>
   <img src="step-89.png" width="512" alt="step 89: 👁 watched, 1.6 s after click at 716,330">

90. 👁 watched, click at 950,712<br>
   <img src="step-90.png" width="512" alt="step 90: 👁 watched, click at 950,712">

91. 👁 watched, 0.5 s after click at 950,712<br>
   <img src="step-91.png" width="512" alt="step 91: 👁 watched, 0.5 s after click at 950,712">

92. 👁 watched, 0.9 s after click at 950,712<br>
   <img src="step-92.png" width="512" alt="step 92: 👁 watched, 0.9 s after click at 950,712">

93. 👁 watched, 1.3 s after click at 950,712<br>
   <img src="step-93.png" width="512" alt="step 93: 👁 watched, 1.3 s after click at 950,712">

94. 👁 watched, 1.7 s after click at 950,712<br>
   <img src="step-94.png" width="512" alt="step 94: 👁 watched, 1.7 s after click at 950,712">

95. 👁 watched, 2.1 s after click at 950,712<br>
   <img src="step-95.png" width="512" alt="step 95: 👁 watched, 2.1 s after click at 950,712">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="the tile's background opens logged with undo at once: the final screen">
