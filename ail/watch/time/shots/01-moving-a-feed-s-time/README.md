# WatchTime · moving a feed's time

✅ **Holds.** After tapping the time on Logged ("Food at 5:57 AM"), Time reads "Feed" over "5:57 AM", with −5m, +5m and Done. The screen reader lists "5 minutes later" as "button, disabled", and tapping +5m left the time at 5:57 AM, which is the current time. With the clock at 0.3 s a step, a double tap on Logged's time put its second tap on −5m within Time's first half second, and it was ignored: the time stayed 5:57 AM. After the half second −5m is enabled, and it moved the time to 5:52 in earlier steps.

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

- a food feed logged just now on the watch, at 5:57 AM
- the simulator's clock held at 0.3 s a step, to tap within Time's first half second

**Steps** (61)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 0.6 s after click at 227,271">

3. 👁 watched, 1.1 s after click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.1 s after click at 227,271">

4. 👁 watched, click at 227,483<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 227,483">

5. 👁 watched, 0.5 s after click at 227,483<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.5 s after click at 227,483">

6. 👁 watched, 0.9 s after click at 227,483<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.9 s after click at 227,483">

7. 👁 watched, 1.3 s after click at 227,483<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.3 s after click at 227,483">

8. after: click at 227,271<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,271">

9. 👁 watched, 0.3 s after click at 227,382<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.3 s after click at 227,382">

10. 👁 watched, 0.5 s after click at 227,382<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.5 s after click at 227,382">

11. 👁 watched, 0.7 s after click at 227,382<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.7 s after click at 227,382">

12. 👁 watched, 0.9 s after click at 227,382<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.9 s after click at 227,382">

13. 👁 watched, 1.1 s after click at 227,382<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 227,382">

14. 👁 watched, 1.3 s after click at 227,382<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.3 s after click at 227,382">

15. 👁 watched, click at 75,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 75,712">

16. after: click at 227,382<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 227,382">

17. after: click at 841,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 841,712">

18. after: click at 227,271<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 227,271">

19. after: click at 227,483<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 227,483">

20. after: click at 950,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 950,712">

21. 👁 watched, 0.3 s after click at 250,382<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.3 s after click at 250,382">

22. 👁 watched, 0.5 s after click at 250,382<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.5 s after click at 250,382">

23. 👁 watched, 0.7 s after click at 250,382<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 0.7 s after click at 250,382">

24. 👁 watched, 0.9 s after click at 250,382<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.9 s after click at 250,382">

25. 👁 watched, 1.1 s after click at 250,382<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 250,382">

26. 👁 watched, 1.2 s after click at 250,382<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.2 s after click at 250,382">

27. 👁 watched, click at 155,324<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, click at 155,324">

28. 👁 watched, 0.2 s after click at 155,324<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 0.2 s after click at 155,324">

29. 👁 watched, 0.5 s after click at 155,324<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 0.5 s after click at 155,324">

30. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 0.6 s after click at 155,324">

31. 👁 watched, 0.8 s after click at 155,324<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 0.8 s after click at 155,324">

32. 👁 watched, 1 s after click at 155,324<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1 s after click at 155,324">

33. 👁 watched, 1.3 s after click at 155,324<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.3 s after click at 155,324">

34. 👁 watched, 1.4 s after click at 155,324<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.4 s after click at 155,324">

35. after: click at 250,382<br>
   <img src="step-35.png" width="512" alt="step 35: after: click at 250,382">

36. after: wait 1 s<br>
   <img src="step-36.png" width="512" alt="step 36: after: wait 1 s">

37. after: click at 950,712<br>
   <img src="step-37.png" width="512" alt="step 37: after: click at 950,712">

38. 👁 watched, 0.3 s after double-click at 160,350<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 0.3 s after double-click at 160,350">

39. 👁 watched, 0.5 s after double-click at 160,350<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 0.5 s after double-click at 160,350">

40. 👁 watched, 0.7 s after double-click at 160,350<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 0.7 s after double-click at 160,350">

41. 👁 watched, 0.9 s after double-click at 160,350<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 0.9 s after double-click at 160,350">

42. 👁 watched, 1.1 s after double-click at 160,350<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 1.1 s after double-click at 160,350">

43. 👁 watched, 1.3 s after double-click at 160,350<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 1.3 s after double-click at 160,350">

44. 👁 watched, 1.5 s after double-click at 160,350<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 1.5 s after double-click at 160,350">

45. after: double-click at 160,350<br>
   <img src="step-45.png" width="512" alt="step 45: after: double-click at 160,350">

46. after: click at 841,712<br>
   <img src="step-46.png" width="512" alt="step 46: after: click at 841,712">

47. after: click at 75,712<br>
   <img src="step-47.png" width="512" alt="step 47: after: click at 75,712">

48. after: click at 950,712<br>
   <img src="step-48.png" width="512" alt="step 48: after: click at 950,712">

49. after: click at 950,712<br>
   <img src="step-49.png" width="512" alt="step 49: after: click at 950,712">

50. 👁 watched, 0.3 s after double-click at 160,350<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 0.3 s after double-click at 160,350">

51. 👁 watched, 0.5 s after double-click at 160,350<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 0.5 s after double-click at 160,350">

52. 👁 watched, 0.7 s after double-click at 160,350<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 0.7 s after double-click at 160,350">

53. 👁 watched, 0.8 s after double-click at 160,350<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 0.8 s after double-click at 160,350">

54. 👁 watched, 1 s after double-click at 160,350<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 1 s after double-click at 160,350">

55. 👁 watched, 1.2 s after double-click at 160,350<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 1.2 s after double-click at 160,350">

56. 👁 watched, click at 299,324<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, click at 299,324">

57. 👁 watched, 0.3 s after click at 299,324<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 0.3 s after click at 299,324">

58. 👁 watched, 0.6 s after click at 299,324<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 0.6 s after click at 299,324">

59. 👁 watched, 0.9 s after click at 299,324<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 0.9 s after click at 299,324">

60. 👁 watched, 1.3 s after click at 299,324<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 1.3 s after click at 299,324">

61. 👁 watched, 1.5 s after click at 299,324<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 1.5 s after click at 299,324">

**The screen it ended on**, after: double-click at 160,350

<img src="final.png" width="512" alt="moving a feed's time: the final screen">
