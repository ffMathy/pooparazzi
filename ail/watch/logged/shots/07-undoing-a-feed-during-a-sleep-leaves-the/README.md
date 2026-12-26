# WatchLogged · undoing a feed during a sleep leaves the sleep running

✅ **Holds.** After tapping Undo on the food feed's Logged ("Food at 8:20 PM" over "Woke up too"), Main is back at 8:20 with the title "Asleep 5m" (asleep since 8:15 PM), the sleep edge button "Woke up" and the Feed row "No feeds yet".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undoing a feed during a sleep leaves the sleep running
Given a sleep that started 5 minutes ago
When the parent logs a food feed and taps Undo on its Logged
Then Main's title reads "Asleep" and how long since its start ("Asleep 5m" right then), the sleep edge button "Woke up", and the Feed row "No feeds yet"
```

**Test data**

- a new watch with no logs
- a sleep started on the watch, its start moved back to 8:15 PM, 5 minutes before the clock's 8:20 PM
- a food feed logged at 8:20 PM during that sleep, then undone

**Steps** (45)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 840,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 840,712">

4. after: click at 227,494<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,494">

5. after: wait 0.3 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 0.3 s">

6. after: scroll up at 227,382<br>
   <img src="step-06.png" width="512" alt="step 6: after: scroll up at 227,382">

7. after: wait 0.3 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 0.3 s">

8. after: wait 0.3 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 0.3 s">

9. after: wait 1 s<br>
   <img src="step-09.png" width="512" alt="step 9: after: wait 1 s">

10. after: wait 0.7 s<br>
   <img src="step-10.png" width="512" alt="step 10: after: wait 0.7 s">

11. after: wait 0.7 s<br>
   <img src="step-11.png" width="512" alt="step 11: after: wait 0.7 s">

12. after: wait 0.7 s<br>
   <img src="step-12.png" width="512" alt="step 12: after: wait 0.7 s">

13. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 227,508">

14. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 227,508">

15. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.6 s after click at 227,508">

16. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.1 s after click at 227,508">

17. 👁 watched, 2.6 s after click at 227,508<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.6 s after click at 227,508">

18. 👁 watched, click at 227,508<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 227,508">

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

24. 👁 watched, 3.1 s after click at 227,508<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 3.1 s after click at 227,508">

25. 👁 watched, 3.6 s after click at 227,508<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 3.6 s after click at 227,508">

26. 👁 watched, wait 1 s<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, wait 1 s">

27. 👁 watched, 0.8 s after wait 1 s<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.8 s after wait 1 s">

28. 👁 watched, 1.5 s after wait 1 s<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.5 s after wait 1 s">

29. 👁 watched, 2.2 s after wait 1 s<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 2.2 s after wait 1 s">

30. 👁 watched, 2.9 s after wait 1 s<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 2.9 s after wait 1 s">

31. 👁 watched, 3.6 s after wait 1 s<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 3.6 s after wait 1 s">

32. 👁 watched, 4.3 s after wait 1 s<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 4.3 s after wait 1 s">

33. 👁 watched, click at 840,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, click at 840,712">

34. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 0.6 s after click at 840,712">

35. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.1 s after click at 840,712">

36. 👁 watched, 1.6 s after click at 840,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.6 s after click at 840,712">

37. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 2.1 s after click at 840,712">

38. 👁 watched, 2.6 s after click at 840,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 2.6 s after click at 840,712">

39. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 3.1 s after click at 840,712">

40. 👁 watched, 3.6 s after click at 840,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 3.6 s after click at 840,712">

41. 👁 watched, click at 950,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, click at 950,712">

42. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 0.6 s after click at 950,712">

43. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 1.1 s after click at 950,712">

44. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 1.6 s after click at 950,712">

45. 👁 watched, 2.1 s after click at 950,712<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 2.1 s after click at 950,712">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="undoing a feed during a sleep leaves the sleep running: the final screen">
