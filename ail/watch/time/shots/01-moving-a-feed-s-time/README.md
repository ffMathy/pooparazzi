# WatchTime · moving a feed's time

✅ **Holds.** Tapping the time on Logged ("Food at 12:46 AM") opened Time, reading "Feed" over "12:46 AM" with −5m, +5m and Done. +5m is read as "5 minutes later · button, disabled", as the time is now. With the clock at 0.3 s a step, a double tap at a point that also lies on −5m opened Time and left it at "Feed" 12:46 AM, so the second tap was ignored within the half second; a −5m tap after the half second had moved it to 12:41 AM.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: moving a feed's time
Given Logged for a food feed logged just now, after its first second
When the parent taps its time
Then Time reads "Feed" over the feed's time, with −5m, +5m and Done
And +5m can't be tapped, as the time is now, and for half a second nothing can be tapped
```

**Test data**

- a food feed logged on the watch at 12:46 AM, its Logged open after its first second
- an earlier food feed logged on the watch at 12:46 AM, whose Logged closed before its time was tapped
- the test clock slowed to 0.3 s a step to check the half second of ignored taps

**Steps** (71)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,271<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,271">

3. 👁 watched, 0.5 s after click at 200,484<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.5 s after click at 200,484">

4. 👁 watched, 0.9 s after click at 200,484<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.9 s after click at 200,484">

5. 👁 watched, 1.3 s after click at 200,484<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.3 s after click at 200,484">

6. after: click at 200,484<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 200,484">

7. after: click at 840,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 840,712">

8. after: wait 1 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 1 s">

9. 👁 watched, 0.6 s after click at 200,484<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after click at 200,484">

10. 👁 watched, 1.1 s after click at 200,484<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 200,484">

11. 👁 watched, 1.6 s after click at 200,484<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.6 s after click at 200,484">

12. 👁 watched, click at 950,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 950,712">

13. 👁 watched, 0.3 s after click at 950,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.3 s after click at 950,712">

14. 👁 watched, 0.5 s after click at 950,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.5 s after click at 950,712">

15. 👁 watched, 0.7 s after click at 950,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.7 s after click at 950,712">

16. after: click at 200,484<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 200,484">

17. 👁 watched, 0.3 s after click at 240,381<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.3 s after click at 240,381">

18. 👁 watched, 0.5 s after click at 240,381<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.5 s after click at 240,381">

19. 👁 watched, 0.7 s after click at 240,381<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.7 s after click at 240,381">

20. 👁 watched, 0.9 s after click at 240,381<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 0.9 s after click at 240,381">

21. 👁 watched, 1.1 s after click at 240,381<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.1 s after click at 240,381">

22. 👁 watched, 1.3 s after click at 240,381<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.3 s after click at 240,381">

23. 👁 watched, click at 155,324<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 155,324">

24. 👁 watched, 0.3 s after click at 155,324<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.3 s after click at 155,324">

25. 👁 watched, 0.5 s after click at 155,324<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 0.5 s after click at 155,324">

26. 👁 watched, 0.7 s after click at 155,324<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 0.7 s after click at 155,324">

27. 👁 watched, 0.9 s after click at 155,324<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.9 s after click at 155,324">

28. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.1 s after click at 155,324">

29. 👁 watched, 1.3 s after click at 155,324<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.3 s after click at 155,324">

30. 👁 watched, 1.5 s after click at 155,324<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.5 s after click at 155,324">

31. after: click at 240,381<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 240,381">

32. 👁 watched, 0.4 s after click at 75,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 0.4 s after click at 75,712">

33. 👁 watched, 0.7 s after click at 75,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 0.7 s after click at 75,712">

34. 👁 watched, 1 s after click at 75,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1 s after click at 75,712">

35. 👁 watched, 1.3 s after click at 75,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.3 s after click at 75,712">

36. 👁 watched, click at 950,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, click at 950,712">

37. 👁 watched, 0.4 s after click at 950,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 0.4 s after click at 950,712">

38. 👁 watched, 0.7 s after click at 950,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 0.7 s after click at 950,712">

39. 👁 watched, 1 s after click at 950,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 1 s after click at 950,712">

40. 👁 watched, double-click at 155,343<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, double-click at 155,343">

41. 👁 watched, 0.3 s after double-click at 155,343<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 0.3 s after double-click at 155,343">

42. 👁 watched, 0.5 s after double-click at 155,343<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 0.5 s after double-click at 155,343">

43. 👁 watched, 0.7 s after double-click at 155,343<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 0.7 s after double-click at 155,343">

44. 👁 watched, 0.9 s after double-click at 155,343<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 0.9 s after double-click at 155,343">

45. 👁 watched, 1.1 s after double-click at 155,343<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 1.1 s after double-click at 155,343">

46. 👁 watched, 1.3 s after double-click at 155,343<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 1.3 s after double-click at 155,343">

47. 👁 watched, 1.5 s after double-click at 155,343<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 1.5 s after double-click at 155,343">

48. after: click at 75,712<br>
   <img src="step-48.png" width="512" alt="step 48: after: click at 75,712">

49. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 0.6 s after click at 840,712">

50. 👁 watched, click at 75,712<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, click at 75,712">

51. 👁 watched, 0.4 s after click at 75,712<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 0.4 s after click at 75,712">

52. 👁 watched, 0.7 s after click at 75,712<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 0.7 s after click at 75,712">

53. 👁 watched, 1 s after click at 75,712<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 1 s after click at 75,712">

54. 👁 watched, 1.3 s after click at 75,712<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 1.3 s after click at 75,712">

55. 👁 watched, click at 950,712<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, click at 950,712">

56. 👁 watched, 0.4 s after click at 950,712<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 0.4 s after click at 950,712">

57. 👁 watched, 0.7 s after click at 950,712<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 0.7 s after click at 950,712">

58. 👁 watched, click at 950,712<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, click at 950,712">

59. 👁 watched, 0.4 s after click at 950,712<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 0.4 s after click at 950,712">

60. 👁 watched, 0.7 s after click at 950,712<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 0.7 s after click at 950,712">

61. 👁 watched, click at 950,712<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, click at 950,712">

62. 👁 watched, 0.4 s after click at 950,712<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 0.4 s after click at 950,712">

63. 👁 watched, 0.7 s after click at 950,712<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, 0.7 s after click at 950,712">

64. 👁 watched, double-click at 155,343<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, double-click at 155,343">

65. 👁 watched, 0.3 s after double-click at 155,343<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 0.3 s after double-click at 155,343">

66. 👁 watched, 0.5 s after double-click at 155,343<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, 0.5 s after double-click at 155,343">

67. 👁 watched, 0.7 s after double-click at 155,343<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, 0.7 s after double-click at 155,343">

68. 👁 watched, 0.9 s after double-click at 155,343<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, 0.9 s after double-click at 155,343">

69. 👁 watched, 1.1 s after double-click at 155,343<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, 1.1 s after double-click at 155,343">

70. 👁 watched, 1.3 s after double-click at 155,343<br>
   <img src="step-70.png" width="512" alt="step 70: 👁 watched, 1.3 s after double-click at 155,343">

71. 👁 watched, 1.5 s after double-click at 155,343<br>
   <img src="step-71.png" width="512" alt="step 71: 👁 watched, 1.5 s after double-click at 155,343">

**The screen it ended on**, after: click at 840,712

<img src="final.png" width="512" alt="moving a feed's time: the final screen">
