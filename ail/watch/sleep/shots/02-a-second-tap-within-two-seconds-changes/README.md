# WatchSleep · a second tap within two seconds changes nothing on the watch

✅ **Holds.** Tapping Woke up within two seconds of starting the sleep turned the sleep edge button to "Already" over "asleep", read by the screen reader as "Already asleep", with the title still "Asleep 1m" and the state "Asleep since 8:43 PM". After about two seconds of app time (stepped at 0.3 s a step) the button reads "Woke up" again, and the sleep is still running: "Asleep 1m", since 8:43 PM.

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

- a sleep started on the watch at 8:43 PM, its Logged closed with a tap on the background, still running
- earlier short sleeps from setup attempts, each ended as "Sleep cancelled"

**Steps** (69)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 695,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 695,712">

3. after: wait 1 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1 s">

4. after: click at 825,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 825,712">

5. after: click at 825,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 825,712">

6. 👁 watched, 0.6 s after click at 395,420<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.6 s after click at 395,420">

7. 👁 watched, 1.1 s after click at 395,420<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 395,420">

8. 👁 watched, click at 395,420<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 395,420">

9. after: click at 395,420<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 395,420">

10. 👁 watched, 0.4 s after wait 0.2 s<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.4 s after wait 0.2 s">

11. 👁 watched, 0.7 s after wait 0.2 s<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.7 s after wait 0.2 s">

12. 👁 watched, 1 s after wait 0.2 s<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1 s after wait 0.2 s">

13. 👁 watched, click at 227,490<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 227,490">

14. 👁 watched, 0.5 s after click at 227,490<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.5 s after click at 227,490">

15. 👁 watched, 0.9 s after click at 227,490<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.9 s after click at 227,490">

16. 👁 watched, 1.3 s after click at 227,490<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.3 s after click at 227,490">

17. 👁 watched, 1.7 s after click at 227,490<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.7 s after click at 227,490">

18. 👁 watched, 2.1 s after click at 227,490<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 2.1 s after click at 227,490">

19. 👁 watched, 2.5 s after click at 227,490<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 2.5 s after click at 227,490">

20. 👁 watched, 2.9 s after click at 227,490<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 2.9 s after click at 227,490">

21. 👁 watched, 3.3 s after click at 227,490<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 3.3 s after click at 227,490">

22. 👁 watched, 3.7 s after click at 227,490<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 3.7 s after click at 227,490">

23. 👁 watched, click at 345,250<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 345,250">

24. 👁 watched, 0.6 s after click at 345,250<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.6 s after click at 345,250">

25. 👁 watched, 1.1 s after click at 345,250<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 345,250">

26. 👁 watched, 1.6 s after click at 345,250<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.6 s after click at 345,250">

27. 👁 watched, click at 345,250<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, click at 345,250">

28. 👁 watched, 0.3 s after click at 345,250<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 0.3 s after click at 345,250">

29. 👁 watched, 0.5 s after click at 345,250<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 0.5 s after click at 345,250">

30. 👁 watched, 0.7 s after click at 345,250<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 0.7 s after click at 345,250">

31. after: wait 0.2 s<br>
   <img src="step-31.png" width="512" alt="step 31: after: wait 0.2 s">

32. 👁 watched, 0.5 s after click at 227,490<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 0.5 s after click at 227,490">

33. 👁 watched, 0.9 s after click at 227,490<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 0.9 s after click at 227,490">

34. 👁 watched, 1.3 s after click at 227,490<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.3 s after click at 227,490">

35. 👁 watched, 1.7 s after click at 227,490<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.7 s after click at 227,490">

36. 👁 watched, 2.1 s after click at 227,490<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 2.1 s after click at 227,490">

37. 👁 watched, 2.5 s after click at 227,490<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 2.5 s after click at 227,490">

38. 👁 watched, 2.9 s after click at 227,490<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 2.9 s after click at 227,490">

39. 👁 watched, 3.3 s after click at 227,490<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 3.3 s after click at 227,490">

40. 👁 watched, 3.7 s after click at 227,490<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 3.7 s after click at 227,490">

41. 👁 watched, click at 695,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, click at 695,712">

42. 👁 watched, 0.6 s after click at 695,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 0.6 s after click at 695,712">

43. 👁 watched, 1.1 s after click at 695,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 1.1 s after click at 695,712">

44. 👁 watched, click at 825,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, click at 825,712">

45. after: click at 227,490<br>
   <img src="step-45.png" width="512" alt="step 45: after: click at 227,490">

46. 👁 watched, 0.6 s after click at 345,250<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 0.6 s after click at 345,250">

47. 👁 watched, 1.1 s after click at 345,250<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 1.1 s after click at 345,250">

48. 👁 watched, click at 825,712<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, click at 825,712">

49. after: click at 345,250<br>
   <img src="step-49.png" width="512" alt="step 49: after: click at 345,250">

50. after: click at 30,285<br>
   <img src="step-50.png" width="512" alt="step 50: after: click at 30,285">

51. 👁 watched, 0.5 s after click at 227,490<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 0.5 s after click at 227,490">

52. 👁 watched, 0.9 s after click at 227,490<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 0.9 s after click at 227,490">

53. 👁 watched, 1.3 s after click at 227,490<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 1.3 s after click at 227,490">

54. 👁 watched, 1.7 s after click at 227,490<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 1.7 s after click at 227,490">

55. 👁 watched, 2.1 s after click at 227,490<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 2.1 s after click at 227,490">

56. 👁 watched, 2.5 s after click at 227,490<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 2.5 s after click at 227,490">

57. 👁 watched, 2.9 s after click at 227,490<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 2.9 s after click at 227,490">

58. 👁 watched, 3.3 s after click at 227,490<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 3.3 s after click at 227,490">

59. 👁 watched, 3.7 s after click at 227,490<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 3.7 s after click at 227,490">

60. 👁 watched, double-click at 825,712<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, double-click at 825,712">

61. 👁 watched, 0.5 s after double-click at 825,712<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 0.5 s after double-click at 825,712">

62. 👁 watched, 0.9 s after double-click at 825,712<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 0.9 s after double-click at 825,712">

63. 👁 watched, double-click at 825,712<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, double-click at 825,712">

64. 👁 watched, 0.5 s after double-click at 825,712<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, 0.5 s after double-click at 825,712">

65. 👁 watched, 0.9 s after double-click at 825,712<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 0.9 s after double-click at 825,712">

66. 👁 watched, double-click at 825,712<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, double-click at 825,712">

67. 👁 watched, 0.5 s after double-click at 825,712<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, 0.5 s after double-click at 825,712">

68. 👁 watched, 0.9 s after double-click at 825,712<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, 0.9 s after double-click at 825,712">

69. 👁 watched, 1.3 s after double-click at 825,712<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, 1.3 s after double-click at 825,712">

**The screen it ended on**, after: click at 227,490

<img src="final.png" width="512" alt="a second tap within two seconds changes nothing on the watch: the final screen">
