# WidgetReceipt · a second tap within two seconds changes nothing

❌ **Does not hold.** not decided after 60 actions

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

- nothing typed or made beyond what the steps below show

**Steps** (81)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 710,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 710,712">

3. after: click at 830,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 830,712">

4. after: click at 830,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 830,712">

5. after: click at 264,82<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 264,82">

6. after: click at 830,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 830,712">

7. after: click at 830,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 830,712">

8. after: click at 830,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 830,712">

9. after: click at 830,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 830,712">

10. after: click at 710,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 710,712">

11. after: click at 710,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 710,712">

12. after: click at 710,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 710,712">

13. after: click at 830,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 830,712">

14. after: click at 830,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 830,712">

15. after: click at 830,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 830,712">

16. after: click at 264,82<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 264,82">

17. after: click at 710,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 710,712">

18. after: click at 710,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 710,712">

19. after: click at 710,712<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 710,712">

20. after: click at 710,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 710,712">

21. after: click at 830,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 830,712">

22. after: click at 160,712<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 160,712">

23. after: click at 830,712<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 830,712">

24. after: click at 830,712<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 830,712">

25. 👁 watched, 0.5 s after click at 710,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 0.5 s after click at 710,712">

26. 👁 watched, 0.9 s after click at 710,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 0.9 s after click at 710,712">

27. 👁 watched, 1.3 s after click at 710,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.3 s after click at 710,712">

28. 👁 watched, 1.7 s after click at 710,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.7 s after click at 710,712">

29. 👁 watched, 2.1 s after click at 710,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 2.1 s after click at 710,712">

30. 👁 watched, 2.5 s after click at 710,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 2.5 s after click at 710,712">

31. 👁 watched, 2.9 s after click at 710,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 2.9 s after click at 710,712">

32. 👁 watched, 3.3 s after click at 710,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 3.3 s after click at 710,712">

33. 👁 watched, 3.7 s after click at 710,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 3.7 s after click at 710,712">

34. 👁 watched, click at 252,163<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, click at 252,163">

35. 👁 watched, 1.1 s after click at 252,163<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.1 s after click at 252,163">

36. 👁 watched, 2.1 s after click at 252,163<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 2.1 s after click at 252,163">

37. 👁 watched, 3.1 s after click at 252,163<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 3.1 s after click at 252,163">

38. 👁 watched, 4.1 s after click at 252,163<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 4.1 s after click at 252,163">

39. 👁 watched, 5.1 s after click at 252,163<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 5.1 s after click at 252,163">

40. 👁 watched, 6.1 s after click at 252,163<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 6.1 s after click at 252,163">

41. 👁 watched, 7.1 s after click at 252,163<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 7.1 s after click at 252,163">

42. 👁 watched, 8.1 s after click at 252,163<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 8.1 s after click at 252,163">

43. 👁 watched, 9.1 s after click at 252,163<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 9.1 s after click at 252,163">

44. 👁 watched, 10.1 s after click at 252,163<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 10.1 s after click at 252,163">

45. after: click at 710,712<br>
   <img src="step-45.png" width="512" alt="step 45: after: click at 710,712">

46. 👁 watched, 0.5 s after double-click at 252,163<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 0.5 s after double-click at 252,163">

47. 👁 watched, 0.9 s after double-click at 252,163<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 0.9 s after double-click at 252,163">

48. 👁 watched, 1.3 s after double-click at 252,163<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 1.3 s after double-click at 252,163">

49. 👁 watched, 1.7 s after double-click at 252,163<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 1.7 s after double-click at 252,163">

50. 👁 watched, 2.1 s after double-click at 252,163<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 2.1 s after double-click at 252,163">

51. 👁 watched, 2.5 s after double-click at 252,163<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 2.5 s after double-click at 252,163">

52. 👁 watched, 2.9 s after double-click at 252,163<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 2.9 s after double-click at 252,163">

53. 👁 watched, 3.3 s after double-click at 252,163<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 3.3 s after double-click at 252,163">

54. 👁 watched, 3.7 s after double-click at 252,163<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 3.7 s after double-click at 252,163">

55. 👁 watched, 4.1 s after double-click at 252,163<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 4.1 s after double-click at 252,163">

56. 👁 watched, 4.5 s after double-click at 252,163<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 4.5 s after double-click at 252,163">

57. 👁 watched, 4.9 s after double-click at 252,163<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 4.9 s after double-click at 252,163">

58. 👁 watched, 5.3 s after double-click at 252,163<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 5.3 s after double-click at 252,163">

59. 👁 watched, 5.7 s after double-click at 252,163<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 5.7 s after double-click at 252,163">

60. 👁 watched, click at 252,163<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, click at 252,163">

61. 👁 watched, 1.4 s after click at 252,163<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 1.4 s after click at 252,163">

62. 👁 watched, 2.7 s after click at 252,163<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 2.7 s after click at 252,163">

63. 👁 watched, 4 s after click at 252,163<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, 4 s after click at 252,163">

64. 👁 watched, 5.3 s after click at 252,163<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, 5.3 s after click at 252,163">

65. 👁 watched, 6.6 s after click at 252,163<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 6.6 s after click at 252,163">

66. 👁 watched, 7.9 s after click at 252,163<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, 7.9 s after click at 252,163">

67. 👁 watched, click at 710,712<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, click at 710,712">

68. after: double-click at 252,163<br>
   <img src="step-68.png" width="512" alt="step 68: after: double-click at 252,163">

69. after: click at 830,712<br>
   <img src="step-69.png" width="512" alt="step 69: after: click at 830,712">

70. after: wait 1 s<br>
   <img src="step-70.png" width="512" alt="step 70: after: wait 1 s">

71. after: click at 830,712<br>
   <img src="step-71.png" width="512" alt="step 71: after: click at 830,712">

72. after: click at 710,712<br>
   <img src="step-72.png" width="512" alt="step 72: after: click at 710,712">

73. 👁 watched, 1.6 s after click at 710,712<br>
   <img src="step-73.png" width="512" alt="step 73: 👁 watched, 1.6 s after click at 710,712">

74. 👁 watched, 3.1 s after click at 710,712<br>
   <img src="step-74.png" width="512" alt="step 74: 👁 watched, 3.1 s after click at 710,712">

75. 👁 watched, 4.6 s after click at 710,712<br>
   <img src="step-75.png" width="512" alt="step 75: 👁 watched, 4.6 s after click at 710,712">

76. 👁 watched, 6.1 s after click at 710,712<br>
   <img src="step-76.png" width="512" alt="step 76: 👁 watched, 6.1 s after click at 710,712">

77. 👁 watched, 7.6 s after click at 710,712<br>
   <img src="step-77.png" width="512" alt="step 77: 👁 watched, 7.6 s after click at 710,712">

78. 👁 watched, click at 710,712<br>
   <img src="step-78.png" width="512" alt="step 78: 👁 watched, click at 710,712">

79. after: click at 710,712<br>
   <img src="step-79.png" width="512" alt="step 79: after: click at 710,712">

80. after: click at 710,712<br>
   <img src="step-80.png" width="512" alt="step 80: after: click at 710,712">

81. after: click at 830,712<br>
   <img src="step-81.png" width="512" alt="step 81: after: click at 830,712">

**The screen it ended on**, after: click at 830,712

<img src="final.png" width="512" alt="a second tap within two seconds changes nothing: the final screen">
