# WatchLogged · undoing a feed during a sleep leaves the sleep running

✅ **Holds.** After logging a food feed (Logged read "Food at 11:22 AM" over "Woke up too") and tapping Undo, Main's title reads "Asleep 7m" at 11:24, correct for the sleep's start at 11:17 AM; the sleep edge button reads "Woke up" and the Feed row "No feeds yet".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undoing a feed during a sleep leaves the sleep running
Given a sleep that started 5 minutes ago
When the parent logs a food feed and taps Undo on its Logged
Then Main's title reads "Asleep" and how long since its start ("Asleep 5m" right then), the sleep edge button "Woke up", and the Feed row "No feeds yet"
```

**Test data**

- a sleep started on the watch, its start moved 5 minutes back to 11:17 AM
- a food feed logged at 11:22 AM during that sleep, then undone

**Steps** (41)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 494,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 494,712">

3. after: click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 359,712">

4. after: click at 912,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 912,712">

5. after: click at 227,494<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,494">

6. after: click at 227,382<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,382">

7. after: click at 75,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 75,712">

8. after: click at 840,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 840,712">

9. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 950,712">

10. 👁 watched, 2.1 s after click at 950,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 950,712">

11. 👁 watched, click at 840,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 840,712">

12. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 840,712">

13. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after click at 840,712">

14. 👁 watched, click at 155,324<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 155,324">

15. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 155,324">

16. 👁 watched, click at 227,508<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 227,508">

17. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 227,508">

18. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 2.1 s after click at 227,508">

19. 👁 watched, click at 227,271<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 227,271">

20. 👁 watched, 1.1 s after click at 227,271<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 227,271">

21. 👁 watched, click at 950,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 950,712">

22. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 950,712">

23. 👁 watched, click at 227,484<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 227,484">

24. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.6 s after click at 227,484">

25. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 227,484">

26. 👁 watched, click at 950,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 950,712">

27. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.6 s after click at 950,712">

28. 👁 watched, click at 950,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, click at 950,712">

29. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 0.6 s after click at 950,712">

30. 👁 watched, click at 950,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, click at 950,712">

31. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 0.6 s after click at 950,712">

32. 👁 watched, click at 240,508<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, click at 240,508">

33. 👁 watched, 0.6 s after click at 240,508<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 0.6 s after click at 240,508">

34. 👁 watched, 1.1 s after click at 240,508<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.1 s after click at 240,508">

35. 👁 watched, click at 840,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, click at 840,712">

36. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 0.6 s after click at 840,712">

37. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 1.1 s after click at 840,712">

38. 👁 watched, 1.6 s after click at 840,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 1.6 s after click at 840,712">

39. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 2.1 s after click at 840,712">

40. 👁 watched, 2.6 s after click at 840,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 2.6 s after click at 840,712">

41. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 3.1 s after click at 840,712">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="undoing a feed during a sleep leaves the sleep running: the final screen">
