# Watch · main while the baby sleeps

✅ **Holds.** With a sleep started at 2:24 PM, Main's title line reads "Asleep 14m", spoken "Asleep, 14 minutes, since 2:24 PM". The sleep edge button reads "Woke up" over the history icon and "14m", spoken "Woke up, end sleep" in the state "Asleep since 2:24 PM". The watch face read 2:38 PM just before, so 14m is the right number of clock minutes, and both durations were seen turning from 13m to 14m together. The exact "Asleep 10m" moment was not seen, because setting the start back took over a minute. Outside this scenario: Main's top time text still reads 2:36, stale since the harness's stepped clock was used, and the durations also lagged a minute while the clock was stepped.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: main while the baby sleeps
Given a sleep that started 10 minutes ago
When the parent is on Main
Then the title line reads "Asleep" and how long in clock minutes since the start ("Asleep 10m" right then, "Asleep 11m" once the minute turns), spoken "Asleep," that duration ", since" the sleep's start
And the sleep edge button reads "Woke up" over that duration after the history icon, spoken "Woke up, end sleep", in the state "Asleep since" the sleep's start
```

**Test data**

- a sleep started on the watch at 2:34 PM, its start set back 10 minutes to 2:24 PM with -5m twice, still running
- already there from before: a food feed at 2:33 PM and a pee diaper at 2:34 PM

**Steps** (67)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1.5 s">

3. 👁 watched, 0.6 s after click at 227,382<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after click at 227,382">

4. 👁 watched, 1.1 s after click at 227,382<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 227,382">

5. 👁 watched, 1.6 s after click at 227,382<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.6 s after click at 227,382">

6. 👁 watched, click at 227,382<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 227,382">

7. 👁 watched, 0.6 s after click at 227,382<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 227,382">

8. 👁 watched, 1.1 s after click at 227,382<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 227,382">

9. 👁 watched, wait 1.5 s<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, wait 1.5 s">

10. after: click at 227,382<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 227,382">

11. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 155,324">

12. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 155,324">

13. 👁 watched, 1.6 s after click at 155,324<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.6 s after click at 155,324">

14. 👁 watched, 2.1 s after click at 155,324<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.1 s after click at 155,324">

15. after: click at 155,324<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 155,324">

16. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.6 s after click at 227,508">

17. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 227,508">

18. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.6 s after click at 227,508">

19. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 2.1 s after click at 227,508">

20. 👁 watched, 2.6 s after click at 227,508<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 2.6 s after click at 227,508">

21. 👁 watched, wait 1 s<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, wait 1 s">

22. 👁 watched, 1.1 s after wait 1 s<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after wait 1 s">

23. 👁 watched, 2.1 s after wait 1 s<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 2.1 s after wait 1 s">

24. 👁 watched, 3.1 s after wait 1 s<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 3.1 s after wait 1 s">

25. 👁 watched, 4.1 s after wait 1 s<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 4.1 s after wait 1 s">

26. 👁 watched, 5.1 s after wait 1 s<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 5.1 s after wait 1 s">

27. 👁 watched, click at 825,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, click at 825,712">

28. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.1 s after click at 825,712">

29. 👁 watched, 2.1 s after click at 825,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 2.1 s after click at 825,712">

30. 👁 watched, 3.1 s after click at 825,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 3.1 s after click at 825,712">

31. 👁 watched, click at 227,250<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, click at 227,250">

32. 👁 watched, 1.1 s after click at 227,250<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.1 s after click at 227,250">

33. 👁 watched, 2.1 s after click at 227,250<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 2.1 s after click at 227,250">

34. 👁 watched, 3.1 s after click at 227,250<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 3.1 s after click at 227,250">

35. 👁 watched, click at 825,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, click at 825,712">

36. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.1 s after click at 825,712">

37. 👁 watched, 2.1 s after click at 825,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 2.1 s after click at 825,712">

38. 👁 watched, click at 825,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, click at 825,712">

39. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 1.1 s after click at 825,712">

40. 👁 watched, 2.1 s after click at 825,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 2.1 s after click at 825,712">

41. 👁 watched, 3.1 s after click at 825,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 3.1 s after click at 825,712">

42. 👁 watched, 4.1 s after click at 825,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 4.1 s after click at 825,712">

43. 👁 watched, 5.1 s after click at 825,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 5.1 s after click at 825,712">

44. 👁 watched, click at 695,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, click at 695,712">

45. 👁 watched, 1.1 s after click at 695,712<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 1.1 s after click at 695,712">

46. 👁 watched, 2.1 s after click at 695,712<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 2.1 s after click at 695,712">

47. 👁 watched, click at 695,712<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, click at 695,712">

48. 👁 watched, 1.1 s after click at 695,712<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 1.1 s after click at 695,712">

49. 👁 watched, 2.1 s after click at 695,712<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 2.1 s after click at 695,712">

50. 👁 watched, 3.1 s after click at 695,712<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 3.1 s after click at 695,712">

51. 👁 watched, wait 1 s<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, wait 1 s">

52. 👁 watched, 5.1 s after wait 1 s<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 5.1 s after wait 1 s">

53. 👁 watched, wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several">

54. 👁 watched, 2.6 s after wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 2.6 s after wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several">

55. 👁 watched, 5.1 s after wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 5.1 s after wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several">

56. 👁 watched, 7.6 s after wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 7.6 s after wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several">

57. 👁 watched, wait 15 s<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, wait 15 s">

58. 👁 watched, 2.6 s after wait 15 s<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 2.6 s after wait 15 s">

59. 👁 watched, 5.1 s after wait 15 s<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 5.1 s after wait 15 s">

60. 👁 watched, 7.6 s after wait 15 s<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 7.6 s after wait 15 s">

61. 👁 watched, click at 226,712<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, click at 226,712">

62. 👁 watched, 1.1 s after click at 226,712<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 1.1 s after click at 226,712">

63. 👁 watched, 2.1 s after click at 226,712<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, 2.1 s after click at 226,712">

64. 👁 watched, click at 226,527<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, click at 226,527">

65. 👁 watched, 1.1 s after click at 226,527<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 1.1 s after click at 226,527">

66. 👁 watched, 2.1 s after click at 226,527<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, 2.1 s after click at 226,527">

67. 👁 watched, 3.1 s after click at 226,527<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, 3.1 s after click at 226,527">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="main while the baby sleeps: the final screen">
