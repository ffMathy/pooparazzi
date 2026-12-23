# Watch · main after waking up

✅ **Holds.** After Woke up at 2:42 PM, Main (watch time 2:42) shows the sleep edge button reading "Start sleep" over the history icon and "just now", in the state "Awake since 2:42 PM". The title line is empty: nothing shows between the time and the Feed row, and the screen reader lists only Feed, Diaper and Start sleep.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: main after waking up
Given a sleep that started 10 minutes ago and has just ended with Woke up
When the parent is back on Main
Then the sleep edge button reads "Start sleep" over how long awake in clock minutes ("just now" within the wake-up's minute), in the state "Awake since" the wake-up's time
And the title line says nothing
```

**Test data**

- a new watch with no feeds or diapers logged
- a sleep started on the watch, its start moved back 10 minutes to 2:31 PM, ended with Woke up at 2:42 PM (Slept 11m in clock minutes)

**Steps** (72)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,494<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,494">

4. after: click at 227,382<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,382">

5. after: click at 75,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 75,712">

6. after: click at 695,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 695,712">

7. after: click at 227,191<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,191">

8. after: click at 155,324<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 155,324">

9. after: click at 155,324<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 155,324">

10. after: wait 1.5 s<br>
   <img src="step-10.png" width="512" alt="step 10: after: wait 1.5 s">

11. 👁 watched, 0.6 s after click at 227,480<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 227,480">

12. 👁 watched, 1.1 s after click at 227,480<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 227,480">

13. 👁 watched, 1.6 s after click at 227,480<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.6 s after click at 227,480">

14. 👁 watched, 2.1 s after click at 227,480<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.1 s after click at 227,480">

15. 👁 watched, 2.6 s after click at 227,480<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.6 s after click at 227,480">

16. 👁 watched, wait 1 s<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, wait 1 s">

17. 👁 watched, 1.1 s after wait 1 s<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after wait 1 s">

18. 👁 watched, 2.1 s after wait 1 s<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 2.1 s after wait 1 s">

19. 👁 watched, 3.1 s after wait 1 s<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 3.1 s after wait 1 s">

20. 👁 watched, 4.1 s after wait 1 s<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 4.1 s after wait 1 s">

21. 👁 watched, 5.1 s after wait 1 s<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 5.1 s after wait 1 s">

22. 👁 watched, click at 825,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 825,712">

23. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 0.6 s after click at 825,712">

24. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.1 s after click at 825,712">

25. 👁 watched, 1.6 s after click at 825,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.6 s after click at 825,712">

26. 👁 watched, click at 227,236<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 227,236">

27. 👁 watched, 0.6 s after click at 227,236<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.6 s after click at 227,236">

28. 👁 watched, 1.1 s after click at 227,236<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.1 s after click at 227,236">

29. 👁 watched, 1.6 s after click at 227,236<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.6 s after click at 227,236">

30. 👁 watched, 2.1 s after click at 227,236<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 2.1 s after click at 227,236">

31. 👁 watched, click at 825,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, click at 825,712">

32. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 0.6 s after click at 825,712">

33. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.1 s after click at 825,712">

34. 👁 watched, 1.6 s after click at 825,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.6 s after click at 825,712">

35. 👁 watched, 2.1 s after click at 825,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 2.1 s after click at 825,712">

36. 👁 watched, 2.6 s after click at 825,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 2.6 s after click at 825,712">

37. 👁 watched, click at 695,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, click at 695,712">

38. 👁 watched, 0.6 s after click at 695,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 0.6 s after click at 695,712">

39. 👁 watched, 1.1 s after click at 695,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 1.1 s after click at 695,712">

40. 👁 watched, 1.6 s after click at 695,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 1.6 s after click at 695,712">

41. 👁 watched, 2.1 s after click at 695,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 2.1 s after click at 695,712">

42. 👁 watched, 2.6 s after click at 695,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 2.6 s after click at 695,712">

43. 👁 watched, 3.1 s after click at 695,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 3.1 s after click at 695,712">

44. 👁 watched, 3.6 s after click at 695,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 3.6 s after click at 695,712">

45. 👁 watched, click at 695,712<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, click at 695,712">

46. 👁 watched, 0.6 s after click at 695,712<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 0.6 s after click at 695,712">

47. 👁 watched, 1.1 s after click at 695,712<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 1.1 s after click at 695,712">

48. 👁 watched, 1.6 s after click at 695,712<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 1.6 s after click at 695,712">

49. 👁 watched, 2.1 s after click at 695,712<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 2.1 s after click at 695,712">

50. 👁 watched, 2.6 s after click at 695,712<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 2.6 s after click at 695,712">

51. 👁 watched, 3.1 s after click at 695,712<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 3.1 s after click at 695,712">

52. 👁 watched, 3.6 s after click at 695,712<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 3.6 s after click at 695,712">

53. 👁 watched, wait 5 s<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, wait 5 s">

54. 👁 watched, 5.1 s after wait 5 s<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 5.1 s after wait 5 s">

55. 👁 watched, wait 5 s<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, wait 5 s">

56. 👁 watched, click at 572,712<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, click at 572,712">

57. after: click at 227,480<br>
   <img src="step-57.png" width="512" alt="step 57: after: click at 227,480">

58. after: click at 227,494<br>
   <img src="step-58.png" width="512" alt="step 58: after: click at 227,494">

59. after: wait 4 s<br>
   <img src="step-59.png" width="512" alt="step 59: after: wait 4 s">

60. after: click at 227,191<br>
   <img src="step-60.png" width="512" alt="step 60: after: click at 227,191">

61. after: click at 155,324<br>
   <img src="step-61.png" width="512" alt="step 61: after: click at 155,324">

62. after: click at 155,324<br>
   <img src="step-62.png" width="512" alt="step 62: after: click at 155,324">

63. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, 0.6 s after click at 227,508">

64. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, 1.1 s after click at 227,508">

65. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 1.6 s after click at 227,508">

66. 👁 watched, click at 227,480<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, click at 227,480">

67. 👁 watched, 1.1 s after click at 227,480<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, 1.1 s after click at 227,480">

68. 👁 watched, 2.1 s after click at 227,480<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, 2.1 s after click at 227,480">

69. 👁 watched, 3.1 s after click at 227,480<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, 3.1 s after click at 227,480">

70. 👁 watched, 4.1 s after click at 227,480<br>
   <img src="step-70.png" width="512" alt="step 70: 👁 watched, 4.1 s after click at 227,480">

71. 👁 watched, 5.1 s after click at 227,480<br>
   <img src="step-71.png" width="512" alt="step 71: 👁 watched, 5.1 s after click at 227,480">

72. 👁 watched, 6.1 s after click at 227,480<br>
   <img src="step-72.png" width="512" alt="step 72: 👁 watched, 6.1 s after click at 227,480">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="main after waking up: the final screen">
