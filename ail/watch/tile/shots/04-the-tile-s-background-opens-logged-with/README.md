# WatchTile · the tile's background opens logged with undo at once

✅ **Holds.** With a sleep just started from the Tile (title "Asleep · Undo"), tapping the Tile's background opened Logged "Asleep at 11:22 PM" with Undo. Undo worked on the first tap there: the watch showed "Undone", then Main with "No feeds yet", "No diapers yet" and "Start sleep", and no sleep running. The app's clock was held at 0.85 s a step for the background and Undo taps, because in real time Logged closed before Undo could be tapped.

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

- a new watch with nothing logged
- a sleep started from the Tile at 11:22 PM, then taken back with Undo on Logged
- earlier sleeps started from the Tile at 11:20 PM and 11:21 PM while setting up, the 11:21 PM one cancelled from Main

**Steps** (52)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 364,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 364,712">

4. after: click at 227,464<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,464">

5. 👁 watched, 0.6 s after click at 227,150<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 227,150">

6. 👁 watched, 1.1 s after click at 227,150<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 227,150">

7. 👁 watched, 1.6 s after click at 227,150<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.6 s after click at 227,150">

8. after: click at 227,150<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,150">

9. after: click at 695,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 695,712">

10. after: click at 572,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 572,712">

11. after: click at 695,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 695,712">

12. after: click at 825,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 825,712">

13. after: click at 825,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 825,712">

14. 👁 watched, 0.6 s after click at 227,464<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after click at 227,464">

15. 👁 watched, 1.1 s after click at 227,464<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 227,464">

16. 👁 watched, 1.6 s after click at 227,464<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.6 s after click at 227,464">

17. 👁 watched, click at 825,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 825,712">

18. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.6 s after click at 825,712">

19. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 825,712">

20. 👁 watched, click at 695,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 695,712">

21. after: click at 227,464<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 227,464">

22. after: click at 572,712<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 572,712">

23. after: click at 364,712<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 364,712">

24. after: click at 227,464<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 227,464">

25. after: click at 227,150<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 227,150">

26. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 0.6 s after click at 227,508">

27. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.1 s after click at 227,508">

28. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.6 s after click at 227,508">

29. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 2.1 s after click at 227,508">

30. 👁 watched, 2.6 s after click at 227,508<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 2.6 s after click at 227,508">

31. 👁 watched, 3.1 s after click at 227,508<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 3.1 s after click at 227,508">

32. 👁 watched, 3.6 s after click at 227,508<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 3.6 s after click at 227,508">

33. 👁 watched, 4.1 s after click at 227,508<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 4.1 s after click at 227,508">

34. 👁 watched, 4.6 s after click at 227,508<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 4.6 s after click at 227,508">

35. 👁 watched, 5.1 s after click at 227,508<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 5.1 s after click at 227,508">

36. after: click at 227,508<br>
   <img src="step-36.png" width="512" alt="step 36: after: click at 227,508">

37. after: click at 364,712<br>
   <img src="step-37.png" width="512" alt="step 37: after: click at 364,712">

38. after: click at 227,464<br>
   <img src="step-38.png" width="512" alt="step 38: after: click at 227,464">

39. after: click at 695,712<br>
   <img src="step-39.png" width="512" alt="step 39: after: click at 695,712">

40. after: click at 825,712<br>
   <img src="step-40.png" width="512" alt="step 40: after: click at 825,712">

41. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 0.6 s after click at 227,508">

42. 👁 watched, 1 s after click at 227,508<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 1 s after click at 227,508">

43. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 1.6 s after click at 227,508">

44. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 2.1 s after click at 227,508">

45. 👁 watched, 2.5 s after click at 227,508<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 2.5 s after click at 227,508">

46. 👁 watched, 3.1 s after click at 227,508<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 3.1 s after click at 227,508">

47. 👁 watched, 3.6 s after click at 227,508<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 3.6 s after click at 227,508">

48. 👁 watched, click at 825,712<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, click at 825,712">

49. 👁 watched, 0.5 s after click at 825,712<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 0.5 s after click at 825,712">

50. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 1.1 s after click at 825,712">

51. 👁 watched, 1.6 s after click at 825,712<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 1.6 s after click at 825,712">

52. 👁 watched, 2.1 s after click at 825,712<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 2.1 s after click at 825,712">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="the tile's background opens logged with undo at once: the final screen">
