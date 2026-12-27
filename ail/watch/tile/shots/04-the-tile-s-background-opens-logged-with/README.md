# WatchTile · the tile's background opens logged with undo at once

✅ **Holds.** With a sleep just started from the Tile, tapping its background opened Logged "Asleep at 12:43 AM" with Undo. Tapping Undo there was accepted and showed "Undone"; then Main came back with "Start sleep", the title "Pee 5m ago" and no sleep running. The harness clock was slowed during the Logged and Undone steps, because Logged closes itself after a few seconds, and was set back to real time to reach Main.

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

- a sleep started from the Tile at 12:43 AM, then taken back with Undo on Logged
- earlier tries: sleeps started from the Tile at 12:41, 12:42 and 12:43 AM, each ended with Woke up
- a food feed and a pee at 12:39 AM, already logged before this scenario

**Steps** (73)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,480<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,480">

3. 👁 watched, 0.6 s after click at 227,465<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after click at 227,465">

4. 👁 watched, 1.1 s after click at 227,465<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 227,465">

5. 👁 watched, 1.6 s after click at 227,465<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.6 s after click at 227,465">

6. 👁 watched, 2.1 s after click at 227,465<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.1 s after click at 227,465">

7. 👁 watched, 2.6 s after click at 227,465<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.6 s after click at 227,465">

8. 👁 watched, wait 10 s<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, wait 10 s">

9. after: click at 227,465<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,465">

10. after: click at 227,465<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 227,465">

11. 👁 watched, 0.6 s after click at 227,197<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 227,197">

12. 👁 watched, 1.1 s after click at 227,197<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 227,197">

13. 👁 watched, 1.6 s after click at 227,197<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.6 s after click at 227,197">

14. after: click at 227,197<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 227,197">

15. after: click at 364,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 364,712">

16. after: click at 227,465<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 227,465">

17. after: wait 10 s<br>
   <img src="step-17.png" width="512" alt="step 17: after: wait 10 s">

18. after: click at 227,465<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 227,465">

19. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.6 s after click at 227,508">

20. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 227,508">

21. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.6 s after click at 227,508">

22. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 2.1 s after click at 227,508">

23. 👁 watched, 2.6 s after click at 227,508<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 2.6 s after click at 227,508">

24. 👁 watched, wait 10 s<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, wait 10 s">

25. after: click at 227,508<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 227,508">

26. after: click at 227,465<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 227,465">

27. 👁 watched, 0.6 s after click at 227,197<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.6 s after click at 227,197">

28. 👁 watched, 1.1 s after click at 227,197<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.1 s after click at 227,197">

29. after: click at 227,197<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 227,197">

30. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 0.6 s after click at 227,508">

31. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.1 s after click at 227,508">

32. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.6 s after click at 227,508">

33. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 2.1 s after click at 227,508">

34. 👁 watched, 2.6 s after click at 227,508<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 2.6 s after click at 227,508">

35. 👁 watched, 3.1 s after click at 227,508<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 3.1 s after click at 227,508">

36. after: click at 227,508<br>
   <img src="step-36.png" width="512" alt="step 36: after: click at 227,508">

37. after: click at 840,712<br>
   <img src="step-37.png" width="512" alt="step 37: after: click at 840,712">

38. after: click at 227,480<br>
   <img src="step-38.png" width="512" alt="step 38: after: click at 227,480">

39. after: wait 1 s<br>
   <img src="step-39.png" width="512" alt="step 39: after: wait 1 s">

40. after: wait 1 s<br>
   <img src="step-40.png" width="512" alt="step 40: after: wait 1 s">

41. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 0.6 s after click at 227,508">

42. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 1.1 s after click at 227,508">

43. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 1.6 s after click at 227,508">

44. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 2.1 s after click at 227,508">

45. 👁 watched, 2.6 s after click at 227,508<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 2.6 s after click at 227,508">

46. 👁 watched, 3.1 s after click at 227,508<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 3.1 s after click at 227,508">

47. 👁 watched, 3.6 s after click at 227,508<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 3.6 s after click at 227,508">

48. 👁 watched, 4.1 s after click at 227,508<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 4.1 s after click at 227,508">

49. 👁 watched, 4.6 s after click at 227,508<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 4.6 s after click at 227,508">

50. 👁 watched, wait 5 s<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, wait 5 s">

51. 👁 watched, 1.1 s after wait 5 s<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 1.1 s after wait 5 s">

52. 👁 watched, 2.1 s after wait 5 s<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 2.1 s after wait 5 s">

53. 👁 watched, 3.1 s after wait 5 s<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 3.1 s after wait 5 s">

54. 👁 watched, 4.1 s after wait 5 s<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 4.1 s after wait 5 s">

55. 👁 watched, click at 840,712<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, click at 840,712">

56. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 0.6 s after click at 840,712">

57. 👁 watched, 1 s after click at 840,712<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 1 s after click at 840,712">

58. 👁 watched, 1.5 s after click at 840,712<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 1.5 s after click at 840,712">

59. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 2.1 s after click at 840,712">

60. 👁 watched, 2.6 s after click at 840,712<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 2.6 s after click at 840,712">

61. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 3.1 s after click at 840,712">

62. 👁 watched, 3.6 s after click at 840,712<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 3.6 s after click at 840,712">

63. 👁 watched, 4 s after click at 840,712<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, 4 s after click at 840,712">

64. 👁 watched, 4.5 s after click at 840,712<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, 4.5 s after click at 840,712">

65. 👁 watched, click at 840,712<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, click at 840,712">

66. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, 0.6 s after click at 840,712">

67. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, 1.1 s after click at 840,712">

68. 👁 watched, 1.6 s after click at 840,712<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, 1.6 s after click at 840,712">

69. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, 2.1 s after click at 840,712">

70. 👁 watched, 2.6 s after click at 840,712<br>
   <img src="step-70.png" width="512" alt="step 70: 👁 watched, 2.6 s after click at 840,712">

71. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-71.png" width="512" alt="step 71: 👁 watched, 3.1 s after click at 840,712">

72. 👁 watched, 3.6 s after click at 840,712<br>
   <img src="step-72.png" width="512" alt="step 72: 👁 watched, 3.6 s after click at 840,712">

73. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-73.png" width="512" alt="step 73: 👁 watched, 4.1 s after click at 840,712">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="the tile's background opens logged with undo at once: the final screen">
