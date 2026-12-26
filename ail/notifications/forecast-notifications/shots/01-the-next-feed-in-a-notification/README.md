# ForecastNotifications · the next feed in a notification

✅ **Holds.** With a feed logged at 8:55 AM, the shade shows "Next feed in 3h 05m" over "Around 11:55 AM" (3 hours from now, rounded to 5 minutes). After a sideways swipe across it the notification is still in the shade, so it cannot be swiped away.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the next feed in a notification
Given notifications allowed, feeds at 8:00 AM and 11:00 AM four days ago and at 8:00 AM, 11:00 AM and 2:00 PM three and two days ago
And a feed logged now with Just the time
Then the shade shows "Next feed in 3h 05m" over "Around" the time 3 hours from now rounded to 5 minutes, and it cannot be swiped away
```

**Test data**

- typed “feed 4d 08:00; feed 4d 11:00; feed 3d 0…”
- feeds at 8:00 AM and 11:00 AM four days ago (Tue 22 Dec)
- feeds at 8:00 AM, 11:00 AM and 2:00 PM three days ago (Wed 23 Dec) and two days ago (Thu 24 Dec)
- notifications allowed for the app in the system's notification settings
- a feed logged at 8:54 AM before notifications were allowed, then deleted
- a feed logged now (8:55 AM) with Just the time

**Steps** (38)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 630,490">

3. after: click at 956,498<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,498">

4. after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 630,490<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 630,490">

5. 👁 watched, 3.7 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.7 s after click at 359,712">

6. 👁 watched, click at 85,553<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 85,553">

7. after: click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 359,712">

8. after: click at 159,641<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 159,641">

9. after: click at 258,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 258,712">

10. 👁 watched, 2.1 s after wait 3 s<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after wait 3 s">

11. 👁 watched, 4.1 s after wait 3 s<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 4.1 s after wait 3 s">

12. 👁 watched, click at 159,143<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 159,143">

13. 👁 watched, 1.1 s after click at 159,143<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 159,143">

14. 👁 watched, click at 281,116<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 281,116">

15. 👁 watched, 1.1 s after click at 281,116<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 281,116">

16. 👁 watched, click at 258,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 258,712">

17. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 258,712">

18. 👁 watched, 2.1 s after click at 258,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 2.1 s after click at 258,712">

19. 👁 watched, 3.1 s after click at 258,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 3.1 s after click at 258,712">

20. 👁 watched, click at 53,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 53,712">

21. 👁 watched, 1.1 s after click at 53,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.1 s after click at 53,712">

22. 👁 watched, click at 53,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 53,712">

23. 👁 watched, 1.2 s after click at 53,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.2 s after click at 53,712">

24. 👁 watched, click at 159,131<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, click at 159,131">

25. after: wait 3 s<br>
   <img src="step-25.png" width="512" alt="step 25: after: wait 3 s">

26. 👁 watched, 1.1 s after click at 263,59<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.1 s after click at 263,59">

27. 👁 watched, click at 233,648<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, click at 233,648">

28. 👁 watched, 0.8 s after click at 233,648<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 0.8 s after click at 233,648">

29. 👁 watched, click at 85,553<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, click at 85,553">

30. after: click at 263,59<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 263,59">

31. 👁 watched, 1.1 s after click at 159,641<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.1 s after click at 159,641">

32. 👁 watched, click at 258,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, click at 258,712">

33. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.1 s after click at 258,712">

34. 👁 watched, 2.1 s after click at 258,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 2.1 s after click at 258,712">

35. 👁 watched, drag from 80,114 to 300,114<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, drag from 80,114 to 300,114">

36. 👁 watched, 1.1 s after drag from 80,114 to 300,114<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.1 s after drag from 80,114 to 300,114">

37. 👁 watched, 2.1 s after drag from 80,114 to 300,114<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 2.1 s after drag from 80,114 to 300,114">

38. 👁 watched, 3.1 s after drag from 80,114 to 300,114<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 3.1 s after drag from 80,114 to 300,114">

**The screen it ended on**, after: click at 159,641

<img src="final.png" width="512" alt="the next feed in a notification: the final screen">
