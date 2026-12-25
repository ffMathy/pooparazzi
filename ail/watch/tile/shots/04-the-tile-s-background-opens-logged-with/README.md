# WatchTile · the tile's background opens logged with undo at once

✅ **Holds.** With 'Asleep 4:13 PM · Undo' on the Tile, tapping its background opened the app on Logged 'Asleep at 4:13 PM' with Undo, which took the tap at once. It showed 'Undone', then Main, which now reads 'Pee 3m ago' with 'Start sleep' and no sleep running.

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

- a sleep started from the Tile at 4:13 PM, then undone
- a food feed and a pee at 4:11 PM, already logged on the watch

**Steps** (50)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,480<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,480">

3. after: wait 11 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 11 s">

4. after: click at 227,470<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,470">

5. after: click at 227,197<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,197">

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

18. after: click at 364,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 364,712">

19. after: wait 0.5 s<br>
   <img src="step-19.png" width="512" alt="step 19: after: wait 0.5 s">

20. after: wait 0.5 s<br>
   <img src="step-20.png" width="512" alt="step 20: after: wait 0.5 s">

21. 👁 watched, 0.6 s after click at 240,508<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.6 s after click at 240,508">

22. 👁 watched, 1 s after click at 240,508<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1 s after click at 240,508">

23. 👁 watched, 1.5 s after click at 240,508<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.5 s after click at 240,508">

24. 👁 watched, 2 s after click at 240,508<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 2 s after click at 240,508">

25. 👁 watched, 2.5 s after click at 240,508<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 2.5 s after click at 240,508">

26. 👁 watched, 3 s after click at 240,508<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 3 s after click at 240,508">

27. 👁 watched, 3.5 s after click at 240,508<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 3.5 s after click at 240,508">

28. 👁 watched, 4 s after click at 240,508<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 4 s after click at 240,508">

29. 👁 watched, 4.5 s after click at 240,508<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 4.5 s after click at 240,508">

30. 👁 watched, 5.1 s after click at 240,508<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 5.1 s after click at 240,508">

31. 👁 watched, 5.6 s after click at 240,508<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 5.6 s after click at 240,508">

32. 👁 watched, click at 841,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, click at 841,712">

33. 👁 watched, 0.6 s after click at 841,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 0.6 s after click at 841,712">

34. 👁 watched, 1.1 s after click at 841,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.1 s after click at 841,712">

35. 👁 watched, 1.5 s after click at 841,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.5 s after click at 841,712">

36. 👁 watched, 2.1 s after click at 841,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 2.1 s after click at 841,712">

37. 👁 watched, 2.6 s after click at 841,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 2.6 s after click at 841,712">

38. 👁 watched, 3 s after click at 841,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 3 s after click at 841,712">

39. 👁 watched, 3.5 s after click at 841,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 3.5 s after click at 841,712">

40. 👁 watched, 4 s after click at 841,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 4 s after click at 841,712">

41. 👁 watched, 4.6 s after click at 841,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 4.6 s after click at 841,712">

42. 👁 watched, click at 841,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, click at 841,712">

43. 👁 watched, 0.6 s after click at 841,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 0.6 s after click at 841,712">

44. 👁 watched, 1.1 s after click at 841,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 1.1 s after click at 841,712">

45. 👁 watched, 1.6 s after click at 841,712<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 1.6 s after click at 841,712">

46. 👁 watched, 2.1 s after click at 841,712<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 2.1 s after click at 841,712">

47. 👁 watched, 2.6 s after click at 841,712<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 2.6 s after click at 841,712">

48. 👁 watched, 3.1 s after click at 841,712<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 3.1 s after click at 841,712">

49. 👁 watched, 3.6 s after click at 841,712<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 3.6 s after click at 841,712">

50. 👁 watched, 4.1 s after click at 841,712<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 4.1 s after click at 841,712">

**The screen it ended on**, after: click at 240,508

<img src="final.png" width="512" alt="the tile's background opens logged with undo at once: the final screen">
