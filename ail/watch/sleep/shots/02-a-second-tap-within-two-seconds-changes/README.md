# WatchSleep · a second tap within two seconds changes nothing on the watch

✅ **Holds.** Tapping Woke up about 1.5 s after the sleep started, with Logged closed by a background tap, turned the edge button to "Already" over "asleep", spoken "Already asleep", while the title stayed "Asleep &lt;1m". About two seconds of app time later the button reads "Woke up" again, spoken "Woke up, end sleep · Asleep since 11:03 AM", and the title still reads "Asleep &lt;1m", so the sleep kept running.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a second tap within two seconds changes nothing on the watch
Given a sleep started a second ago, its Logged closed with a tap on the background
When the parent taps Woke up
Then the sleep edge button reads "Already" over "asleep", spoken "Already asleep", and the sleep keeps running
And two seconds later it reads "Woke up" again
```

**Test data**

- a sleep started on the watch at 11:03 AM, its Logged closed with a tap on the background
- the app's test clock set to 0.3 s a step, to tap Woke up within two seconds of the start
- earlier short sleeps cancelled or undone to get back to awake

**Steps** (102)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 840,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 840,712">

3. after: wait 0.5 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 0.5 s">

4. after: wait 1 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1 s">

5. 👁 watched, 0.6 s after click at 60,300<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 60,300">

6. 👁 watched, 1.1 s after click at 60,300<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 60,300">

7. 👁 watched, 1.6 s after click at 60,300<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.6 s after click at 60,300">

8. 👁 watched, wait 0.3 s<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, wait 0.3 s">

9. after: click at 60,300<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 60,300">

10. 👁 watched, 0.5 s after click at 227,490<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.5 s after click at 227,490">

11. 👁 watched, 0.9 s after click at 227,490<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.9 s after click at 227,490">

12. 👁 watched, 1.2 s after click at 227,490<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.2 s after click at 227,490">

13. 👁 watched, 1.7 s after click at 227,490<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.7 s after click at 227,490">

14. 👁 watched, 2 s after click at 227,490<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2 s after click at 227,490">

15. 👁 watched, 2.5 s after click at 227,490<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.5 s after click at 227,490">

16. 👁 watched, 2.8 s after click at 227,490<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.8 s after click at 227,490">

17. 👁 watched, 3.3 s after click at 227,490<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 3.3 s after click at 227,490">

18. 👁 watched, 3.6 s after click at 227,490<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 3.6 s after click at 227,490">

19. 👁 watched, 4 s after click at 227,490<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 4 s after click at 227,490">

20. 👁 watched, 4.4 s after click at 227,490<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 4.4 s after click at 227,490">

21. 👁 watched, wait 1 s<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, wait 1 s">

22. 👁 watched, 0.6 s after wait 1 s<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.6 s after wait 1 s">

23. 👁 watched, 1.1 s after wait 1 s<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.1 s after wait 1 s">

24. 👁 watched, 1.6 s after wait 1 s<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.6 s after wait 1 s">

25. 👁 watched, click at 60,300<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, click at 60,300">

26. 👁 watched, 0.6 s after click at 60,300<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 0.6 s after click at 60,300">

27. 👁 watched, 1.1 s after click at 60,300<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.1 s after click at 60,300">

28. 👁 watched, wait 0.3 s<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, wait 0.3 s">

29. after: click at 227,490<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 227,490">

30. 👁 watched, 0.3 s after click at 60,300<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 0.3 s after click at 60,300">

31. 👁 watched, 0.5 s after click at 60,300<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 0.5 s after click at 60,300">

32. 👁 watched, 0.7 s after click at 60,300<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 0.7 s after click at 60,300">

33. after: click at 60,300<br>
   <img src="step-33.png" width="512" alt="step 33: after: click at 60,300">

34. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 0.6 s after click at 840,712">

35. 👁 watched, click at 227,490<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, click at 227,490">

36. 👁 watched, 0.4 s after click at 227,490<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 0.4 s after click at 227,490">

37. 👁 watched, 0.7 s after click at 227,490<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 0.7 s after click at 227,490">

38. 👁 watched, 1 s after click at 227,490<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 1 s after click at 227,490">

39. 👁 watched, 1.3 s after click at 227,490<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 1.3 s after click at 227,490">

40. 👁 watched, wait 0.5 s<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, wait 0.5 s">

41. 👁 watched, 0.5 s after wait 0.5 s<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 0.5 s after wait 0.5 s">

42. 👁 watched, 0.9 s after wait 0.5 s<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 0.9 s after wait 0.5 s">

43. 👁 watched, click at 60,300<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, click at 60,300">

44. 👁 watched, 0.4 s after click at 60,300<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 0.4 s after click at 60,300">

45. 👁 watched, 0.7 s after click at 60,300<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 0.7 s after click at 60,300">

46. after: click at 840,712<br>
   <img src="step-46.png" width="512" alt="step 46: after: click at 840,712">

47. 👁 watched, 0.4 s after click at 60,300<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 0.4 s after click at 60,300">

48. 👁 watched, 0.7 s after click at 60,300<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 0.7 s after click at 60,300">

49. after: click at 60,300<br>
   <img src="step-49.png" width="512" alt="step 49: after: click at 60,300">

50. 👁 watched, 0.4 s after click at 60,300<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 0.4 s after click at 60,300">

51. 👁 watched, click at 950,712<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, click at 950,712">

52. 👁 watched, 0.4 s after click at 950,712<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 0.4 s after click at 950,712">

53. 👁 watched, 0.7 s after click at 950,712<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 0.7 s after click at 950,712">

54. after: click at 60,300<br>
   <img src="step-54.png" width="512" alt="step 54: after: click at 60,300">

55. 👁 watched, 0.3 s after click at 60,300<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 0.3 s after click at 60,300">

56. 👁 watched, 0.5 s after click at 60,300<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 0.5 s after click at 60,300">

57. 👁 watched, 0.7 s after click at 60,300<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 0.7 s after click at 60,300">

58. 👁 watched, click at 227,490<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, click at 227,490">

59. 👁 watched, 0.3 s after click at 227,490<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 0.3 s after click at 227,490">

60. 👁 watched, click at 950,712<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, click at 950,712">

61. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 0.6 s after click at 950,712">

62. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 1.1 s after click at 950,712">

63. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, 1.6 s after click at 950,712">

64. 👁 watched, 2.1 s after click at 950,712<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, 2.1 s after click at 950,712">

65. 👁 watched, click at 950,712<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, click at 950,712">

66. 👁 watched, 0.4 s after click at 950,712<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, 0.4 s after click at 950,712">

67. 👁 watched, 0.7 s after click at 950,712<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, 0.7 s after click at 950,712">

68. 👁 watched, click at 950,712<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, click at 950,712">

69. 👁 watched, 0.4 s after click at 950,712<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, 0.4 s after click at 950,712">

70. 👁 watched, click at 950,712<br>
   <img src="step-70.png" width="512" alt="step 70: 👁 watched, click at 950,712">

71. 👁 watched, 0.4 s after click at 950,712<br>
   <img src="step-71.png" width="512" alt="step 71: 👁 watched, 0.4 s after click at 950,712">

72. 👁 watched, click at 950,712<br>
   <img src="step-72.png" width="512" alt="step 72: 👁 watched, click at 950,712">

73. 👁 watched, 0.4 s after click at 950,712<br>
   <img src="step-73.png" width="512" alt="step 73: 👁 watched, 0.4 s after click at 950,712">

74. 👁 watched, click at 227,490<br>
   <img src="step-74.png" width="512" alt="step 74: 👁 watched, click at 227,490">

75. 👁 watched, 0.4 s after click at 227,490<br>
   <img src="step-75.png" width="512" alt="step 75: 👁 watched, 0.4 s after click at 227,490">

76. 👁 watched, click at 60,300<br>
   <img src="step-76.png" width="512" alt="step 76: 👁 watched, click at 60,300">

77. 👁 watched, 0.4 s after click at 60,300<br>
   <img src="step-77.png" width="512" alt="step 77: 👁 watched, 0.4 s after click at 60,300">

78. 👁 watched, click at 60,300<br>
   <img src="step-78.png" width="512" alt="step 78: 👁 watched, click at 60,300">

79. 👁 watched, 0.4 s after click at 60,300<br>
   <img src="step-79.png" width="512" alt="step 79: 👁 watched, 0.4 s after click at 60,300">

80. 👁 watched, 0.7 s after click at 60,300<br>
   <img src="step-80.png" width="512" alt="step 80: 👁 watched, 0.7 s after click at 60,300">

81. after: click at 60,300<br>
   <img src="step-81.png" width="512" alt="step 81: after: click at 60,300">

82. 👁 watched, 0.4 s after click at 60,300<br>
   <img src="step-82.png" width="512" alt="step 82: 👁 watched, 0.4 s after click at 60,300">

83. 👁 watched, click at 60,300<br>
   <img src="step-83.png" width="512" alt="step 83: 👁 watched, click at 60,300">

84. 👁 watched, 0.4 s after click at 60,300<br>
   <img src="step-84.png" width="512" alt="step 84: 👁 watched, 0.4 s after click at 60,300">

85. 👁 watched, click at 227,490<br>
   <img src="step-85.png" width="512" alt="step 85: 👁 watched, click at 227,490">

86. 👁 watched, 0.3 s after click at 227,490<br>
   <img src="step-86.png" width="512" alt="step 86: 👁 watched, 0.3 s after click at 227,490">

87. 👁 watched, 0.5 s after click at 227,490<br>
   <img src="step-87.png" width="512" alt="step 87: 👁 watched, 0.5 s after click at 227,490">

88. 👁 watched, 0.7 s after click at 227,490<br>
   <img src="step-88.png" width="512" alt="step 88: 👁 watched, 0.7 s after click at 227,490">

89. 👁 watched, 0.9 s after click at 227,490<br>
   <img src="step-89.png" width="512" alt="step 89: 👁 watched, 0.9 s after click at 227,490">

90. after: click at 60,300<br>
   <img src="step-90.png" width="512" alt="step 90: after: click at 60,300">

91. 👁 watched, 0.3 s after click at 950,712<br>
   <img src="step-91.png" width="512" alt="step 91: 👁 watched, 0.3 s after click at 950,712">

92. 👁 watched, click at 950,712<br>
   <img src="step-92.png" width="512" alt="step 92: 👁 watched, click at 950,712">

93. 👁 watched, 0.3 s after click at 950,712<br>
   <img src="step-93.png" width="512" alt="step 93: 👁 watched, 0.3 s after click at 950,712">

94. 👁 watched, click at 950,712<br>
   <img src="step-94.png" width="512" alt="step 94: 👁 watched, click at 950,712">

95. 👁 watched, 0.3 s after click at 950,712<br>
   <img src="step-95.png" width="512" alt="step 95: 👁 watched, 0.3 s after click at 950,712">

96. 👁 watched, click at 950,712<br>
   <img src="step-96.png" width="512" alt="step 96: 👁 watched, click at 950,712">

97. 👁 watched, 0.4 s after click at 950,712<br>
   <img src="step-97.png" width="512" alt="step 97: 👁 watched, 0.4 s after click at 950,712">

98. 👁 watched, click at 950,712<br>
   <img src="step-98.png" width="512" alt="step 98: 👁 watched, click at 950,712">

99. 👁 watched, 0.4 s after click at 950,712<br>
   <img src="step-99.png" width="512" alt="step 99: 👁 watched, 0.4 s after click at 950,712">

100. 👁 watched, click at 950,712<br>
   <img src="step-100.png" width="512" alt="step 100: 👁 watched, click at 950,712">

101. 👁 watched, 0.4 s after click at 950,712<br>
   <img src="step-101.png" width="512" alt="step 101: 👁 watched, 0.4 s after click at 950,712">

102. 👁 watched, 0.7 s after click at 950,712<br>
   <img src="step-102.png" width="512" alt="step 102: 👁 watched, 0.7 s after click at 950,712">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="a second tap within two seconds changes nothing on the watch: the final screen">
