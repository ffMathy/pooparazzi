# WatchTile · the tile's background opens logged with undo at once

✅ **Holds.** Tapping the Tile's background just after Start sleep opened Logged "Asleep at 11:24 PM" with Undo, and the first tap on Undo worked: the watch showed "Undone", then Main with the title "Pee 3m ago" and the "Start sleep" button, with no "Asleep" or "Woke up", so no sleep is running. This was done with the bench clock at 0.85 s a step, because in real time Logged had closed before my tap on Undo.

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

- a sleep started from the Tile at 11:24 PM, then taken back with Undo on Logged
- earlier sleeps started from the Tile at 11:23 PM while setting up, each ended with Woke up (Sleep cancelled)
- the bench clock set to 0.85 s a step

**Steps** (44)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,480<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,480">

3. after: wait 11 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 11 s">

4. after: click at 227,464<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,464">

5. 👁 watched, 0.6 s after click at 227,145<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 227,145">

6. 👁 watched, 1.1 s after click at 227,145<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 227,145">

7. 👁 watched, 1.6 s after click at 227,145<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.6 s after click at 227,145">

8. after: click at 227,145<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,145">

9. after: click at 364,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 364,712">

10. after: click at 227,480<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 227,480">

11. after: wait 11 s<br>
   <img src="step-11.png" width="512" alt="step 11: after: wait 11 s">

12. after: click at 227,464<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 227,464">

13. after: click at 227,145<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 227,145">

14. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after click at 227,508">

15. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 227,508">

16. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.6 s after click at 227,508">

17. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.1 s after click at 227,508">

18. 👁 watched, 2.6 s after click at 227,508<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 2.6 s after click at 227,508">

19. 👁 watched, 3.1 s after click at 227,508<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 3.1 s after click at 227,508">

20. 👁 watched, 3.6 s after click at 227,508<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 3.6 s after click at 227,508">

21. 👁 watched, 4.1 s after click at 227,508<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 4.1 s after click at 227,508">

22. 👁 watched, 4.6 s after click at 227,508<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 4.6 s after click at 227,508">

23. 👁 watched, 5.1 s after click at 227,508<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 5.1 s after click at 227,508">

24. after: click at 227,508<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 227,508">

25. after: click at 840,712<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 840,712">

26. after: click at 364,712<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 364,712">

27. after: wait 0.5 s<br>
   <img src="step-27.png" width="512" alt="step 27: after: wait 0.5 s">

28. after: wait 0.5 s<br>
   <img src="step-28.png" width="512" alt="step 28: after: wait 0.5 s">

29. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 0.6 s after click at 227,508">

30. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.1 s after click at 227,508">

31. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.6 s after click at 227,508">

32. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 2.1 s after click at 227,508">

33. 👁 watched, 2.6 s after click at 227,508<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 2.6 s after click at 227,508">

34. 👁 watched, 3.1 s after click at 227,508<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 3.1 s after click at 227,508">

35. 👁 watched, 3.6 s after click at 227,508<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 3.6 s after click at 227,508">

36. 👁 watched, 4.1 s after click at 227,508<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 4.1 s after click at 227,508">

37. 👁 watched, 4.6 s after click at 227,508<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 4.6 s after click at 227,508">

38. 👁 watched, click at 950,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, click at 950,712">

39. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 0.6 s after click at 950,712">

40. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 1.1 s after click at 950,712">

41. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 1.6 s after click at 950,712">

42. 👁 watched, 2.1 s after click at 950,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 2.1 s after click at 950,712">

43. 👁 watched, 2.6 s after click at 950,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 2.6 s after click at 950,712">

44. 👁 watched, 3.1 s after click at 950,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 3.1 s after click at 950,712">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="the tile's background opens logged with undo at once: the final screen">
