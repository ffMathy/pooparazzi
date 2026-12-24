# WatchLogged · undoing a feed during a sleep leaves the sleep running

✅ **Holds.** After logging a food feed during the sleep (Logged read "Food at 7:13 AM" over "Woke up too") and tapping Undo, Undone showed and Main came back with the sleep still running: the title reads "Asleep 8m", since 7:07 AM (the Face showed 7:15 AM, so 8 minutes since its start is right), the sleep edge button reads "Woke up" and the Feed row reads "No feeds yet". More than 5 minutes had passed because of the steps taken in between. Main's small time at the top still read 7:13 after the test clock was switched from stepped to real time; the scenario doesn't cover that.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undoing a feed during a sleep leaves the sleep running
Given a sleep that started 5 minutes ago
When the parent logs a food feed and taps Undo on its Logged
Then Main's title reads "Asleep" and how long since its start ("Asleep 5m" right then), the sleep edge button "Woke up", and the Feed row "No feeds yet"
```

**Test data**

- a running sleep started 5 minutes before the reset, at 7:07 AM, with no feeds or diapers
- a food feed logged on the watch at 7:13 AM during that sleep, then undone

**Steps** (45)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 494,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 494,712">

4. after: click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 359,712">

5. after: click at 912,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 912,712">

6. after: click at 227,271<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,271">

7. after: click at 840,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 840,712">

8. after: wait 0.3 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 0.3 s">

9. 👁 watched, 0.6 s after hover over at 700,350<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after hover over at 700,350">

10. 👁 watched, 1.1 s after hover over at 700,350<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after hover over at 700,350">

11. 👁 watched, 1.6 s after hover over at 700,350<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.6 s after hover over at 700,350">

12. 👁 watched, click at 227,508<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 227,508">

13. 👁 watched, 0.5 s after click at 227,508<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.5 s after click at 227,508">

14. 👁 watched, 0.9 s after click at 227,508<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.9 s after click at 227,508">

15. 👁 watched, 1.3 s after click at 227,508<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.3 s after click at 227,508">

16. 👁 watched, 1.7 s after click at 227,508<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.7 s after click at 227,508">

17. 👁 watched, click at 227,508<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 227,508">

18. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.6 s after click at 227,508">

19. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 227,508">

20. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.6 s after click at 227,508">

21. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 2.1 s after click at 227,508">

22. 👁 watched, 2.6 s after click at 227,508<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 2.6 s after click at 227,508">

23. 👁 watched, 3.1 s after click at 227,508<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 3.1 s after click at 227,508">

24. 👁 watched, 3.6 s after click at 227,508<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 3.6 s after click at 227,508">

25. 👁 watched, click at 840,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, click at 840,712">

26. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 0.6 s after click at 840,712">

27. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.1 s after click at 840,712">

28. 👁 watched, 1.6 s after click at 840,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.6 s after click at 840,712">

29. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 2.1 s after click at 840,712">

30. 👁 watched, 2.6 s after click at 840,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 2.6 s after click at 840,712">

31. 👁 watched, click at 840,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, click at 840,712">

32. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 0.6 s after click at 840,712">

33. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.1 s after click at 840,712">

34. 👁 watched, 1.6 s after click at 840,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.6 s after click at 840,712">

35. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 2.1 s after click at 840,712">

36. 👁 watched, 2.6 s after click at 840,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 2.6 s after click at 840,712">

37. 👁 watched, wait 1 s<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, wait 1 s">

38. 👁 watched, 1.1 s after wait 1 s<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 1.1 s after wait 1 s">

39. 👁 watched, 2.1 s after wait 1 s<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 2.1 s after wait 1 s">

40. 👁 watched, 3.1 s after wait 1 s<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 3.1 s after wait 1 s">

41. 👁 watched, click at 226,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, click at 226,712">

42. after: hover over at 700,350<br>
   <img src="step-42.png" width="512" alt="step 42: after: hover over at 700,350">

43. 👁 watched, 0.6 s after click at 227,517<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 0.6 s after click at 227,517">

44. 👁 watched, 1.1 s after click at 227,517<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 1.1 s after click at 227,517">

45. 👁 watched, 1.6 s after click at 227,517<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 1.6 s after click at 227,517">

**The screen it ended on**, after: click at 227,517

<img src="final.png" width="512" alt="undoing a feed during a sleep leaves the sleep running: the final screen">
