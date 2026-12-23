# WatchTime · swiping back from time keeps the time

✅ **Holds.** Time read "Feed · −5m" over 3:09 PM; after swiping right (Back) once, Logged is back reading "Food at 3:14 PM", the feed's own time as Logged showed it before Time was opened, so nothing moved.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: swiping back from time keeps the time
Given Time for a food feed, moved to "−5m"
When the parent swipes right
Then Logged is back reading "Food at" the feed's own time, and nothing moved
```

**Test data**

- a food feed logged on the watch at 3:13 PM (its Logged closed before its time could be tapped)
- a food feed logged on the watch at 3:14 PM, its time moved to −5m (3:09 PM) in Time without tapping Done
- the watch started fresh with New watch, and its clock set to 0.85 s a step

**Steps** (67)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1.5 s">

3. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.1 s after click at 825,712">

4. 👁 watched, 2.1 s after click at 825,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 2.1 s after click at 825,712">

5. 👁 watched, click at 75,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 75,712">

6. 👁 watched, 1.1 s after click at 75,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 75,712">

7. 👁 watched, 2.1 s after click at 75,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 75,712">

8. 👁 watched, click at 227,456<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 227,456">

9. 👁 watched, 0.6 s after click at 227,456<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after click at 227,456">

10. 👁 watched, 1.1 s after click at 227,456<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 227,456">

11. 👁 watched, 1.6 s after click at 227,456<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.6 s after click at 227,456">

12. 👁 watched, click at 364,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 364,712">

13. 👁 watched, 0.6 s after click at 364,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 364,712">

14. 👁 watched, 1.1 s after click at 364,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 364,712">

15. 👁 watched, 1.6 s after click at 364,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.6 s after click at 364,712">

16. 👁 watched, click at 227,270<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 227,270">

17. 👁 watched, 0.6 s after click at 227,270<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.6 s after click at 227,270">

18. 👁 watched, 1.1 s after click at 227,270<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 227,270">

19. 👁 watched, 1.6 s after click at 227,270<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.6 s after click at 227,270">

20. 👁 watched, click at 227,270<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 227,270">

21. 👁 watched, 0.6 s after click at 227,270<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.6 s after click at 227,270">

22. 👁 watched, 1 s after click at 227,270<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1 s after click at 227,270">

23. 👁 watched, 1.6 s after click at 227,270<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.6 s after click at 227,270">

24. 👁 watched, wait 1.5 s<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, wait 1.5 s">

25. 👁 watched, 0.7 s after wait 1.5 s<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 0.7 s after wait 1.5 s">

26. 👁 watched, 1.3 s after wait 1.5 s<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.3 s after wait 1.5 s">

27. 👁 watched, 1.9 s after wait 1.5 s<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.9 s after wait 1.5 s">

28. 👁 watched, 2.5 s after wait 1.5 s<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 2.5 s after wait 1.5 s">

29. 👁 watched, click at 227,270<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, click at 227,270">

30. 👁 watched, 0.7 s after click at 227,270<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 0.7 s after click at 227,270">

31. 👁 watched, 1.3 s after click at 227,270<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.3 s after click at 227,270">

32. 👁 watched, 1.9 s after click at 227,270<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.9 s after click at 227,270">

33. 👁 watched, click at 572,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, click at 572,712">

34. 👁 watched, 0.7 s after click at 572,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 0.7 s after click at 572,712">

35. 👁 watched, 1.3 s after click at 572,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.3 s after click at 572,712">

36. 👁 watched, 1.8 s after click at 572,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.8 s after click at 572,712">

37. 👁 watched, 2.5 s after click at 572,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 2.5 s after click at 572,712">

38. 👁 watched, click at 227,270<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, click at 227,270">

39. 👁 watched, 0.7 s after click at 227,270<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 0.7 s after click at 227,270">

40. 👁 watched, 1.3 s after click at 227,270<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 1.3 s after click at 227,270">

41. 👁 watched, 1.9 s after click at 227,270<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 1.9 s after click at 227,270">

42. 👁 watched, 2.5 s after click at 227,270<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 2.5 s after click at 227,270">

43. after: click at 825,712<br>
   <img src="step-43.png" width="512" alt="step 43: after: click at 825,712">

44. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 0.6 s after click at 227,484">

45. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 1.1 s after click at 227,484">

46. 👁 watched, 1.6 s after click at 227,484<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 1.6 s after click at 227,484">

47. after: click at 227,484<br>
   <img src="step-47.png" width="512" alt="step 47: after: click at 227,484">

48. after: click at 695,712<br>
   <img src="step-48.png" width="512" alt="step 48: after: click at 695,712">

49. 👁 watched, 0.6 s after click at 227,270<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 0.6 s after click at 227,270">

50. 👁 watched, 1.1 s after click at 227,270<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 1.1 s after click at 227,270">

51. 👁 watched, click at 227,484<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, click at 227,484">

52. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 0.6 s after click at 227,484">

53. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 1.1 s after click at 227,484">

54. 👁 watched, click at 825,712<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, click at 825,712">

55. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 0.6 s after click at 825,712">

56. 👁 watched, click at 250,382<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, click at 250,382">

57. 👁 watched, 0.6 s after click at 250,382<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 0.6 s after click at 250,382">

58. 👁 watched, 1.1 s after click at 250,382<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 1.1 s after click at 250,382">

59. 👁 watched, click at 825,712<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, click at 825,712">

60. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 0.6 s after click at 825,712">

61. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 1.1 s after click at 825,712">

62. after: click at 227,270<br>
   <img src="step-62.png" width="512" alt="step 62: after: click at 227,270">

63. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, 0.6 s after click at 155,324">

64. 👁 watched, click at 75,712<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, click at 75,712">

65. 👁 watched, 0.6 s after click at 75,712<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 0.6 s after click at 75,712">

66. 👁 watched, 1.1 s after click at 75,712<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, 1.1 s after click at 75,712">

67. 👁 watched, 1.6 s after click at 75,712<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, 1.6 s after click at 75,712">

**The screen it ended on**, after: click at 155,324

<img src="final.png" width="512" alt="swiping back from time keeps the time: the final screen">
