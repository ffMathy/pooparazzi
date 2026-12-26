# WatchSleep · a second tap within two seconds changes nothing on the watch

✅ **Holds.** Tapping Woke up within two seconds of the sleep's start turned the edge button to "Already" over "asleep", spoken "Already asleep", with the title still "Asleep &lt;1m". About two seconds of app time later the button reads "Woke up" again (spoken "Woke up, end sleep · Asleep since 6:33 PM"), and the title still says "Asleep &lt;1m", so the sleep kept running.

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

- a fresh sleep started on the watch at 6:33 PM, its Logged closed with a tap on the background
- earlier trial sleeps on the watch, each cancelled or undone before the fresh one
- the test clock set to 0.3 s a step, so the two seconds could be stepped through

**Steps** (71)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 840,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 840,712">

3. after: wait 0.5 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 0.5 s">

4. after: wait 0.5 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 0.5 s">

5. 👁 watched, 0.6 s after click at 60,400<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 60,400">

6. 👁 watched, 1.1 s after click at 60,400<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 60,400">

7. 👁 watched, 1.6 s after click at 60,400<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.6 s after click at 60,400">

8. 👁 watched, 2.1 s after click at 60,400<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 60,400">

9. 👁 watched, 2.6 s after click at 60,400<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.6 s after click at 60,400">

10. 👁 watched, wait 0.3 s<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, wait 0.3 s">

11. after: click at 60,400<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 60,400">

12. 👁 watched, 0.6 s after click at 227,490<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.6 s after click at 227,490">

13. 👁 watched, 1.1 s after click at 227,490<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 227,490">

14. 👁 watched, 1.6 s after click at 227,490<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.6 s after click at 227,490">

15. 👁 watched, 2.1 s after click at 227,490<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.1 s after click at 227,490">

16. 👁 watched, 2.6 s after click at 227,490<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.6 s after click at 227,490">

17. 👁 watched, 3.1 s after click at 227,490<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 3.1 s after click at 227,490">

18. 👁 watched, 3.6 s after click at 227,490<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 3.6 s after click at 227,490">

19. 👁 watched, wait 0.5 s<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, wait 0.5 s">

20. 👁 watched, 0.6 s after wait 0.5 s<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 0.6 s after wait 0.5 s">

21. 👁 watched, 1.1 s after wait 0.5 s<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.1 s after wait 0.5 s">

22. 👁 watched, 1.6 s after wait 0.5 s<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.6 s after wait 0.5 s">

23. 👁 watched, 2.1 s after wait 0.5 s<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 2.1 s after wait 0.5 s">

24. 👁 watched, 2.6 s after wait 0.5 s<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 2.6 s after wait 0.5 s">

25. 👁 watched, click at 950,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, click at 950,712">

26. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 0.6 s after click at 950,712">

27. 👁 watched, wait 0.3 s<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, wait 0.3 s">

28. after: click at 227,490<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 227,490">

29. after: click at 950,712<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 950,712">

30. after: click at 840,712<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 840,712">

31. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 0.6 s after click at 950,712">

32. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.1 s after click at 950,712">

33. 👁 watched, wait 0.3 s<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, wait 0.3 s">

34. after: click at 950,712<br>
   <img src="step-34.png" width="512" alt="step 34: after: click at 950,712">

35. 👁 watched, 0.6 s after click at 100,250<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 0.6 s after click at 100,250">

36. 👁 watched, 1.1 s after click at 100,250<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.1 s after click at 100,250">

37. 👁 watched, click at 950,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, click at 950,712">

38. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 0.6 s after click at 950,712">

39. 👁 watched, click at 950,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, click at 950,712">

40. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 0.6 s after click at 950,712">

41. 👁 watched, click at 100,250<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, click at 100,250">

42. 👁 watched, 0.6 s after click at 100,250<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 0.6 s after click at 100,250">

43. 👁 watched, click at 227,490<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, click at 227,490">

44. after: click at 100,250<br>
   <img src="step-44.png" width="512" alt="step 44: after: click at 100,250">

45. 👁 watched, 0.6 s after double-click at 950,712<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 0.6 s after double-click at 950,712">

46. 👁 watched, double-click at 950,712<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, double-click at 950,712">

47. 👁 watched, 0.6 s after double-click at 950,712<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 0.6 s after double-click at 950,712">

48. 👁 watched, double-click at 950,712<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, double-click at 950,712">

49. 👁 watched, 0.6 s after double-click at 950,712<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 0.6 s after double-click at 950,712">

50. 👁 watched, wait 0.3 s<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, wait 0.3 s">

51. after: double-click at 950,712<br>
   <img src="step-51.png" width="512" alt="step 51: after: double-click at 950,712">

52. 👁 watched, 0.4 s after click at 950,712<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 0.4 s after click at 950,712">

53. 👁 watched, 0.7 s after click at 950,712<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 0.7 s after click at 950,712">

54. after: click at 950,712<br>
   <img src="step-54.png" width="512" alt="step 54: after: click at 950,712">

55. 👁 watched, 0.4 s after click at 950,712<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 0.4 s after click at 950,712">

56. 👁 watched, click at 100,250<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, click at 100,250">

57. 👁 watched, 0.4 s after click at 100,250<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 0.4 s after click at 100,250">

58. 👁 watched, click at 227,490<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, click at 227,490">

59. 👁 watched, 0.4 s after click at 227,490<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 0.4 s after click at 227,490">

60. 👁 watched, 0.7 s after click at 227,490<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 0.7 s after click at 227,490">

61. 👁 watched, 1 s after click at 227,490<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 1 s after click at 227,490">

62. after: click at 950,712<br>
   <img src="step-62.png" width="512" alt="step 62: after: click at 950,712">

63. 👁 watched, 0.4 s after double-click at 950,712<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, 0.4 s after double-click at 950,712">

64. 👁 watched, 0.7 s after double-click at 950,712<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, 0.7 s after double-click at 950,712">

65. 👁 watched, double-click at 950,712<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, double-click at 950,712">

66. 👁 watched, 0.4 s after double-click at 950,712<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, 0.4 s after double-click at 950,712">

67. 👁 watched, 0.7 s after double-click at 950,712<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, 0.7 s after double-click at 950,712">

68. 👁 watched, double-click at 950,712<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, double-click at 950,712">

69. 👁 watched, 0.4 s after double-click at 950,712<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, 0.4 s after double-click at 950,712">

70. 👁 watched, 0.7 s after double-click at 950,712<br>
   <img src="step-70.png" width="512" alt="step 70: 👁 watched, 0.7 s after double-click at 950,712">

71. 👁 watched, 1 s after double-click at 950,712<br>
   <img src="step-71.png" width="512" alt="step 71: 👁 watched, 1 s after double-click at 950,712">

**The screen it ended on**, after: double-click at 950,712

<img src="final.png" width="512" alt="a second tap within two seconds changes nothing on the watch: the final screen">
