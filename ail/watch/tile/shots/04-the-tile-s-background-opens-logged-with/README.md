# WatchTile · the tile's background opens logged with undo at once

✅ **Holds.** With a sleep just started from the Tile (title "Asleep 6:46 AM · Undo"), tapping the Tile's background opened Logged reading "Asleep at 6:46 AM" with Undo. Tapping Undo there showed "Undone", and then Main, which now reads "No feeds yet", "No diapers yet" and "Start sleep" with no sleep running.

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

- a fresh watch (New watch) with nothing logged
- a sleep started from the Tile at 6:46 AM, then taken back with Undo on Logged
- the harness clock slowed to 0.85 s a step while tapping the background and Undo, then returned to real time

**Steps** (76)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 364,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 364,712">

4. after: click at 227,465<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,465">

5. 👁 watched, 0.6 s after click at 227,150<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 227,150">

6. 👁 watched, 1.1 s after click at 227,150<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 227,150">

7. 👁 watched, 1.6 s after click at 227,150<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.6 s after click at 227,150">

8. after: click at 227,150<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,150">

9. 👁 watched, 0.5 s after click at 227,508<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.5 s after click at 227,508">

10. 👁 watched, 0.9 s after click at 227,508<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.9 s after click at 227,508">

11. 👁 watched, 1.3 s after click at 227,508<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.3 s after click at 227,508">

12. 👁 watched, 1.7 s after click at 227,508<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.7 s after click at 227,508">

13. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after click at 227,508">

14. 👁 watched, 2.5 s after click at 227,508<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.5 s after click at 227,508">

15. 👁 watched, 2.9 s after click at 227,508<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.9 s after click at 227,508">

16. 👁 watched, 3.3 s after click at 227,508<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 3.3 s after click at 227,508">

17. 👁 watched, 3.7 s after click at 227,508<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 3.7 s after click at 227,508">

18. 👁 watched, 4.1 s after click at 227,508<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 4.1 s after click at 227,508">

19. after: click at 227,508<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 227,508">

20. after: click at 572,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 572,712">

21. after: click at 364,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 364,712">

22. after: click at 227,465<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 227,465">

23. after: click at 227,150<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 227,150">

24. 👁 watched, 0.5 s after click at 227,508<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.5 s after click at 227,508">

25. 👁 watched, 0.9 s after click at 227,508<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 0.9 s after click at 227,508">

26. 👁 watched, 1.3 s after click at 227,508<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.3 s after click at 227,508">

27. 👁 watched, 1.7 s after click at 227,508<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.7 s after click at 227,508">

28. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 2.1 s after click at 227,508">

29. 👁 watched, 2.5 s after click at 227,508<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 2.5 s after click at 227,508">

30. 👁 watched, 2.9 s after click at 227,508<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 2.9 s after click at 227,508">

31. 👁 watched, 3.3 s after click at 227,508<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 3.3 s after click at 227,508">

32. 👁 watched, 3.7 s after click at 227,508<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 3.7 s after click at 227,508">

33. 👁 watched, 4.1 s after click at 227,508<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 4.1 s after click at 227,508">

34. after: click at 227,508<br>
   <img src="step-34.png" width="512" alt="step 34: after: click at 227,508">

35. after: click at 840,712<br>
   <img src="step-35.png" width="512" alt="step 35: after: click at 840,712">

36. after: click at 572,712<br>
   <img src="step-36.png" width="512" alt="step 36: after: click at 572,712">

37. after: click at 840,712<br>
   <img src="step-37.png" width="512" alt="step 37: after: click at 840,712">

38. after: wait 0.5 s<br>
   <img src="step-38.png" width="512" alt="step 38: after: wait 0.5 s">

39. after: wait 0.5 s<br>
   <img src="step-39.png" width="512" alt="step 39: after: wait 0.5 s">

40. after: click at 572,712<br>
   <img src="step-40.png" width="512" alt="step 40: after: click at 572,712">

41. after: click at 364,712<br>
   <img src="step-41.png" width="512" alt="step 41: after: click at 364,712">

42. after: click at 840,712<br>
   <img src="step-42.png" width="512" alt="step 42: after: click at 840,712">

43. after: wait 0.1 s<br>
   <img src="step-43.png" width="512" alt="step 43: after: wait 0.1 s">

44. after: wait 0.1 s<br>
   <img src="step-44.png" width="512" alt="step 44: after: wait 0.1 s">

45. 👁 watched, 0.5 s after click at 227,508<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 0.5 s after click at 227,508">

46. 👁 watched, 0.9 s after click at 227,508<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 0.9 s after click at 227,508">

47. 👁 watched, 1.3 s after click at 227,508<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 1.3 s after click at 227,508">

48. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 1.6 s after click at 227,508">

49. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 2.1 s after click at 227,508">

50. 👁 watched, 2.4 s after click at 227,508<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 2.4 s after click at 227,508">

51. 👁 watched, 2.9 s after click at 227,508<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 2.9 s after click at 227,508">

52. 👁 watched, 3.2 s after click at 227,508<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 3.2 s after click at 227,508">

53. 👁 watched, 3.7 s after click at 227,508<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 3.7 s after click at 227,508">

54. 👁 watched, wait 1 s<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, wait 1 s">

55. 👁 watched, 0.6 s after wait 1 s<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 0.6 s after wait 1 s">

56. 👁 watched, 1.1 s after wait 1 s<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 1.1 s after wait 1 s">

57. 👁 watched, 1.6 s after wait 1 s<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 1.6 s after wait 1 s">

58. 👁 watched, 2.1 s after wait 1 s<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 2.1 s after wait 1 s">

59. 👁 watched, 2.5 s after wait 1 s<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 2.5 s after wait 1 s">

60. 👁 watched, click at 840,712<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, click at 840,712">

61. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 0.6 s after click at 840,712">

62. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 1.1 s after click at 840,712">

63. 👁 watched, 1.6 s after click at 840,712<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, 1.6 s after click at 840,712">

64. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, 2.1 s after click at 840,712">

65. 👁 watched, 2.6 s after click at 840,712<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 2.6 s after click at 840,712">

66. 👁 watched, 3 s after click at 840,712<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, 3 s after click at 840,712">

67. 👁 watched, 3.5 s after click at 840,712<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, 3.5 s after click at 840,712">

68. 👁 watched, click at 840,712<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, click at 840,712">

69. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, 0.6 s after click at 840,712">

70. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-70.png" width="512" alt="step 70: 👁 watched, 1.1 s after click at 840,712">

71. 👁 watched, 1.6 s after click at 840,712<br>
   <img src="step-71.png" width="512" alt="step 71: 👁 watched, 1.6 s after click at 840,712">

72. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-72.png" width="512" alt="step 72: 👁 watched, 2.1 s after click at 840,712">

73. 👁 watched, 2.6 s after click at 840,712<br>
   <img src="step-73.png" width="512" alt="step 73: 👁 watched, 2.6 s after click at 840,712">

74. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-74.png" width="512" alt="step 74: 👁 watched, 3.1 s after click at 840,712">

75. 👁 watched, 3.6 s after click at 840,712<br>
   <img src="step-75.png" width="512" alt="step 75: 👁 watched, 3.6 s after click at 840,712">

76. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-76.png" width="512" alt="step 76: 👁 watched, 4.1 s after click at 840,712">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="the tile's background opens logged with undo at once: the final screen">
