# WatchTile · the tile's background opens logged with undo at once

✅ **Holds.** With a sleep just started from the Tile (title "Asleep 4:58 AM · Undo"), tapping the Tile's background opened Logged "Asleep at 4:58 AM" with Undo. Tapping Undo there showed "Undone", then Main with "Pee 4m ago", the Feed and Diaper rows and "Start sleep", with no sleep running. The preview's clock was held at 0.85 s a step so that Undo could be tapped while Logged was showing.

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

- a sleep started from the Tile at 4:58 AM, taken back with Undo on Logged
- earlier sleeps started from the Tile at 4:55 to 4:57 AM while setting up, each ended within the minute ("Sleep cancelled")
- a food feed at 4:53 AM and a pee at 4:54 AM, already logged before this scenario

**Steps** (78)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,480<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,480">

3. after: wait 11 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 11 s">

4. after: click at 227,464<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,464">

5. after: click at 227,196<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,196">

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

17. after: click at 840,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 840,712">

18. after: click at 950,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 950,712">

19. after: click at 950,712<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 950,712">

20. 👁 watched, 0.6 s after click at 364,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 0.6 s after click at 364,712">

21. 👁 watched, 1.1 s after click at 364,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.1 s after click at 364,712">

22. 👁 watched, 1.6 s after click at 364,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.6 s after click at 364,712">

23. 👁 watched, click at 227,480<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 227,480">

24. 👁 watched, 0.6 s after click at 227,480<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.6 s after click at 227,480">

25. 👁 watched, 1.1 s after click at 227,480<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 227,480">

26. 👁 watched, click at 227,464<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 227,464">

27. 👁 watched, 0.3 s after click at 227,464<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.3 s after click at 227,464">

28. 👁 watched, 0.6 s after click at 227,464<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 0.6 s after click at 227,464">

29. 👁 watched, 0.8 s after click at 227,464<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 0.8 s after click at 227,464">

30. 👁 watched, click at 840,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, click at 840,712">

31. after: click at 364,712<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 364,712">

32. after: click at 840,712<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 840,712">

33. after: click at 227,464<br>
   <img src="step-33.png" width="512" alt="step 33: after: click at 227,464">

34. after: click at 227,196<br>
   <img src="step-34.png" width="512" alt="step 34: after: click at 227,196">

35. 👁 watched, 0.5 s after click at 227,508<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 0.5 s after click at 227,508">

36. 👁 watched, 0.9 s after click at 227,508<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 0.9 s after click at 227,508">

37. 👁 watched, 1.3 s after click at 227,508<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 1.3 s after click at 227,508">

38. 👁 watched, 1.7 s after click at 227,508<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 1.7 s after click at 227,508">

39. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 2.1 s after click at 227,508">

40. 👁 watched, 2.5 s after click at 227,508<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 2.5 s after click at 227,508">

41. 👁 watched, 2.9 s after click at 227,508<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 2.9 s after click at 227,508">

42. 👁 watched, 3.3 s after click at 227,508<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 3.3 s after click at 227,508">

43. 👁 watched, 3.7 s after click at 227,508<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 3.7 s after click at 227,508">

44. 👁 watched, 4.1 s after click at 227,508<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 4.1 s after click at 227,508">

45. after: click at 227,508<br>
   <img src="step-45.png" width="512" alt="step 45: after: click at 227,508">

46. after: click at 364,712<br>
   <img src="step-46.png" width="512" alt="step 46: after: click at 364,712">

47. after: click at 227,464<br>
   <img src="step-47.png" width="512" alt="step 47: after: click at 227,464">

48. after: click at 840,712<br>
   <img src="step-48.png" width="512" alt="step 48: after: click at 840,712">

49. after: wait 0.3 s<br>
   <img src="step-49.png" width="512" alt="step 49: after: wait 0.3 s">

50. 👁 watched, 0.4 s after click at 227,196<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 0.4 s after click at 227,196">

51. 👁 watched, 0.7 s after click at 227,196<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 0.7 s after click at 227,196">

52. 👁 watched, 1 s after click at 227,196<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 1 s after click at 227,196">

53. 👁 watched, 1.3 s after click at 227,196<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 1.3 s after click at 227,196">

54. 👁 watched, click at 227,508<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, click at 227,508">

55. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 0.6 s after click at 227,508">

56. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 1.1 s after click at 227,508">

57. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 1.6 s after click at 227,508">

58. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 2.1 s after click at 227,508">

59. 👁 watched, 2.6 s after click at 227,508<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 2.6 s after click at 227,508">

60. 👁 watched, 3.1 s after click at 227,508<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 3.1 s after click at 227,508">

61. 👁 watched, 3.6 s after click at 227,508<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 3.6 s after click at 227,508">

62. 👁 watched, 4.1 s after click at 227,508<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 4.1 s after click at 227,508">

63. 👁 watched, 4.6 s after click at 227,508<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, 4.6 s after click at 227,508">

64. 👁 watched, wait 3 s<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, wait 3 s">

65. 👁 watched, 0.5 s after wait 3 s<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 0.5 s after wait 3 s">

66. 👁 watched, 1.1 s after wait 3 s<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, 1.1 s after wait 3 s">

67. 👁 watched, 1.6 s after wait 3 s<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, 1.6 s after wait 3 s">

68. 👁 watched, 2.1 s after wait 3 s<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, 2.1 s after wait 3 s">

69. 👁 watched, 2.6 s after wait 3 s<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, 2.6 s after wait 3 s">

70. 👁 watched, 3.1 s after wait 3 s<br>
   <img src="step-70.png" width="512" alt="step 70: 👁 watched, 3.1 s after wait 3 s">

71. 👁 watched, 3.6 s after wait 3 s<br>
   <img src="step-71.png" width="512" alt="step 71: 👁 watched, 3.6 s after wait 3 s">

72. 👁 watched, click at 950,712<br>
   <img src="step-72.png" width="512" alt="step 72: 👁 watched, click at 950,712">

73. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-73.png" width="512" alt="step 73: 👁 watched, 0.6 s after click at 950,712">

74. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-74.png" width="512" alt="step 74: 👁 watched, 1.1 s after click at 950,712">

75. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-75.png" width="512" alt="step 75: 👁 watched, 1.6 s after click at 950,712">

76. 👁 watched, 2.1 s after click at 950,712<br>
   <img src="step-76.png" width="512" alt="step 76: 👁 watched, 2.1 s after click at 950,712">

77. 👁 watched, 2.6 s after click at 950,712<br>
   <img src="step-77.png" width="512" alt="step 77: 👁 watched, 2.6 s after click at 950,712">

78. 👁 watched, 3.1 s after click at 950,712<br>
   <img src="step-78.png" width="512" alt="step 78: 👁 watched, 3.1 s after click at 950,712">

**The screen it ended on**, after: click at 227,196

<img src="final.png" width="512" alt="the tile's background opens logged with undo at once: the final screen">
