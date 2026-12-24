# WatchFeed · the feed type screen

✅ **Holds.** Tapping the Feed row on Main at 7:52 opened Feed type, reading "Feed · 7:52 AM" over Breast, Bottle, Food and Just the time. On appearing, all four were dimmed and listed as "button, disabled"; a tap on Breast then was ignored and Feed type stayed. With the clock slowed to 0.3 s a step, they became enabled on a following step, consistent with the half-second block.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the feed type screen
Given the watch's Main
When the parent taps the Feed row
Then Feed type reads "Feed · " and the time of the tap, over Breast, Bottle, Food and Just the time
And for half a second none of them can be tapped
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (60)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 912,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 912,712">

3. after: click at 840,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 840,712">

4. 👁 watched, 0.3 s after click at 227,271<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.3 s after click at 227,271">

5. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 227,271">

6. 👁 watched, 0.8 s after click at 227,271<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.8 s after click at 227,271">

7. 👁 watched, 1.1 s after click at 227,271<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 227,271">

8. after: click at 227,271<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,271">

9. 👁 watched, 0.3 s after click at 227,264<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.3 s after click at 227,264">

10. 👁 watched, 0.6 s after click at 227,264<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 227,264">

11. 👁 watched, 0.8 s after click at 227,264<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.8 s after click at 227,264">

12. 👁 watched, 1.1 s after click at 227,264<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 227,264">

13. 👁 watched, 1.3 s after click at 227,264<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.3 s after click at 227,264">

14. 👁 watched, 1.6 s after click at 227,264<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.6 s after click at 227,264">

15. 👁 watched, 1.8 s after click at 227,264<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.8 s after click at 227,264">

16. 👁 watched, 2.1 s after click at 227,264<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.1 s after click at 227,264">

17. 👁 watched, 2.3 s after click at 227,264<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.3 s after click at 227,264">

18. 👁 watched, click at 75,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 75,712">

19. 👁 watched, 0.6 s after click at 75,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.6 s after click at 75,712">

20. 👁 watched, 1.1 s after click at 75,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 75,712">

21. 👁 watched, 1.6 s after click at 75,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.6 s after click at 75,712">

22. 👁 watched, 2.1 s after click at 75,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 2.1 s after click at 75,712">

23. 👁 watched, 2.6 s after click at 75,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 2.6 s after click at 75,712">

24. 👁 watched, double-click at 227,264<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, double-click at 227,264">

25. 👁 watched, 0.5 s after double-click at 227,264<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 0.5 s after double-click at 227,264">

26. 👁 watched, 0.9 s after double-click at 227,264<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 0.9 s after double-click at 227,264">

27. 👁 watched, 1.3 s after double-click at 227,264<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.3 s after double-click at 227,264">

28. 👁 watched, 1.7 s after double-click at 227,264<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.7 s after double-click at 227,264">

29. 👁 watched, 2.1 s after double-click at 227,264<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 2.1 s after double-click at 227,264">

30. 👁 watched, 2.5 s after double-click at 227,264<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 2.5 s after double-click at 227,264">

31. 👁 watched, 2.9 s after double-click at 227,264<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 2.9 s after double-click at 227,264">

32. 👁 watched, 3.3 s after double-click at 227,264<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 3.3 s after double-click at 227,264">

33. 👁 watched, 3.7 s after double-click at 227,264<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 3.7 s after double-click at 227,264">

34. 👁 watched, click at 840,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, click at 840,712">

35. after: click at 227,264<br>
   <img src="step-35.png" width="512" alt="step 35: after: click at 227,264">

36. 👁 watched, 0.6 s after click at 75,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 0.6 s after click at 75,712">

37. 👁 watched, 1.1 s after click at 75,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 1.1 s after click at 75,712">

38. 👁 watched, 1.6 s after click at 75,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 1.6 s after click at 75,712">

39. 👁 watched, 2.1 s after click at 75,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 2.1 s after click at 75,712">

40. 👁 watched, 2.6 s after click at 75,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 2.6 s after click at 75,712">

41. 👁 watched, click at 75,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, click at 75,712">

42. 👁 watched, 0.6 s after click at 75,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 0.6 s after click at 75,712">

43. 👁 watched, 1.1 s after click at 75,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 1.1 s after click at 75,712">

44. 👁 watched, 1.6 s after click at 75,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 1.6 s after click at 75,712">

45. 👁 watched, click at 227,264<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, click at 227,264">

46. 👁 watched, 0.4 s after click at 227,264<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 0.4 s after click at 227,264">

47. 👁 watched, 0.7 s after click at 227,264<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 0.7 s after click at 227,264">

48. 👁 watched, 1 s after click at 227,264<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 1 s after click at 227,264">

49. 👁 watched, 1.3 s after click at 227,264<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 1.3 s after click at 227,264">

50. 👁 watched, 1.6 s after click at 227,264<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 1.6 s after click at 227,264">

51. 👁 watched, 1.9 s after click at 227,264<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 1.9 s after click at 227,264">

52. 👁 watched, 2.2 s after click at 227,264<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 2.2 s after click at 227,264">

53. 👁 watched, 2.5 s after click at 227,264<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 2.5 s after click at 227,264">

54. 👁 watched, 2.8 s after click at 227,264<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 2.8 s after click at 227,264">

55. 👁 watched, click at 227,264<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, click at 227,264">

56. 👁 watched, 0.4 s after click at 227,264<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 0.4 s after click at 227,264">

57. 👁 watched, 0.7 s after click at 227,264<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 0.7 s after click at 227,264">

58. 👁 watched, 1 s after click at 227,264<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 1 s after click at 227,264">

59. 👁 watched, 1.3 s after click at 227,264<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 1.3 s after click at 227,264">

60. 👁 watched, 1.6 s after click at 227,264<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 1.6 s after click at 227,264">

**The screen it ended on**, after: click at 75,712

<img src="final.png" width="512" alt="the feed type screen: the final screen">
