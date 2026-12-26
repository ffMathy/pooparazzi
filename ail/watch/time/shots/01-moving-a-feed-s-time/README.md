# WatchTime · moving a feed's time

✅ **Holds.** Tapping the time on Logged opened Time, reading "Feed" over "1:00 AM" (the feed's time, also the clock's time) with −5m, +5m and Done. At first the screen reader listed −5m, +5m and Done all as disabled, and a tap on −5m then was ignored: Time still reads "Feed" over 1:00 AM. After the half second −5m and Done are enabled, while "5 minutes later" is still disabled, as the time is now.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: moving a feed's time
Given Logged for a food feed logged just now, after its first second
When the parent taps its time
Then Time reads "Feed" over the feed's time, with −5m, +5m and Done
And +5m can't be tapped, as the time is now, and for half a second nothing can be tapped
```

**Test data**

- a food feed logged just now on the watch, at 1:00 AM
- the app's test clock set to 0.3 s a step, to see Time's first half second

**Steps** (103)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 0.6 s after click at 227,271">

3. 👁 watched, 1.1 s after click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.1 s after click at 227,271">

4. 👁 watched, click at 227,484<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 227,484">

5. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 227,484">

6. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 227,484">

7. 👁 watched, 1.6 s after click at 227,484<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.6 s after click at 227,484">

8. after: click at 227,271<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,271">

9. after: click at 840,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 840,712">

10. after: wait 1 s<br>
   <img src="step-10.png" width="512" alt="step 10: after: wait 1 s">

11. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 227,484">

12. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 227,484">

13. 👁 watched, 1.6 s after click at 227,484<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.6 s after click at 227,484">

14. 👁 watched, click at 950,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 950,712">

15. 👁 watched, 0.3 s after click at 950,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.3 s after click at 950,712">

16. 👁 watched, 0.5 s after click at 950,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.5 s after click at 950,712">

17. 👁 watched, 0.7 s after click at 950,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.7 s after click at 950,712">

18. after: click at 227,484<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 227,484">

19. 👁 watched, 0.3 s after click at 250,382<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.3 s after click at 250,382">

20. 👁 watched, 0.5 s after click at 250,382<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 0.5 s after click at 250,382">

21. 👁 watched, 0.7 s after click at 250,382<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.7 s after click at 250,382">

22. 👁 watched, 0.9 s after click at 250,382<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.9 s after click at 250,382">

23. 👁 watched, 1.1 s after click at 250,382<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.1 s after click at 250,382">

24. 👁 watched, 1.3 s after click at 250,382<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.3 s after click at 250,382">

25. 👁 watched, click at 155,324<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, click at 155,324">

26. 👁 watched, 0.3 s after click at 155,324<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 0.3 s after click at 155,324">

27. 👁 watched, 0.5 s after click at 155,324<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.5 s after click at 155,324">

28. 👁 watched, 0.7 s after click at 155,324<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 0.7 s after click at 155,324">

29. 👁 watched, 0.9 s after click at 155,324<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 0.9 s after click at 155,324">

30. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.1 s after click at 155,324">

31. 👁 watched, 1.3 s after click at 155,324<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.3 s after click at 155,324">

32. 👁 watched, 1.5 s after click at 155,324<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.5 s after click at 155,324">

33. after: click at 250,382<br>
   <img src="step-33.png" width="512" alt="step 33: after: click at 250,382">

34. 👁 watched, 0.4 s after click at 75,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 0.4 s after click at 75,712">

35. 👁 watched, 0.7 s after click at 75,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 0.7 s after click at 75,712">

36. 👁 watched, 1 s after click at 75,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1 s after click at 75,712">

37. 👁 watched, 1.3 s after click at 75,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 1.3 s after click at 75,712">

38. 👁 watched, click at 950,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, click at 950,712">

39. 👁 watched, 0.4 s after click at 950,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 0.4 s after click at 950,712">

40. 👁 watched, 0.7 s after click at 950,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 0.7 s after click at 950,712">

41. 👁 watched, double-click at 155,345<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, double-click at 155,345">

42. 👁 watched, 0.3 s after double-click at 155,345<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 0.3 s after double-click at 155,345">

43. 👁 watched, 0.5 s after double-click at 155,345<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 0.5 s after double-click at 155,345">

44. 👁 watched, 0.7 s after double-click at 155,345<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 0.7 s after double-click at 155,345">

45. 👁 watched, 0.9 s after double-click at 155,345<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 0.9 s after double-click at 155,345">

46. 👁 watched, 1.1 s after double-click at 155,345<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 1.1 s after double-click at 155,345">

47. 👁 watched, 1.3 s after double-click at 155,345<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 1.3 s after double-click at 155,345">

48. 👁 watched, 1.5 s after double-click at 155,345<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 1.5 s after double-click at 155,345">

49. after: click at 75,712<br>
   <img src="step-49.png" width="512" alt="step 49: after: click at 75,712">

50. 👁 watched, 0.6 s after click at 75,712<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 0.6 s after click at 75,712">

51. 👁 watched, 1.1 s after click at 75,712<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 1.1 s after click at 75,712">

52. 👁 watched, 1.6 s after click at 75,712<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 1.6 s after click at 75,712">

53. 👁 watched, 2.1 s after click at 75,712<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 2.1 s after click at 75,712">

54. 👁 watched, click at 950,712<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, click at 950,712">

55. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 0.6 s after click at 950,712">

56. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 1.1 s after click at 950,712">

57. 👁 watched, click at 250,382<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, click at 250,382">

58. 👁 watched, 0.3 s after click at 250,382<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 0.3 s after click at 250,382">

59. 👁 watched, 0.5 s after click at 250,382<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 0.5 s after click at 250,382">

60. 👁 watched, 0.7 s after click at 250,382<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 0.7 s after click at 250,382">

61. 👁 watched, 0.9 s after click at 250,382<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 0.9 s after click at 250,382">

62. 👁 watched, 1.1 s after click at 250,382<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 1.1 s after click at 250,382">

63. 👁 watched, 1.3 s after click at 250,382<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, 1.3 s after click at 250,382">

64. 👁 watched, 1.5 s after click at 250,382<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, 1.5 s after click at 250,382">

65. 👁 watched, 1.7 s after click at 250,382<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 1.7 s after click at 250,382">

66. 👁 watched, 1.9 s after click at 250,382<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, 1.9 s after click at 250,382">

67. 👁 watched, 2.1 s after click at 250,382<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, 2.1 s after click at 250,382">

68. 👁 watched, 2.3 s after click at 250,382<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, 2.3 s after click at 250,382">

69. 👁 watched, 2.5 s after click at 250,382<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, 2.5 s after click at 250,382">

70. 👁 watched, 2.7 s after click at 250,382<br>
   <img src="step-70.png" width="512" alt="step 70: 👁 watched, 2.7 s after click at 250,382">

71. 👁 watched, 2.9 s after click at 250,382<br>
   <img src="step-71.png" width="512" alt="step 71: 👁 watched, 2.9 s after click at 250,382">

72. 👁 watched, 3.1 s after click at 250,382<br>
   <img src="step-72.png" width="512" alt="step 72: 👁 watched, 3.1 s after click at 250,382">

73. 👁 watched, click at 840,712<br>
   <img src="step-73.png" width="512" alt="step 73: 👁 watched, click at 840,712">

74. 👁 watched, 0.3 s after click at 840,712<br>
   <img src="step-74.png" width="512" alt="step 74: 👁 watched, 0.3 s after click at 840,712">

75. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-75.png" width="512" alt="step 75: 👁 watched, 0.6 s after click at 840,712">

76. 👁 watched, 0.8 s after click at 840,712<br>
   <img src="step-76.png" width="512" alt="step 76: 👁 watched, 0.8 s after click at 840,712">

77. 👁 watched, click at 75,712<br>
   <img src="step-77.png" width="512" alt="step 77: 👁 watched, click at 75,712">

78. 👁 watched, 0.4 s after click at 75,712<br>
   <img src="step-78.png" width="512" alt="step 78: 👁 watched, 0.4 s after click at 75,712">

79. 👁 watched, 0.7 s after click at 75,712<br>
   <img src="step-79.png" width="512" alt="step 79: 👁 watched, 0.7 s after click at 75,712">

80. 👁 watched, 1 s after click at 75,712<br>
   <img src="step-80.png" width="512" alt="step 80: 👁 watched, 1 s after click at 75,712">

81. 👁 watched, 1.3 s after click at 75,712<br>
   <img src="step-81.png" width="512" alt="step 81: 👁 watched, 1.3 s after click at 75,712">

82. 👁 watched, click at 950,712<br>
   <img src="step-82.png" width="512" alt="step 82: 👁 watched, click at 950,712">

83. 👁 watched, 0.4 s after click at 950,712<br>
   <img src="step-83.png" width="512" alt="step 83: 👁 watched, 0.4 s after click at 950,712">

84. 👁 watched, 0.7 s after click at 950,712<br>
   <img src="step-84.png" width="512" alt="step 84: 👁 watched, 0.7 s after click at 950,712">

85. 👁 watched, click at 950,712<br>
   <img src="step-85.png" width="512" alt="step 85: 👁 watched, click at 950,712">

86. 👁 watched, 0.4 s after click at 950,712<br>
   <img src="step-86.png" width="512" alt="step 86: 👁 watched, 0.4 s after click at 950,712">

87. 👁 watched, 0.7 s after click at 950,712<br>
   <img src="step-87.png" width="512" alt="step 87: 👁 watched, 0.7 s after click at 950,712">

88. 👁 watched, click at 950,712<br>
   <img src="step-88.png" width="512" alt="step 88: 👁 watched, click at 950,712">

89. 👁 watched, 0.4 s after click at 950,712<br>
   <img src="step-89.png" width="512" alt="step 89: 👁 watched, 0.4 s after click at 950,712">

90. 👁 watched, 0.7 s after click at 950,712<br>
   <img src="step-90.png" width="512" alt="step 90: 👁 watched, 0.7 s after click at 950,712">

91. 👁 watched, click at 250,382<br>
   <img src="step-91.png" width="512" alt="step 91: 👁 watched, click at 250,382">

92. 👁 watched, 0.3 s after click at 250,382<br>
   <img src="step-92.png" width="512" alt="step 92: 👁 watched, 0.3 s after click at 250,382">

93. 👁 watched, 0.5 s after click at 250,382<br>
   <img src="step-93.png" width="512" alt="step 93: 👁 watched, 0.5 s after click at 250,382">

94. 👁 watched, 0.7 s after click at 250,382<br>
   <img src="step-94.png" width="512" alt="step 94: 👁 watched, 0.7 s after click at 250,382">

95. 👁 watched, 0.9 s after click at 250,382<br>
   <img src="step-95.png" width="512" alt="step 95: 👁 watched, 0.9 s after click at 250,382">

96. 👁 watched, 1.1 s after click at 250,382<br>
   <img src="step-96.png" width="512" alt="step 96: 👁 watched, 1.1 s after click at 250,382">

97. 👁 watched, 1.3 s after click at 250,382<br>
   <img src="step-97.png" width="512" alt="step 97: 👁 watched, 1.3 s after click at 250,382">

98. 👁 watched, click at 155,324<br>
   <img src="step-98.png" width="512" alt="step 98: 👁 watched, click at 155,324">

99. 👁 watched, 0.3 s after click at 155,324<br>
   <img src="step-99.png" width="512" alt="step 99: 👁 watched, 0.3 s after click at 155,324">

100. 👁 watched, 0.5 s after click at 155,324<br>
   <img src="step-100.png" width="512" alt="step 100: 👁 watched, 0.5 s after click at 155,324">

101. 👁 watched, 0.7 s after click at 155,324<br>
   <img src="step-101.png" width="512" alt="step 101: 👁 watched, 0.7 s after click at 155,324">

102. 👁 watched, 0.9 s after click at 155,324<br>
   <img src="step-102.png" width="512" alt="step 102: 👁 watched, 0.9 s after click at 155,324">

103. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-103.png" width="512" alt="step 103: 👁 watched, 1.1 s after click at 155,324">

**The screen it ended on**, after: click at 75,712

<img src="final.png" width="512" alt="moving a feed's time: the final screen">
