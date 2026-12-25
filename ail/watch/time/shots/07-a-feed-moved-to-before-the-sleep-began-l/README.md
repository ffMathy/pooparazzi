# WatchTime · a feed moved to before the sleep began leaves it running

✅ **Holds.** After −5m twice and Done, Logged read "Food at 9:18 AM", 10 minutes before the feed was logged at 9:28, and "Woke up too" was gone. Once Logged closed, Main's title reads "Asleep 6m" for the sleep that started at 9:23 AM, with the clock now at 9:29 (the minute turned since the 5m at logging), and the sleep edge button reads "Woke up", so the sleep was left running. The Feed row reads 11m, matching the moved time 9:18.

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

- typed “sleep 5m to now”
- a running sleep that started 5 minutes ago (9:23 AM), set through the phone's Logs box with "sleep 5m to now" and New
- a food feed logged on the watch at 9:28 AM, reading "Woke up too", then moved back 10 minutes to 9:18 AM

**Steps** (106)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1 s">

3. after: wait 1 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1 s">

4. 👁 watched, 0.6 s after click at 227,360<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.6 s after click at 227,360">

5. 👁 watched, 1.1 s after click at 227,360<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 227,360">

6. 👁 watched, click at 155,324<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 155,324">

7. after: click at 227,360<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,360">

8. after: wait 1.5 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 1.5 s">

9. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 227,508">

10. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 227,508">

11. 👁 watched, 3.1 s after click at 227,508<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 3.1 s after click at 227,508">

12. 👁 watched, 4.1 s after click at 227,508<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 4.1 s after click at 227,508">

13. 👁 watched, 5.1 s after click at 227,508<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 5.1 s after click at 227,508">

14. 👁 watched, 6.1 s after click at 227,508<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 6.1 s after click at 227,508">

15. 👁 watched, wait 1 s<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, wait 1 s">

16. 👁 watched, 1.1 s after wait 1 s<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after wait 1 s">

17. 👁 watched, 2.1 s after wait 1 s<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.1 s after wait 1 s">

18. 👁 watched, 3.1 s after wait 1 s<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 3.1 s after wait 1 s">

19. 👁 watched, 4.1 s after wait 1 s<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 4.1 s after wait 1 s">

20. 👁 watched, 5.1 s after wait 1 s<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 5.1 s after wait 1 s">

21. 👁 watched, click at 840,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 840,712">

22. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 840,712">

23. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 2.1 s after click at 840,712">

24. 👁 watched, click at 840,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, click at 840,712">

25. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 840,712">

26. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 2.1 s after click at 840,712">

27. 👁 watched, click at 228,191<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, click at 228,191">

28. 👁 watched, 1.1 s after click at 228,191<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.1 s after click at 228,191">

29. 👁 watched, 2.1 s after click at 228,191<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 2.1 s after click at 228,191">

30. after: click at 227,508<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 227,508">

31. 👁 watched, 0.6 s after click at 299,324<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 0.6 s after click at 299,324">

32. 👁 watched, 1.1 s after click at 299,324<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.1 s after click at 299,324">

33. 👁 watched, click at 227,508<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, click at 227,508">

34. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.1 s after click at 227,508">

35. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 2.1 s after click at 227,508">

36. 👁 watched, 3.1 s after click at 227,508<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 3.1 s after click at 227,508">

37. 👁 watched, 4.1 s after click at 227,508<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 4.1 s after click at 227,508">

38. 👁 watched, 5.1 s after click at 227,508<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 5.1 s after click at 227,508">

39. 👁 watched, 6.1 s after click at 227,508<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 6.1 s after click at 227,508">

40. 👁 watched, wait 15 s, not the 25 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, wait 15 s, not the 25 s asked for: a wait is at most 15 s, so a longer one takes several">

41. after: click at 299,324<br>
   <img src="step-41.png" width="512" alt="step 41: after: click at 299,324">

42. 👁 watched, 0.6 s after click at 227,270<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 0.6 s after click at 227,270">

43. 👁 watched, 1.1 s after click at 227,270<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 1.1 s after click at 227,270">

44. 👁 watched, 1.6 s after click at 227,270<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 1.6 s after click at 227,270">

45. after: click at 227,270<br>
   <img src="step-45.png" width="512" alt="step 45: after: click at 227,270">

46. 👁 watched, 0.5 s after click at 200,484<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 0.5 s after click at 200,484">

47. 👁 watched, 0.9 s after click at 200,484<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 0.9 s after click at 200,484">

48. 👁 watched, 1.3 s after click at 200,484<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 1.3 s after click at 200,484">

49. after: click at 200,484<br>
   <img src="step-49.png" width="512" alt="step 49: after: click at 200,484">

50. 👁 watched, 0.5 s after click at 227,360<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 0.5 s after click at 227,360">

51. 👁 watched, 0.9 s after click at 227,360<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 0.9 s after click at 227,360">

52. 👁 watched, click at 76,712<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, click at 76,712">

53. 👁 watched, 0.6 s after click at 76,712<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 0.6 s after click at 76,712">

54. 👁 watched, 1.1 s after click at 76,712<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 1.1 s after click at 76,712">

55. 👁 watched, click at 494,712<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, click at 494,712">

56. 👁 watched, 0.7 s after click at 494,712<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 0.7 s after click at 494,712">

57. 👁 watched, 1.2 s after click at 494,712<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 1.2 s after click at 494,712">

58. 👁 watched, type “sleep 5m to now” at 630,496<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, type “sleep 5m to now” at 630,496">

59. after: click at 227,360<br>
   <img src="step-59.png" width="512" alt="step 59: after: click at 227,360">

60. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 2.1 s after click at 359,712">

61. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 4.1 s after click at 359,712">

62. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 6.1 s after click at 359,712">

63. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, 8.1 s after click at 359,712">

64. 👁 watched, click at 912,712<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, click at 912,712">

65. 👁 watched, 1.1 s after click at 912,712<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 1.1 s after click at 912,712">

66. 👁 watched, 2.1 s after click at 912,712<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, 2.1 s after click at 912,712">

67. 👁 watched, click at 840,712<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, click at 840,712">

68. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, 0.6 s after click at 840,712">

69. 👁 watched, click at 227,270<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, click at 227,270">

70. 👁 watched, 0.6 s after click at 227,270<br>
   <img src="step-70.png" width="512" alt="step 70: 👁 watched, 0.6 s after click at 227,270">

71. 👁 watched, click at 200,484<br>
   <img src="step-71.png" width="512" alt="step 71: 👁 watched, click at 200,484">

72. 👁 watched, 0.6 s after click at 200,484<br>
   <img src="step-72.png" width="512" alt="step 72: 👁 watched, 0.6 s after click at 200,484">

73. 👁 watched, 1.1 s after click at 200,484<br>
   <img src="step-73.png" width="512" alt="step 73: 👁 watched, 1.1 s after click at 200,484">

74. 👁 watched, click at 227,360<br>
   <img src="step-74.png" width="512" alt="step 74: 👁 watched, click at 227,360">

75. 👁 watched, 0.6 s after click at 227,360<br>
   <img src="step-75.png" width="512" alt="step 75: 👁 watched, 0.6 s after click at 227,360">

76. 👁 watched, 1.1 s after click at 227,360<br>
   <img src="step-76.png" width="512" alt="step 76: 👁 watched, 1.1 s after click at 227,360">

77. 👁 watched, click at 227,360<br>
   <img src="step-77.png" width="512" alt="step 77: 👁 watched, click at 227,360">

78. 👁 watched, 0.6 s after click at 227,360<br>
   <img src="step-78.png" width="512" alt="step 78: 👁 watched, 0.6 s after click at 227,360">

79. 👁 watched, 1.1 s after click at 227,360<br>
   <img src="step-79.png" width="512" alt="step 79: 👁 watched, 1.1 s after click at 227,360">

80. 👁 watched, click at 155,324<br>
   <img src="step-80.png" width="512" alt="step 80: 👁 watched, click at 155,324">

81. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-81.png" width="512" alt="step 81: 👁 watched, 0.6 s after click at 155,324">

82. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-82.png" width="512" alt="step 82: 👁 watched, 1.1 s after click at 155,324">

83. 👁 watched, 1.6 s after click at 155,324<br>
   <img src="step-83.png" width="512" alt="step 83: 👁 watched, 1.6 s after click at 155,324">

84. after: click at 359,712<br>
   <img src="step-84.png" width="512" alt="step 84: after: click at 359,712">

85. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-85.png" width="512" alt="step 85: 👁 watched, 0.6 s after click at 155,324">

86. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-86.png" width="512" alt="step 86: 👁 watched, 1.1 s after click at 155,324">

87. 👁 watched, 1.6 s after click at 155,324<br>
   <img src="step-87.png" width="512" alt="step 87: 👁 watched, 1.6 s after click at 155,324">

88. after: click at 155,324<br>
   <img src="step-88.png" width="512" alt="step 88: after: click at 155,324">

89. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-89.png" width="512" alt="step 89: 👁 watched, 0.6 s after click at 227,508">

90. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-90.png" width="512" alt="step 90: 👁 watched, 1.1 s after click at 227,508">

91. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-91.png" width="512" alt="step 91: 👁 watched, 1.6 s after click at 227,508">

92. 👁 watched, click at 840,712<br>
   <img src="step-92.png" width="512" alt="step 92: 👁 watched, click at 840,712">

93. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-93.png" width="512" alt="step 93: 👁 watched, 0.6 s after click at 840,712">

94. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-94.png" width="512" alt="step 94: 👁 watched, 1.1 s after click at 840,712">

95. 👁 watched, 1.6 s after click at 840,712<br>
   <img src="step-95.png" width="512" alt="step 95: 👁 watched, 1.6 s after click at 840,712">

96. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-96.png" width="512" alt="step 96: 👁 watched, 2.1 s after click at 840,712">

97. 👁 watched, 2.6 s after click at 840,712<br>
   <img src="step-97.png" width="512" alt="step 97: 👁 watched, 2.6 s after click at 840,712">

98. 👁 watched, click at 840,712<br>
   <img src="step-98.png" width="512" alt="step 98: 👁 watched, click at 840,712">

99. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-99.png" width="512" alt="step 99: 👁 watched, 1.1 s after click at 840,712">

100. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-100.png" width="512" alt="step 100: 👁 watched, 2.1 s after click at 840,712">

101. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-101.png" width="512" alt="step 101: 👁 watched, 3.1 s after click at 840,712">

102. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-102.png" width="512" alt="step 102: 👁 watched, 4.1 s after click at 840,712">

103. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-103.png" width="512" alt="step 103: 👁 watched, 5.1 s after click at 840,712">

104. 👁 watched, 6.1 s after click at 840,712<br>
   <img src="step-104.png" width="512" alt="step 104: 👁 watched, 6.1 s after click at 840,712">

105. 👁 watched, 7.1 s after click at 840,712<br>
   <img src="step-105.png" width="512" alt="step 105: 👁 watched, 7.1 s after click at 840,712">

106. 👁 watched, 8.1 s after click at 840,712<br>
   <img src="step-106.png" width="512" alt="step 106: 👁 watched, 8.1 s after click at 840,712">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="a feed moved to before the sleep began leaves it running: the final screen">
