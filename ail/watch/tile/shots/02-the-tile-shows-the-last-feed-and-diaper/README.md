# WatchTile · the tile shows the last feed and diaper

✅ **Holds.** The Tile's title reads "Pee 1m ago", spoken "Last diaper, pee, 1 minute ago". The Feed and Diaper rows both read "1m", spoken "Feed. Last feed 1 minute ago" and "Diaper. Last diaper 1 minute ago", the same time since as the title.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the tile shows the last feed and diaper
Given a food feed and then a pee logged on the watch a moment ago
When the parent swipes to the Tile
Then its title reads "Pee" and how long ago ("Pee just now", or "Pee 1m ago" once the minute has turned), spoken "Last diaper, pee," and that
And the rows read the same time since, spoken "Feed. Last feed" and "Diaper. Last diaper" and how long ago
```

**Test data**

- a new watch (New watch), with nothing logged
- a food feed logged on the watch at 4:11 PM
- a pee diaper logged on the watch at 4:11 PM, after the feed

**Steps** (70)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,239<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,239">

3. after: click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,271">

4. after: click at 75,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 75,712">

5. after: click at 227,483<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,483">

6. after: click at 75,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 75,712">

7. 👁 watched, 0.6 s after click at 227,430<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 227,430">

8. 👁 watched, 1.1 s after click at 227,430<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 227,430">

9. 👁 watched, 1.6 s after click at 227,430<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 227,430">

10. 👁 watched, click at 141,281<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 141,281">

11. 👁 watched, 0.6 s after click at 141,281<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 141,281">

12. 👁 watched, 1.1 s after click at 141,281<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 141,281">

13. 👁 watched, 1.6 s after click at 141,281<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.6 s after click at 141,281">

14. 👁 watched, click at 363,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 363,712">

15. 👁 watched, 0.6 s after click at 363,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.6 s after click at 363,712">

16. 👁 watched, 1 s after click at 363,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1 s after click at 363,712">

17. 👁 watched, 1.6 s after click at 363,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.6 s after click at 363,712">

18. 👁 watched, click at 227,362<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 227,362">

19. 👁 watched, 0.6 s after click at 227,362<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.6 s after click at 227,362">

20. 👁 watched, 1.1 s after click at 227,362<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 227,362">

21. 👁 watched, 1.6 s after click at 227,362<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.6 s after click at 227,362">

22. 👁 watched, click at 363,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 363,712">

23. 👁 watched, 0.6 s after click at 363,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 0.6 s after click at 363,712">

24. 👁 watched, 1.1 s after click at 363,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.1 s after click at 363,712">

25. 👁 watched, 1.6 s after click at 363,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.6 s after click at 363,712">

26. 👁 watched, click at 250,362<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 250,362">

27. 👁 watched, 0.6 s after click at 250,362<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.6 s after click at 250,362">

28. 👁 watched, 1.1 s after click at 250,362<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.1 s after click at 250,362">

29. 👁 watched, 1.6 s after click at 250,362<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.6 s after click at 250,362">

30. 👁 watched, click at 494,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, click at 494,712">

31. 👁 watched, 0.6 s after click at 494,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 0.6 s after click at 494,712">

32. 👁 watched, 1.1 s after click at 494,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.1 s after click at 494,712">

33. 👁 watched, 1.6 s after click at 494,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.6 s after click at 494,712">

34. 👁 watched, click at 912,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, click at 912,712">

35. 👁 watched, 0.6 s after click at 912,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 0.6 s after click at 912,712">

36. 👁 watched, 1.1 s after click at 912,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.1 s after click at 912,712">

37. 👁 watched, 1.6 s after click at 912,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 1.6 s after click at 912,712">

38. 👁 watched, click at 572,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, click at 572,712">

39. 👁 watched, 0.6 s after click at 572,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 0.6 s after click at 572,712">

40. 👁 watched, 1.1 s after click at 572,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 1.1 s after click at 572,712">

41. 👁 watched, 1.6 s after click at 572,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 1.6 s after click at 572,712">

42. 👁 watched, click at 227,271<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, click at 227,271">

43. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 0.6 s after click at 227,271">

44. 👁 watched, 1.1 s after click at 227,271<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 1.1 s after click at 227,271">

45. 👁 watched, 1.6 s after click at 227,271<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 1.6 s after click at 227,271">

46. 👁 watched, 2.1 s after click at 227,271<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 2.1 s after click at 227,271">

47. after: click at 227,430<br>
   <img src="step-47.png" width="512" alt="step 47: after: click at 227,430">

48. 👁 watched, 0.6 s after click at 227,483<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 0.6 s after click at 227,483">

49. 👁 watched, 1.1 s after click at 227,483<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 1.1 s after click at 227,483">

50. 👁 watched, 1.6 s after click at 227,483<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 1.6 s after click at 227,483">

51. 👁 watched, 2.1 s after click at 227,483<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 2.1 s after click at 227,483">

52. after: click at 227,483<br>
   <img src="step-52.png" width="512" alt="step 52: after: click at 227,483">

53. 👁 watched, 0.6 s after click at 227,376<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 0.6 s after click at 227,376">

54. 👁 watched, 1.1 s after click at 227,376<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 1.1 s after click at 227,376">

55. 👁 watched, 1.6 s after click at 227,376<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 1.6 s after click at 227,376">

56. 👁 watched, click at 133,254<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, click at 133,254">

57. 👁 watched, 0.6 s after click at 133,254<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 0.6 s after click at 133,254">

58. 👁 watched, 1.1 s after click at 133,254<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 1.1 s after click at 133,254">

59. 👁 watched, 1.6 s after click at 133,254<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 1.6 s after click at 133,254">

60. 👁 watched, 2.1 s after click at 133,254<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 2.1 s after click at 133,254">

61. after: click at 227,376<br>
   <img src="step-61.png" width="512" alt="step 61: after: click at 227,376">

62. 👁 watched, 0.6 s after click at 227,496<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 0.6 s after click at 227,496">

63. 👁 watched, 1.1 s after click at 227,496<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, 1.1 s after click at 227,496">

64. 👁 watched, 1.6 s after click at 227,496<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, 1.6 s after click at 227,496">

65. 👁 watched, 2.1 s after click at 227,496<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 2.1 s after click at 227,496">

66. after: click at 227,496<br>
   <img src="step-66.png" width="512" alt="step 66: after: click at 227,496">

67. 👁 watched, 0.6 s after click at 363,712<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, 0.6 s after click at 363,712">

68. 👁 watched, 1.1 s after click at 363,712<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, 1.1 s after click at 363,712">

69. 👁 watched, 1.6 s after click at 363,712<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, 1.6 s after click at 363,712">

70. 👁 watched, 2.1 s after click at 363,712<br>
   <img src="step-70.png" width="512" alt="step 70: 👁 watched, 2.1 s after click at 363,712">

**The screen it ended on**, after: click at 363,712

<img src="final.png" width="512" alt="the tile shows the last feed and diaper: the final screen">
