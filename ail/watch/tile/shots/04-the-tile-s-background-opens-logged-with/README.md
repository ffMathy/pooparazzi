# WatchTile · the tile's background opens logged with undo at once

✅ **Holds.** With the Tile's title reading "Asleep · Undo", tapping its background opened Logged "Asleep at 12:25 AM" with Undo, which took a tap straight away. The app then showed "Undone", and now shows Main with "Start sleep" and no sleep running ("No feeds yet", "No diapers yet").

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the tile's background opens logged with undo at once
Given a sleep just started from the Tile
When the parent taps the Tile's background
Then the app opens on Logged "Asleep at" the sleep's start, where Undo can be tapped at once
And a tap on Undo there takes the sleep back: "Undone", then Main with "Start sleep" and nothing running
```

**Test data**

- a sleep started from the Tile at 12:25 AM on a watch with nothing else logged, then taken back with Undo
- the simulator's clock was held in steps from just after Start sleep until "Undone" had shown, then set back to real time

**Steps** (67)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 571,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 571,712">

3. after: click at 364,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 364,712">

4. after: click at 227,464<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,464">

5. after: click at 227,160<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,160">

6. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.6 s after click at 227,508">

7. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 227,508">

8. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.6 s after click at 227,508">

9. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 227,508">

10. 👁 watched, 2.6 s after click at 227,508<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.6 s after click at 227,508">

11. 👁 watched, 3.1 s after click at 227,508<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 3.1 s after click at 227,508">

12. 👁 watched, 3.6 s after click at 227,508<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 3.6 s after click at 227,508">

13. 👁 watched, 4.1 s after click at 227,508<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 4.1 s after click at 227,508">

14. 👁 watched, 4.6 s after click at 227,508<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 4.6 s after click at 227,508">

15. 👁 watched, 5.1 s after click at 227,508<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 5.1 s after click at 227,508">

16. after: click at 227,508<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 227,508">

17. after: click at 841,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 841,712">

18. after: click at 571,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 571,712">

19. after: click at 841,712<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 841,712">

20. after: wait 1 s<br>
   <img src="step-20.png" width="512" alt="step 20: after: wait 1 s">

21. after: wait 1 s<br>
   <img src="step-21.png" width="512" alt="step 21: after: wait 1 s">

22. 👁 watched, 0.6 s after click at 227,464<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.6 s after click at 227,464">

23. 👁 watched, 1.1 s after click at 227,464<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.1 s after click at 227,464">

24. 👁 watched, 1.6 s after click at 227,464<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.6 s after click at 227,464">

25. 👁 watched, click at 227,464<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, click at 227,464">

26. 👁 watched, 0.6 s after click at 227,464<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 0.6 s after click at 227,464">

27. 👁 watched, 1.1 s after click at 227,464<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.1 s after click at 227,464">

28. 👁 watched, 1.6 s after click at 227,464<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.6 s after click at 227,464">

29. 👁 watched, 2.1 s after click at 227,464<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 2.1 s after click at 227,464">

30. 👁 watched, 2.6 s after click at 227,464<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 2.6 s after click at 227,464">

31. 👁 watched, click at 571,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, click at 571,712">

32. after: click at 227,464<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 227,464">

33. after: click at 364,712<br>
   <img src="step-33.png" width="512" alt="step 33: after: click at 364,712">

34. after: click at 227,464<br>
   <img src="step-34.png" width="512" alt="step 34: after: click at 227,464">

35. after: click at 227,160<br>
   <img src="step-35.png" width="512" alt="step 35: after: click at 227,160">

36. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 0.6 s after click at 227,508">

37. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 1.1 s after click at 227,508">

38. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 1.6 s after click at 227,508">

39. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 2.1 s after click at 227,508">

40. 👁 watched, 2.6 s after click at 227,508<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 2.6 s after click at 227,508">

41. 👁 watched, 3.1 s after click at 227,508<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 3.1 s after click at 227,508">

42. 👁 watched, 3.6 s after click at 227,508<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 3.6 s after click at 227,508">

43. 👁 watched, 4.1 s after click at 227,508<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 4.1 s after click at 227,508">

44. 👁 watched, 4.6 s after click at 227,508<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 4.6 s after click at 227,508">

45. 👁 watched, 5.1 s after click at 227,508<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 5.1 s after click at 227,508">

46. after: click at 227,508<br>
   <img src="step-46.png" width="512" alt="step 46: after: click at 227,508">

47. after: click at 364,712<br>
   <img src="step-47.png" width="512" alt="step 47: after: click at 364,712">

48. after: click at 227,464<br>
   <img src="step-48.png" width="512" alt="step 48: after: click at 227,464">

49. after: click at 841,712<br>
   <img src="step-49.png" width="512" alt="step 49: after: click at 841,712">

50. after: wait 1 s<br>
   <img src="step-50.png" width="512" alt="step 50: after: wait 1 s">

51. after: wait 1 s<br>
   <img src="step-51.png" width="512" alt="step 51: after: wait 1 s">

52. 👁 watched, 0.6 s after click at 841,712<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 0.6 s after click at 841,712">

53. 👁 watched, 1.1 s after click at 841,712<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 1.1 s after click at 841,712">

54. 👁 watched, 1.6 s after click at 841,712<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 1.6 s after click at 841,712">

55. 👁 watched, 2.1 s after click at 841,712<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 2.1 s after click at 841,712">

56. 👁 watched, 2.6 s after click at 841,712<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 2.6 s after click at 841,712">

57. 👁 watched, 3.1 s after click at 841,712<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 3.1 s after click at 841,712">

58. 👁 watched, 3.6 s after click at 841,712<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 3.6 s after click at 841,712">

59. 👁 watched, click at 841,712<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, click at 841,712">

60. 👁 watched, 0.6 s after click at 841,712<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 0.6 s after click at 841,712">

61. 👁 watched, 1.1 s after click at 841,712<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 1.1 s after click at 841,712">

62. 👁 watched, 1.6 s after click at 841,712<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 1.6 s after click at 841,712">

63. 👁 watched, 2.1 s after click at 841,712<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, 2.1 s after click at 841,712">

64. 👁 watched, 2.6 s after click at 841,712<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, 2.6 s after click at 841,712">

65. 👁 watched, 3.1 s after click at 841,712<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 3.1 s after click at 841,712">

66. 👁 watched, 3.6 s after click at 841,712<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, 3.6 s after click at 841,712">

67. 👁 watched, 4.1 s after click at 841,712<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, 4.1 s after click at 841,712">

**The screen it ended on**, after: click at 841,712

<img src="final.png" width="512" alt="the tile's background opens logged with undo at once: the final screen">
