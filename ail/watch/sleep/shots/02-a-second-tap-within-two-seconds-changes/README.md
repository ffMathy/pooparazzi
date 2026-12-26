# WatchSleep · a second tap within two seconds changes nothing on the watch

✅ **Holds.** Tapping Woke up within two seconds of the start turned the sleep edge button to "Already" over "asleep", read by TalkBack as "Already asleep · Asleep since 8:03 PM", while the title stayed "Asleep &lt;1m". After about two seconds of app time (six more 0.3 s clock steps) the button reads "Woke up" again, with the title still "Asleep &lt;1m" and TalkBack reading "Asleep since 8:03 PM", so the sleep kept running.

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

- a sleep started on the watch at 8:03 PM, its Logged closed with a tap on the background, still running
- the app's clock set to 0.3 s a step, so the second tap fell within two seconds of the start

**Steps** (77)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 841,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 841,712">

3. after: wait 0.3 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 0.3 s">

4. 👁 watched, 0.5 s after click at 227,494<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.5 s after click at 227,494">

5. 👁 watched, 0.9 s after click at 227,494<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.9 s after click at 227,494">

6. 👁 watched, 1.3 s after click at 227,494<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.3 s after click at 227,494">

7. 👁 watched, 1.7 s after click at 227,494<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.7 s after click at 227,494">

8. 👁 watched, 2.1 s after click at 227,494<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 227,494">

9. 👁 watched, 2.5 s after click at 227,494<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.5 s after click at 227,494">

10. 👁 watched, 2.9 s after click at 227,494<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.9 s after click at 227,494">

11. 👁 watched, 3.3 s after click at 227,494<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 3.3 s after click at 227,494">

12. 👁 watched, 3.7 s after click at 227,494<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 3.7 s after click at 227,494">

13. 👁 watched, click at 950,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 950,712">

14. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after click at 950,712">

15. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 950,712">

16. 👁 watched, click at 227,494<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 227,494">

17. 👁 watched, 0.6 s after click at 227,494<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.6 s after click at 227,494">

18. 👁 watched, click at 110,200<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 110,200">

19. 👁 watched, 0.4 s after click at 110,200<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.4 s after click at 110,200">

20. 👁 watched, 0.7 s after click at 110,200<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 0.7 s after click at 110,200">

21. 👁 watched, click at 110,200<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 110,200">

22. 👁 watched, 0.4 s after click at 110,200<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.4 s after click at 110,200">

23. 👁 watched, 0.7 s after click at 110,200<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 0.7 s after click at 110,200">

24. after: click at 227,494<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 227,494">

25. 👁 watched, 0.5 s after click at 227,494<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 0.5 s after click at 227,494">

26. 👁 watched, 0.9 s after click at 227,494<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 0.9 s after click at 227,494">

27. 👁 watched, 1.3 s after click at 227,494<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.3 s after click at 227,494">

28. 👁 watched, 1.7 s after click at 227,494<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.7 s after click at 227,494">

29. 👁 watched, 2.1 s after click at 227,494<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 2.1 s after click at 227,494">

30. 👁 watched, 2.5 s after click at 227,494<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 2.5 s after click at 227,494">

31. 👁 watched, 2.9 s after click at 227,494<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 2.9 s after click at 227,494">

32. 👁 watched, 3.3 s after click at 227,494<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 3.3 s after click at 227,494">

33. 👁 watched, 3.7 s after click at 227,494<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 3.7 s after click at 227,494">

34. 👁 watched, double-click at 100,190<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, double-click at 100,190">

35. 👁 watched, 0.5 s after double-click at 100,190<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 0.5 s after double-click at 100,190">

36. 👁 watched, 0.9 s after double-click at 100,190<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 0.9 s after double-click at 100,190">

37. 👁 watched, click at 841,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, click at 841,712">

38. 👁 watched, 0.5 s after click at 841,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 0.5 s after click at 841,712">

39. 👁 watched, 0.9 s after click at 841,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 0.9 s after click at 841,712">

40. 👁 watched, click at 227,494<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, click at 227,494">

41. 👁 watched, 0.5 s after click at 227,494<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 0.5 s after click at 227,494">

42. 👁 watched, 0.9 s after click at 227,494<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 0.9 s after click at 227,494">

43. 👁 watched, click at 100,190<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, click at 100,190">

44. 👁 watched, 0.5 s after click at 100,190<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 0.5 s after click at 100,190">

45. 👁 watched, click at 100,190<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, click at 100,190">

46. 👁 watched, 0.5 s after click at 100,190<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 0.5 s after click at 100,190">

47. 👁 watched, click at 100,190<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, click at 100,190">

48. 👁 watched, 0.5 s after click at 100,190<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 0.5 s after click at 100,190">

49. 👁 watched, click at 100,190<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, click at 100,190">

50. 👁 watched, 0.5 s after click at 100,190<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 0.5 s after click at 100,190">

51. 👁 watched, click at 227,490<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, click at 227,490">

52. 👁 watched, 0.5 s after click at 227,490<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 0.5 s after click at 227,490">

53. 👁 watched, 0.9 s after click at 227,490<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 0.9 s after click at 227,490">

54. 👁 watched, 1.3 s after click at 227,490<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 1.3 s after click at 227,490">

55. 👁 watched, 1.7 s after click at 227,490<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 1.7 s after click at 227,490">

56. 👁 watched, 2.1 s after click at 227,490<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 2.1 s after click at 227,490">

57. 👁 watched, 2.5 s after click at 227,490<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 2.5 s after click at 227,490">

58. 👁 watched, 2.9 s after click at 227,490<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 2.9 s after click at 227,490">

59. 👁 watched, 3.3 s after click at 227,490<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 3.3 s after click at 227,490">

60. 👁 watched, 3.7 s after click at 227,490<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 3.7 s after click at 227,490">

61. 👁 watched, click at 950,712<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, click at 950,712">

62. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 0.6 s after click at 950,712">

63. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, 1.1 s after click at 950,712">

64. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, 1.6 s after click at 950,712">

65. 👁 watched, 2.1 s after click at 950,712<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 2.1 s after click at 950,712">

66. 👁 watched, 2.6 s after click at 950,712<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, 2.6 s after click at 950,712">

67. 👁 watched, click at 950,712<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, click at 950,712">

68. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, 0.6 s after click at 950,712">

69. 👁 watched, click at 950,712<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, click at 950,712">

70. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-70.png" width="512" alt="step 70: 👁 watched, 0.6 s after click at 950,712">

71. 👁 watched, click at 950,712<br>
   <img src="step-71.png" width="512" alt="step 71: 👁 watched, click at 950,712">

72. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-72.png" width="512" alt="step 72: 👁 watched, 0.6 s after click at 950,712">

73. 👁 watched, click at 950,712<br>
   <img src="step-73.png" width="512" alt="step 73: 👁 watched, click at 950,712">

74. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-74.png" width="512" alt="step 74: 👁 watched, 0.6 s after click at 950,712">

75. 👁 watched, click at 950,712<br>
   <img src="step-75.png" width="512" alt="step 75: 👁 watched, click at 950,712">

76. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-76.png" width="512" alt="step 76: 👁 watched, 0.6 s after click at 950,712">

77. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-77.png" width="512" alt="step 77: 👁 watched, 1.1 s after click at 950,712">

**The screen it ended on**, after: click at 227,494

<img src="final.png" width="512" alt="a second tap within two seconds changes nothing on the watch: the final screen">
