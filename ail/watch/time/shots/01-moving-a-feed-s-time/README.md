# WatchTime · moving a feed's time

✅ **Holds.** Tapping the time on Logged ("Food at 7:19 AM", after its first second) opened Time, reading "Feed" over "7:19 AM", with −5m, +5m and Done. Right after it opened, with the clock stepped at 0.3 s, all three buttons were disabled. A step later −5m and Done are enabled, while +5m is still "button, disabled", as the time is now (the watch's clock also reads 7:19).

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

- a food feed logged just now on the watch, at 7:19 AM
- the app's clock set to 0.3 s a step, to see Time's first half second

**Steps** (71)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 0.6 s after click at 227,271">

3. 👁 watched, 1.1 s after click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.1 s after click at 227,271">

4. 👁 watched, click at 227,484<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 227,484">

5. 👁 watched, 0.5 s after click at 227,484<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.5 s after click at 227,484">

6. 👁 watched, 0.9 s after click at 227,484<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.9 s after click at 227,484">

7. 👁 watched, 1.3 s after click at 227,484<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.3 s after click at 227,484">

8. after: click at 227,271<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,271">

9. 👁 watched, 0.3 s after click at 250,382<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.3 s after click at 250,382">

10. 👁 watched, 0.5 s after click at 250,382<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.5 s after click at 250,382">

11. 👁 watched, 0.7 s after click at 250,382<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.7 s after click at 250,382">

12. 👁 watched, 0.9 s after click at 250,382<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.9 s after click at 250,382">

13. 👁 watched, 1.1 s after click at 250,382<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 250,382">

14. 👁 watched, 1.3 s after click at 250,382<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.3 s after click at 250,382">

15. 👁 watched, click at 75,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 75,712">

16. after: click at 250,382<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 250,382">

17. after: click at 227,271<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 227,271">

18. after: click at 227,484<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 227,484">

19. 👁 watched, 0.3 s after click at 250,382<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.3 s after click at 250,382">

20. 👁 watched, 0.5 s after click at 250,382<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 0.5 s after click at 250,382">

21. 👁 watched, 0.7 s after click at 250,382<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.7 s after click at 250,382">

22. 👁 watched, 0.9 s after click at 250,382<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.9 s after click at 250,382">

23. 👁 watched, 1.1 s after click at 250,382<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.1 s after click at 250,382">

24. 👁 watched, 1.3 s after click at 250,382<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.3 s after click at 250,382">

25. 👁 watched, click at 840,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, click at 840,712">

26. after: click at 250,382<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 250,382">

27. after: click at 75,712<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 75,712">

28. after: wait 0.5 s<br>
   <img src="step-28.png" width="512" alt="step 28: after: wait 0.5 s">

29. after: wait 0.3 s<br>
   <img src="step-29.png" width="512" alt="step 29: after: wait 0.3 s">

30. after: wait 0.3 s<br>
   <img src="step-30.png" width="512" alt="step 30: after: wait 0.3 s">

31. after: wait 0.3 s<br>
   <img src="step-31.png" width="512" alt="step 31: after: wait 0.3 s">

32. after: wait 0.3 s<br>
   <img src="step-32.png" width="512" alt="step 32: after: wait 0.3 s">

33. 👁 watched, 0.3 s after click at 250,382<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 0.3 s after click at 250,382">

34. 👁 watched, 0.5 s after click at 250,382<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 0.5 s after click at 250,382">

35. 👁 watched, 0.7 s after click at 250,382<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 0.7 s after click at 250,382">

36. 👁 watched, 0.9 s after click at 250,382<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 0.9 s after click at 250,382">

37. 👁 watched, 1.1 s after click at 250,382<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 1.1 s after click at 250,382">

38. 👁 watched, 1.3 s after click at 250,382<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 1.3 s after click at 250,382">

39. 👁 watched, click at 250,382<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, click at 250,382">

40. 👁 watched, 0.3 s after click at 250,382<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 0.3 s after click at 250,382">

41. 👁 watched, 0.5 s after click at 250,382<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 0.5 s after click at 250,382">

42. 👁 watched, 0.7 s after click at 250,382<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 0.7 s after click at 250,382">

43. 👁 watched, 0.9 s after click at 250,382<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 0.9 s after click at 250,382">

44. 👁 watched, 1.1 s after click at 250,382<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 1.1 s after click at 250,382">

45. 👁 watched, 1.3 s after click at 250,382<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 1.3 s after click at 250,382">

46. 👁 watched, click at 840,712<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, click at 840,712">

47. 👁 watched, 0.3 s after click at 840,712<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 0.3 s after click at 840,712">

48. 👁 watched, 0.5 s after click at 840,712<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 0.5 s after click at 840,712">

49. 👁 watched, click at 75,712<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, click at 75,712">

50. after: click at 250,382<br>
   <img src="step-50.png" width="512" alt="step 50: after: click at 250,382">

51. 👁 watched, 0.4 s after click at 950,712<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 0.4 s after click at 950,712">

52. 👁 watched, 0.7 s after click at 950,712<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 0.7 s after click at 950,712">

53. 👁 watched, click at 250,382<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, click at 250,382">

54. 👁 watched, 0.3 s after click at 250,382<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 0.3 s after click at 250,382">

55. 👁 watched, 0.5 s after click at 250,382<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 0.5 s after click at 250,382">

56. 👁 watched, 0.7 s after click at 250,382<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 0.7 s after click at 250,382">

57. 👁 watched, 0.9 s after click at 250,382<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 0.9 s after click at 250,382">

58. 👁 watched, 1.1 s after click at 250,382<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 1.1 s after click at 250,382">

59. 👁 watched, 1.3 s after click at 250,382<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 1.3 s after click at 250,382">

60. 👁 watched, click at 250,382<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, click at 250,382">

61. 👁 watched, 0.3 s after click at 250,382<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 0.3 s after click at 250,382">

62. 👁 watched, 0.5 s after click at 250,382<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 0.5 s after click at 250,382">

63. 👁 watched, 0.7 s after click at 250,382<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, 0.7 s after click at 250,382">

64. 👁 watched, 0.9 s after click at 250,382<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, 0.9 s after click at 250,382">

65. 👁 watched, 1.1 s after click at 250,382<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 1.1 s after click at 250,382">

66. 👁 watched, 1.3 s after click at 250,382<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, 1.3 s after click at 250,382">

67. 👁 watched, click at 950,712<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, click at 950,712">

68. 👁 watched, 0.3 s after click at 950,712<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, 0.3 s after click at 950,712">

69. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, 0.6 s after click at 950,712">

70. 👁 watched, 0.8 s after click at 950,712<br>
   <img src="step-70.png" width="512" alt="step 70: 👁 watched, 0.8 s after click at 950,712">

71. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-71.png" width="512" alt="step 71: 👁 watched, 1.1 s after click at 950,712">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="moving a feed's time: the final screen">
