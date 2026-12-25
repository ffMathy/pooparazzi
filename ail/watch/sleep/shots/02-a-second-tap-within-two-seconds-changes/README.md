# WatchSleep · a second tap within two seconds changes nothing on the watch

✅ **Holds.** Tapping Woke up within two seconds of starting the sleep turned the sleep edge button into "Already" over "asleep", read by the screen reader as "Already asleep · Asleep since 3:09 PM", while the title stayed "Asleep &lt;1m". After stepping the held clock about two seconds, the button reads "Woke up" again ("Woke up, end sleep · Asleep since 3:09 PM") and the title still says "Asleep &lt;1m", so the sleep kept running.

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

- a sleep started on the watch at 3:09 PM, its Logged closed with a tap on the background, with the preview clock held at 0.3 s a step
- earlier trial sleeps on the watch, each ended and cancelled within a minute

**Steps** (106)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 841,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 841,712">

3. after: wait 1 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1 s">

4. after: wait 1 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1 s">

5. after: click at 950,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 950,712">

6. after: wait 0.3 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 0.3 s">

7. after: wait 0.1 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 0.1 s">

8. after: click at 950,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 950,712">

9. after: click at 350,230<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 350,230">

10. after: wait 0.5 s<br>
   <img src="step-10.png" width="512" alt="step 10: after: wait 0.5 s">

11. after: wait 0.5 s<br>
   <img src="step-11.png" width="512" alt="step 11: after: wait 0.5 s">

12. after: wait 0.5 s<br>
   <img src="step-12.png" width="512" alt="step 12: after: wait 0.5 s">

13. after: wait 0.5 s<br>
   <img src="step-13.png" width="512" alt="step 13: after: wait 0.5 s">

14. after: click at 120,200<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 120,200">

15. 👁 watched, 0.4 s after click at 227,490<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.4 s after click at 227,490">

16. 👁 watched, 0.7 s after click at 227,490<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.7 s after click at 227,490">

17. 👁 watched, 1 s after click at 227,490<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1 s after click at 227,490">

18. 👁 watched, 1.3 s after click at 227,490<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.3 s after click at 227,490">

19. 👁 watched, 1.6 s after click at 227,490<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.6 s after click at 227,490">

20. 👁 watched, 1.9 s after click at 227,490<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.9 s after click at 227,490">

21. 👁 watched, 2.2 s after click at 227,490<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 2.2 s after click at 227,490">

22. 👁 watched, 2.5 s after click at 227,490<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 2.5 s after click at 227,490">

23. 👁 watched, 2.8 s after click at 227,490<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 2.8 s after click at 227,490">

24. 👁 watched, click at 90,260<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, click at 90,260">

25. 👁 watched, 0.4 s after click at 90,260<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 0.4 s after click at 90,260">

26. 👁 watched, 0.7 s after click at 90,260<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 0.7 s after click at 90,260">

27. 👁 watched, 1 s after click at 90,260<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1 s after click at 90,260">

28. 👁 watched, 1.3 s after click at 90,260<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.3 s after click at 90,260">

29. 👁 watched, click at 90,260<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, click at 90,260">

30. 👁 watched, 0.4 s after click at 90,260<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 0.4 s after click at 90,260">

31. 👁 watched, 0.7 s after click at 90,260<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 0.7 s after click at 90,260">

32. 👁 watched, 1 s after click at 90,260<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1 s after click at 90,260">

33. 👁 watched, 1.3 s after click at 90,260<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.3 s after click at 90,260">

34. 👁 watched, click at 227,490<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, click at 227,490">

35. 👁 watched, 0.4 s after click at 227,490<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 0.4 s after click at 227,490">

36. 👁 watched, 0.7 s after click at 227,490<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 0.7 s after click at 227,490">

37. 👁 watched, 1 s after click at 227,490<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 1 s after click at 227,490">

38. 👁 watched, 1.3 s after click at 227,490<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 1.3 s after click at 227,490">

39. 👁 watched, click at 90,260<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, click at 90,260">

40. 👁 watched, 0.4 s after click at 90,260<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 0.4 s after click at 90,260">

41. 👁 watched, 0.7 s after click at 90,260<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 0.7 s after click at 90,260">

42. 👁 watched, 1 s after click at 90,260<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 1 s after click at 90,260">

43. 👁 watched, 1.3 s after click at 90,260<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 1.3 s after click at 90,260">

44. 👁 watched, click at 841,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, click at 841,712">

45. 👁 watched, 0.4 s after click at 841,712<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 0.4 s after click at 841,712">

46. 👁 watched, 0.7 s after click at 841,712<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 0.7 s after click at 841,712">

47. 👁 watched, 1 s after click at 841,712<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 1 s after click at 841,712">

48. 👁 watched, 1.3 s after click at 841,712<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 1.3 s after click at 841,712">

49. 👁 watched, click at 90,260<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, click at 90,260">

50. 👁 watched, 0.4 s after click at 90,260<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 0.4 s after click at 90,260">

51. 👁 watched, 0.7 s after click at 90,260<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 0.7 s after click at 90,260">

52. 👁 watched, 1 s after click at 90,260<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 1 s after click at 90,260">

53. 👁 watched, 1.3 s after click at 90,260<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 1.3 s after click at 90,260">

54. 👁 watched, click at 227,480<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, click at 227,480">

55. 👁 watched, 0.4 s after click at 227,480<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 0.4 s after click at 227,480">

56. 👁 watched, 0.7 s after click at 227,480<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 0.7 s after click at 227,480">

57. 👁 watched, 1 s after click at 227,480<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 1 s after click at 227,480">

58. 👁 watched, 1.3 s after click at 227,480<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 1.3 s after click at 227,480">

59. 👁 watched, 1.6 s after click at 227,480<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 1.6 s after click at 227,480">

60. 👁 watched, 1.9 s after click at 227,480<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 1.9 s after click at 227,480">

61. 👁 watched, 2.2 s after click at 227,480<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 2.2 s after click at 227,480">

62. 👁 watched, 2.5 s after click at 227,480<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 2.5 s after click at 227,480">

63. 👁 watched, 2.8 s after click at 227,480<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, 2.8 s after click at 227,480">

64. 👁 watched, click at 950,712<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, click at 950,712">

65. 👁 watched, 0.4 s after click at 950,712<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 0.4 s after click at 950,712">

66. 👁 watched, 0.7 s after click at 950,712<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, 0.7 s after click at 950,712">

67. after: click at 227,490<br>
   <img src="step-67.png" width="512" alt="step 67: after: click at 227,490">

68. 👁 watched, 0.4 s after click at 950,712<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, 0.4 s after click at 950,712">

69. 👁 watched, click at 950,712<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, click at 950,712">

70. 👁 watched, 0.4 s after click at 950,712<br>
   <img src="step-70.png" width="512" alt="step 70: 👁 watched, 0.4 s after click at 950,712">

71. 👁 watched, click at 90,260<br>
   <img src="step-71.png" width="512" alt="step 71: 👁 watched, click at 90,260">

72. 👁 watched, 0.4 s after click at 90,260<br>
   <img src="step-72.png" width="512" alt="step 72: 👁 watched, 0.4 s after click at 90,260">

73. 👁 watched, 0.7 s after click at 90,260<br>
   <img src="step-73.png" width="512" alt="step 73: 👁 watched, 0.7 s after click at 90,260">

74. 👁 watched, double-click at 950,712<br>
   <img src="step-74.png" width="512" alt="step 74: 👁 watched, double-click at 950,712">

75. 👁 watched, 0.4 s after double-click at 950,712<br>
   <img src="step-75.png" width="512" alt="step 75: 👁 watched, 0.4 s after double-click at 950,712">

76. 👁 watched, double-click at 950,712<br>
   <img src="step-76.png" width="512" alt="step 76: 👁 watched, double-click at 950,712">

77. 👁 watched, 0.4 s after double-click at 950,712<br>
   <img src="step-77.png" width="512" alt="step 77: 👁 watched, 0.4 s after double-click at 950,712">

78. 👁 watched, click at 227,490<br>
   <img src="step-78.png" width="512" alt="step 78: 👁 watched, click at 227,490">

79. 👁 watched, 0.4 s after click at 227,490<br>
   <img src="step-79.png" width="512" alt="step 79: 👁 watched, 0.4 s after click at 227,490">

80. 👁 watched, click at 950,712<br>
   <img src="step-80.png" width="512" alt="step 80: 👁 watched, click at 950,712">

81. 👁 watched, 0.4 s after click at 950,712<br>
   <img src="step-81.png" width="512" alt="step 81: 👁 watched, 0.4 s after click at 950,712">

82. 👁 watched, 0.7 s after click at 950,712<br>
   <img src="step-82.png" width="512" alt="step 82: 👁 watched, 0.7 s after click at 950,712">

83. after: click at 950,712<br>
   <img src="step-83.png" width="512" alt="step 83: after: click at 950,712">

84. 👁 watched, 0.4 s after click at 950,712<br>
   <img src="step-84.png" width="512" alt="step 84: 👁 watched, 0.4 s after click at 950,712">

85. 👁 watched, click at 950,712<br>
   <img src="step-85.png" width="512" alt="step 85: 👁 watched, click at 950,712">

86. 👁 watched, 0.3 s after click at 950,712<br>
   <img src="step-86.png" width="512" alt="step 86: 👁 watched, 0.3 s after click at 950,712">

87. 👁 watched, click at 90,260<br>
   <img src="step-87.png" width="512" alt="step 87: 👁 watched, click at 90,260">

88. 👁 watched, 0.4 s after click at 90,260<br>
   <img src="step-88.png" width="512" alt="step 88: 👁 watched, 0.4 s after click at 90,260">

89. 👁 watched, 0.7 s after click at 90,260<br>
   <img src="step-89.png" width="512" alt="step 89: 👁 watched, 0.7 s after click at 90,260">

90. after: click at 950,712<br>
   <img src="step-90.png" width="512" alt="step 90: after: click at 950,712">

91. 👁 watched, 0.4 s after click at 227,480<br>
   <img src="step-91.png" width="512" alt="step 91: 👁 watched, 0.4 s after click at 227,480">

92. 👁 watched, 0.7 s after click at 227,480<br>
   <img src="step-92.png" width="512" alt="step 92: 👁 watched, 0.7 s after click at 227,480">

93. 👁 watched, 1 s after click at 227,480<br>
   <img src="step-93.png" width="512" alt="step 93: 👁 watched, 1 s after click at 227,480">

94. 👁 watched, 1.3 s after click at 227,480<br>
   <img src="step-94.png" width="512" alt="step 94: 👁 watched, 1.3 s after click at 227,480">

95. 👁 watched, 1.6 s after click at 227,480<br>
   <img src="step-95.png" width="512" alt="step 95: 👁 watched, 1.6 s after click at 227,480">

96. 👁 watched, 1.9 s after click at 227,480<br>
   <img src="step-96.png" width="512" alt="step 96: 👁 watched, 1.9 s after click at 227,480">

97. 👁 watched, 2.2 s after click at 227,480<br>
   <img src="step-97.png" width="512" alt="step 97: 👁 watched, 2.2 s after click at 227,480">

98. 👁 watched, 2.5 s after click at 227,480<br>
   <img src="step-98.png" width="512" alt="step 98: 👁 watched, 2.5 s after click at 227,480">

99. 👁 watched, 2.8 s after click at 227,480<br>
   <img src="step-99.png" width="512" alt="step 99: 👁 watched, 2.8 s after click at 227,480">

100. 👁 watched, double-click at 950,712<br>
   <img src="step-100.png" width="512" alt="step 100: 👁 watched, double-click at 950,712">

101. 👁 watched, 0.6 s after double-click at 950,712<br>
   <img src="step-101.png" width="512" alt="step 101: 👁 watched, 0.6 s after double-click at 950,712">

102. 👁 watched, double-click at 950,712<br>
   <img src="step-102.png" width="512" alt="step 102: 👁 watched, double-click at 950,712">

103. 👁 watched, 0.6 s after double-click at 950,712<br>
   <img src="step-103.png" width="512" alt="step 103: 👁 watched, 0.6 s after double-click at 950,712">

104. 👁 watched, double-click at 950,712<br>
   <img src="step-104.png" width="512" alt="step 104: 👁 watched, double-click at 950,712">

105. 👁 watched, 0.6 s after double-click at 950,712<br>
   <img src="step-105.png" width="512" alt="step 105: 👁 watched, 0.6 s after double-click at 950,712">

106. 👁 watched, 1.1 s after double-click at 950,712<br>
   <img src="step-106.png" width="512" alt="step 106: 👁 watched, 1.1 s after double-click at 950,712">

**The screen it ended on**, after: click at 227,480

<img src="final.png" width="512" alt="a second tap within two seconds changes nothing on the watch: the final screen">
