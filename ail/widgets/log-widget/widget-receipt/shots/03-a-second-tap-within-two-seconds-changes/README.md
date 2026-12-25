# WidgetReceipt · a second tap within two seconds changes nothing

❌ **Does not hold.** On a fresh phone with the clock at 0.3 s a step, I tapped Start sleep on the 4x2 widget, and its row read "Sleep started at 5:46 PM". I tapped Woke up about 0.6 s later, with the widget visible. Over the next five steps (about 1.5 s) the row still read "Sleep started at 5:46 PM"; the spec says it should read "Already asleep since" the sleep's start. The sleep did keep running and the button still read "Woke up", but the notice never appeared, so its change back to "Sleep started at" could not be seen either. Two earlier tries, one with the clock at 0.85 s a step and one a real-time double tap, never showed the notice either. The current screen reads "Sleep cancelled" because I then tapped Woke up once more, after the two seconds, to check that taps on this button register; they do. I can't tell from the screen whether the app ignored the tap within two seconds without a notice or never received it.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a second tap within two seconds changes nothing
Given a sleep just started on the widget
When the parent taps its Woke up within two seconds
Then the status row reads "Already asleep since" the sleep's start, and the sleep keeps running
And two seconds later the status row reads "Sleep started at" that time again
```

**Test data**

- a fresh US phone with onboarding skipped and the baby awake
- a sleep started on the 4x2 widget at 5:46 PM, with Woke up tapped about 0.6 s later
- a further Woke up tap after the two seconds, as a check, which cancelled that sleep

**Steps** (87)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 710,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 710,712">

3. after: click at 830,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 830,712">

4. after: click at 830,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 830,712">

5. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 830,712">

6. 👁 watched, 1.1 s after click at 830,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 830,712">

7. 👁 watched, click at 830,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 830,712">

8. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after click at 830,712">

9. 👁 watched, 1.1 s after click at 830,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 830,712">

10. 👁 watched, click at 830,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 830,712">

11. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 830,712">

12. 👁 watched, 1.1 s after click at 830,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 830,712">

13. 👁 watched, click at 830,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 830,712">

14. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after click at 830,712">

15. 👁 watched, 1.1 s after click at 830,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 830,712">

16. 👁 watched, click at 830,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 830,712">

17. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.6 s after click at 830,712">

18. 👁 watched, 1.1 s after click at 830,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 830,712">

19. 👁 watched, click at 710,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 710,712">

20. 👁 watched, 0.6 s after click at 710,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 0.6 s after click at 710,712">

21. 👁 watched, 1.1 s after click at 710,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.1 s after click at 710,712">

22. 👁 watched, 1.6 s after click at 710,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.6 s after click at 710,712">

23. 👁 watched, 2.1 s after click at 710,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 2.1 s after click at 710,712">

24. 👁 watched, 2.6 s after click at 710,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 2.6 s after click at 710,712">

25. 👁 watched, click at 710,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, click at 710,712">

26. 👁 watched, 0.6 s after click at 710,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 0.6 s after click at 710,712">

27. 👁 watched, 1.1 s after click at 710,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.1 s after click at 710,712">

28. 👁 watched, 1.6 s after click at 710,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.6 s after click at 710,712">

29. 👁 watched, 2.1 s after click at 710,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 2.1 s after click at 710,712">

30. 👁 watched, 2.6 s after click at 710,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 2.6 s after click at 710,712">

31. 👁 watched, 3.1 s after click at 710,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 3.1 s after click at 710,712">

32. 👁 watched, 3.6 s after click at 710,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 3.6 s after click at 710,712">

33. 👁 watched, double-click at 252,163<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, double-click at 252,163">

34. 👁 watched, 0.6 s after double-click at 252,163<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 0.6 s after double-click at 252,163">

35. 👁 watched, 1.1 s after double-click at 252,163<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.1 s after double-click at 252,163">

36. 👁 watched, 1.6 s after double-click at 252,163<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.6 s after double-click at 252,163">

37. 👁 watched, 2.1 s after double-click at 252,163<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 2.1 s after double-click at 252,163">

38. 👁 watched, 2.6 s after double-click at 252,163<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 2.6 s after double-click at 252,163">

39. 👁 watched, 3.1 s after double-click at 252,163<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 3.1 s after double-click at 252,163">

40. 👁 watched, 3.6 s after double-click at 252,163<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 3.6 s after double-click at 252,163">

41. 👁 watched, 4.1 s after double-click at 252,163<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 4.1 s after double-click at 252,163">

42. 👁 watched, 4.6 s after double-click at 252,163<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 4.6 s after double-click at 252,163">

43. 👁 watched, 5.1 s after double-click at 252,163<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 5.1 s after double-click at 252,163">

44. 👁 watched, 5.6 s after double-click at 252,163<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 5.6 s after double-click at 252,163">

45. 👁 watched, 6.1 s after double-click at 252,163<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 6.1 s after double-click at 252,163">

46. 👁 watched, 6.6 s after double-click at 252,163<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 6.6 s after double-click at 252,163">

47. 👁 watched, click at 359,712<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, click at 359,712">

48. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 2.1 s after click at 359,712">

49. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 4.1 s after click at 359,712">

50. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 6.1 s after click at 359,712">

51. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 8.1 s after click at 359,712">

52. 👁 watched, click at 160,429<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, click at 160,429">

53. after: click at 830,712<br>
   <img src="step-53.png" width="512" alt="step 53: after: click at 830,712">

54. after: click at 288,23<br>
   <img src="step-54.png" width="512" alt="step 54: after: click at 288,23">

55. after: click at 160,712<br>
   <img src="step-55.png" width="512" alt="step 55: after: click at 160,712">

56. after: click at 710,712<br>
   <img src="step-56.png" width="512" alt="step 56: after: click at 710,712">

57. after: click at 710,712<br>
   <img src="step-57.png" width="512" alt="step 57: after: click at 710,712">

58. 👁 watched, 0.6 s after click at 252,163<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 0.6 s after click at 252,163">

59. 👁 watched, 1.1 s after click at 252,163<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 1.1 s after click at 252,163">

60. 👁 watched, click at 830,712<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, click at 830,712">

61. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 0.6 s after click at 830,712">

62. 👁 watched, 1.1 s after click at 830,712<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 1.1 s after click at 830,712">

63. 👁 watched, click at 252,163<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, click at 252,163">

64. 👁 watched, 0.6 s after click at 252,163<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, 0.6 s after click at 252,163">

65. 👁 watched, 1.1 s after click at 252,163<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 1.1 s after click at 252,163">

66. 👁 watched, click at 830,712<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, click at 830,712">

67. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, 0.6 s after click at 830,712">

68. 👁 watched, 1.1 s after click at 830,712<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, 1.1 s after click at 830,712">

69. 👁 watched, click at 830,712<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, click at 830,712">

70. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-70.png" width="512" alt="step 70: 👁 watched, 0.6 s after click at 830,712">

71. 👁 watched, 1.1 s after click at 830,712<br>
   <img src="step-71.png" width="512" alt="step 71: 👁 watched, 1.1 s after click at 830,712">

72. 👁 watched, click at 830,712<br>
   <img src="step-72.png" width="512" alt="step 72: 👁 watched, click at 830,712">

73. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-73.png" width="512" alt="step 73: 👁 watched, 0.6 s after click at 830,712">

74. 👁 watched, 1.1 s after click at 830,712<br>
   <img src="step-74.png" width="512" alt="step 74: 👁 watched, 1.1 s after click at 830,712">

75. 👁 watched, click at 830,712<br>
   <img src="step-75.png" width="512" alt="step 75: 👁 watched, click at 830,712">

76. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-76.png" width="512" alt="step 76: 👁 watched, 0.6 s after click at 830,712">

77. 👁 watched, 1.1 s after click at 830,712<br>
   <img src="step-77.png" width="512" alt="step 77: 👁 watched, 1.1 s after click at 830,712">

78. 👁 watched, click at 830,712<br>
   <img src="step-78.png" width="512" alt="step 78: 👁 watched, click at 830,712">

79. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-79.png" width="512" alt="step 79: 👁 watched, 0.6 s after click at 830,712">

80. 👁 watched, 1.1 s after click at 830,712<br>
   <img src="step-80.png" width="512" alt="step 80: 👁 watched, 1.1 s after click at 830,712">

81. 👁 watched, click at 252,163<br>
   <img src="step-81.png" width="512" alt="step 81: 👁 watched, click at 252,163">

82. 👁 watched, 0.6 s after click at 252,163<br>
   <img src="step-82.png" width="512" alt="step 82: 👁 watched, 0.6 s after click at 252,163">

83. 👁 watched, 1.1 s after click at 252,163<br>
   <img src="step-83.png" width="512" alt="step 83: 👁 watched, 1.1 s after click at 252,163">

84. 👁 watched, 1.6 s after click at 252,163<br>
   <img src="step-84.png" width="512" alt="step 84: 👁 watched, 1.6 s after click at 252,163">

85. 👁 watched, 2.1 s after click at 252,163<br>
   <img src="step-85.png" width="512" alt="step 85: 👁 watched, 2.1 s after click at 252,163">

86. 👁 watched, 2.6 s after click at 252,163<br>
   <img src="step-86.png" width="512" alt="step 86: 👁 watched, 2.6 s after click at 252,163">

87. 👁 watched, 3.1 s after click at 252,163<br>
   <img src="step-87.png" width="512" alt="step 87: 👁 watched, 3.1 s after click at 252,163">

**The screen it ended on**, after: click at 252,163

<img src="final.png" width="512" alt="a second tap within two seconds changes nothing: the final screen">
