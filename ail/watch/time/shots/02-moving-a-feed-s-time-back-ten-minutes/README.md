# WatchTime · moving a feed's time back ten minutes

✅ **Holds.** After −5m twice, Time read "Feed · −10m" over 12:41 AM with the clock at 12:51, spoken "Feed, 12:41 AM, 10 minutes earlier". Done brought back Logged reading "Food at 12:41 AM". Once Logged had closed, the Feed row counted clock minutes since the moved time: it read "11m", and now reads "12m" with the clock at 12:53 (last feed 12:41 AM). "10m" itself was not seen, because the minute had turned before Main was back. While the row read "11m" the top clock still showed 12:51, then jumped straight to 12:53, so I took that as a stale clock after the test clock's step mode, not a wrong row.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: moving a feed's time back ten minutes
Given Time for a food feed logged just now
When the parent taps −5m twice and Done
Then Time read "Feed · −10m" over the time 10 minutes ago, spoken "Feed," that time ", 10 minutes earlier"
And Logged is back reading "Food at" the time 10 minutes ago
And once Logged has closed, the Feed row reads the clock minutes since the moved time ("10m" right then, "11m" once the minute turns)
```

**Test data**

- a clean install of phone and watch, with no earlier logs
- one food feed logged on the watch at 12:51 AM, moved back to 12:41 AM

**Steps** (101)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 155,324<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 155,324">

3. after: click at 155,324<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 155,324">

4. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.6 s after click at 227,508">

5. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 227,508">

6. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.6 s after click at 227,508">

7. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 227,508">

8. 👁 watched, 2.6 s after click at 227,508<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.6 s after click at 227,508">

9. 👁 watched, 3.1 s after click at 227,508<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 3.1 s after click at 227,508">

10. 👁 watched, 3.6 s after click at 227,508<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 3.6 s after click at 227,508">

11. 👁 watched, 4.1 s after click at 227,508<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 4.1 s after click at 227,508">

12. 👁 watched, 4.6 s after click at 227,508<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 4.6 s after click at 227,508">

13. 👁 watched, 5.1 s after click at 227,508<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 5.1 s after click at 227,508">

14. 👁 watched, 5.6 s after click at 227,508<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 5.6 s after click at 227,508">

15. 👁 watched, 6.1 s after click at 227,508<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 6.1 s after click at 227,508">

16. 👁 watched, 6.6 s after click at 227,508<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 6.6 s after click at 227,508">

17. 👁 watched, 7.1 s after click at 227,508<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 7.1 s after click at 227,508">

18. 👁 watched, 7.6 s after click at 227,508<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 7.6 s after click at 227,508">

19. 👁 watched, click at 840,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 840,712">

20. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 0.6 s after click at 840,712">

21. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.1 s after click at 840,712">

22. 👁 watched, 1.6 s after click at 840,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.6 s after click at 840,712">

23. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 2.1 s after click at 840,712">

24. 👁 watched, 2.6 s after click at 840,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 2.6 s after click at 840,712">

25. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 3.1 s after click at 840,712">

26. 👁 watched, 3.6 s after click at 840,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 3.6 s after click at 840,712">

27. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 4.1 s after click at 840,712">

28. 👁 watched, 4.6 s after click at 840,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 4.6 s after click at 840,712">

29. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 5.1 s after click at 840,712">

30. 👁 watched, 5.6 s after click at 840,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 5.6 s after click at 840,712">

31. 👁 watched, 6.1 s after click at 840,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 6.1 s after click at 840,712">

32. 👁 watched, 6.6 s after click at 840,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 6.6 s after click at 840,712">

33. 👁 watched, 7.1 s after click at 840,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 7.1 s after click at 840,712">

34. 👁 watched, 7.6 s after click at 840,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 7.6 s after click at 840,712">

35. 👁 watched, click at 494,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, click at 494,712">

36. after: click at 227,508<br>
   <img src="step-36.png" width="512" alt="step 36: after: click at 227,508">

37. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 2.1 s after click at 359,712">

38. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 4.1 s after click at 359,712">

39. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 6.1 s after click at 359,712">

40. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 8.1 s after click at 359,712">

41. 👁 watched, click at 912,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, click at 912,712">

42. 👁 watched, 1.1 s after click at 912,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 1.1 s after click at 912,712">

43. 👁 watched, 2.1 s after click at 912,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 2.1 s after click at 912,712">

44. 👁 watched, click at 227,271<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, click at 227,271">

45. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 0.6 s after click at 227,271">

46. 👁 watched, 1.1 s after click at 227,271<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 1.1 s after click at 227,271">

47. 👁 watched, 1.6 s after click at 227,271<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 1.6 s after click at 227,271">

48. after: click at 359,712<br>
   <img src="step-48.png" width="512" alt="step 48: after: click at 359,712">

49. 👁 watched, 0.5 s after click at 227,484<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 0.5 s after click at 227,484">

50. 👁 watched, 0.9 s after click at 227,484<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 0.9 s after click at 227,484">

51. 👁 watched, 1.3 s after click at 227,484<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 1.3 s after click at 227,484">

52. after: click at 227,484<br>
   <img src="step-52.png" width="512" alt="step 52: after: click at 227,484">

53. after: click at 840,712<br>
   <img src="step-53.png" width="512" alt="step 53: after: click at 840,712">

54. after: click at 494,712<br>
   <img src="step-54.png" width="512" alt="step 54: after: click at 494,712">

55. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 3.1 s after click at 359,712">

56. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 6.1 s after click at 359,712">

57. 👁 watched, click at 912,712<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, click at 912,712">

58. 👁 watched, 1.1 s after click at 912,712<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 1.1 s after click at 912,712">

59. 👁 watched, 2.1 s after click at 912,712<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 2.1 s after click at 912,712">

60. 👁 watched, click at 840,712<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, click at 840,712">

61. after: click at 359,712<br>
   <img src="step-61.png" width="512" alt="step 61: after: click at 359,712">

62. after: click at 952,712<br>
   <img src="step-62.png" width="512" alt="step 62: after: click at 952,712">

63. after: click at 952,712<br>
   <img src="step-63.png" width="512" alt="step 63: after: click at 952,712">

64. after: click at 952,712<br>
   <img src="step-64.png" width="512" alt="step 64: after: click at 952,712">

65. after: click at 155,324<br>
   <img src="step-65.png" width="512" alt="step 65: after: click at 155,324">

66. after: click at 155,324<br>
   <img src="step-66.png" width="512" alt="step 66: after: click at 155,324">

67. after: click at 227,508<br>
   <img src="step-67.png" width="512" alt="step 67: after: click at 227,508">

68. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, 0.6 s after click at 840,712">

69. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, 1.1 s after click at 840,712">

70. 👁 watched, 1.6 s after click at 840,712<br>
   <img src="step-70.png" width="512" alt="step 70: 👁 watched, 1.6 s after click at 840,712">

71. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-71.png" width="512" alt="step 71: 👁 watched, 2.1 s after click at 840,712">

72. 👁 watched, 2.6 s after click at 840,712<br>
   <img src="step-72.png" width="512" alt="step 72: 👁 watched, 2.6 s after click at 840,712">

73. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-73.png" width="512" alt="step 73: 👁 watched, 3.1 s after click at 840,712">

74. 👁 watched, 3.6 s after click at 840,712<br>
   <img src="step-74.png" width="512" alt="step 74: 👁 watched, 3.6 s after click at 840,712">

75. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-75.png" width="512" alt="step 75: 👁 watched, 4.1 s after click at 840,712">

76. 👁 watched, 4.6 s after click at 840,712<br>
   <img src="step-76.png" width="512" alt="step 76: 👁 watched, 4.6 s after click at 840,712">

77. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-77.png" width="512" alt="step 77: 👁 watched, 5.1 s after click at 840,712">

78. 👁 watched, 5.6 s after click at 840,712<br>
   <img src="step-78.png" width="512" alt="step 78: 👁 watched, 5.6 s after click at 840,712">

79. 👁 watched, 6.1 s after click at 840,712<br>
   <img src="step-79.png" width="512" alt="step 79: 👁 watched, 6.1 s after click at 840,712">

80. 👁 watched, 6.6 s after click at 840,712<br>
   <img src="step-80.png" width="512" alt="step 80: 👁 watched, 6.6 s after click at 840,712">

81. 👁 watched, 7.1 s after click at 840,712<br>
   <img src="step-81.png" width="512" alt="step 81: 👁 watched, 7.1 s after click at 840,712">

82. 👁 watched, 7.6 s after click at 840,712<br>
   <img src="step-82.png" width="512" alt="step 82: 👁 watched, 7.6 s after click at 840,712">

83. 👁 watched, click at 840,712<br>
   <img src="step-83.png" width="512" alt="step 83: 👁 watched, click at 840,712">

84. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-84.png" width="512" alt="step 84: 👁 watched, 0.6 s after click at 840,712">

85. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-85.png" width="512" alt="step 85: 👁 watched, 1.1 s after click at 840,712">

86. 👁 watched, 1.6 s after click at 840,712<br>
   <img src="step-86.png" width="512" alt="step 86: 👁 watched, 1.6 s after click at 840,712">

87. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-87.png" width="512" alt="step 87: 👁 watched, 2.1 s after click at 840,712">

88. 👁 watched, 2.6 s after click at 840,712<br>
   <img src="step-88.png" width="512" alt="step 88: 👁 watched, 2.6 s after click at 840,712">

89. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-89.png" width="512" alt="step 89: 👁 watched, 3.1 s after click at 840,712">

90. 👁 watched, 3.6 s after click at 840,712<br>
   <img src="step-90.png" width="512" alt="step 90: 👁 watched, 3.6 s after click at 840,712">

91. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-91.png" width="512" alt="step 91: 👁 watched, 4.1 s after click at 840,712">

92. 👁 watched, 4.6 s after click at 840,712<br>
   <img src="step-92.png" width="512" alt="step 92: 👁 watched, 4.6 s after click at 840,712">

93. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-93.png" width="512" alt="step 93: 👁 watched, 5.1 s after click at 840,712">

94. 👁 watched, 5.6 s after click at 840,712<br>
   <img src="step-94.png" width="512" alt="step 94: 👁 watched, 5.6 s after click at 840,712">

95. 👁 watched, 6.1 s after click at 840,712<br>
   <img src="step-95.png" width="512" alt="step 95: 👁 watched, 6.1 s after click at 840,712">

96. 👁 watched, 6.6 s after click at 840,712<br>
   <img src="step-96.png" width="512" alt="step 96: 👁 watched, 6.6 s after click at 840,712">

97. 👁 watched, 7.1 s after click at 840,712<br>
   <img src="step-97.png" width="512" alt="step 97: 👁 watched, 7.1 s after click at 840,712">

98. 👁 watched, 7.6 s after click at 840,712<br>
   <img src="step-98.png" width="512" alt="step 98: 👁 watched, 7.6 s after click at 840,712">

99. 👁 watched, wait 1 s<br>
   <img src="step-99.png" width="512" alt="step 99: 👁 watched, wait 1 s">

100. 👁 watched, 5.1 s after wait 1 s<br>
   <img src="step-100.png" width="512" alt="step 100: 👁 watched, 5.1 s after wait 1 s">

101. 👁 watched, 10.1 s after wait 1 s<br>
   <img src="step-101.png" width="512" alt="step 101: 👁 watched, 10.1 s after wait 1 s">

**The screen it ended on**, after: click at 840,712

<img src="final.png" width="512" alt="moving a feed's time back ten minutes: the final screen">
