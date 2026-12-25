# ForecastNotifications · the next feed in a notification

✅ **Holds.** After a feed logged at 6:41 PM with Just the time, the shade shows "Next feed in 3h 05m" over "Around 9:40 PM" (3 hours from 6:41 PM, rounded to 5 minutes). After a sideways swipe the notification is still in the shade, so it cannot be swiped away.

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
- past feeds on Mon 21 Dec at 8:00 and 11:00 AM, and on Tue 22 and Wed 23 Dec at 8:00 AM, 11:00 AM and 2:00 PM
- a feed logged at 6:40 PM with Just the time, before notifications were allowed
- notifications allowed for the app in the system's settings
- a feed logged at 6:41 PM with Just the time, after notifications were allowed

**Steps** (32)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 630,490">

3. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 2.1 s after click at 359,712">

4. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 4.1 s after click at 359,712">

5. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 6.1 s after click at 359,712">

6. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 8.1 s after click at 359,712">

7. 👁 watched, wait 1.5 s<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, wait 1.5 s">

8. after: click at 359,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 359,712">

9. 👁 watched, 1.1 s after click at 159,641<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 159,641">

10. 👁 watched, 2.1 s after click at 159,641<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 159,641">

11. 👁 watched, click at 258,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 258,712">

12. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 258,712">

13. 👁 watched, 2.1 s after click at 258,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after click at 258,712">

14. 👁 watched, click at 159,143<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 159,143">

15. 👁 watched, 1.1 s after click at 159,143<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 159,143">

16. 👁 watched, click at 281,116<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 281,116">

17. 👁 watched, 1.1 s after click at 281,116<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 281,116">

18. 👁 watched, click at 53,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 53,712">

19. 👁 watched, 1.1 s after click at 53,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 53,712">

20. 👁 watched, click at 53,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 53,712">

21. 👁 watched, 1.2 s after click at 53,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.2 s after click at 53,712">

22. 👁 watched, click at 85,553<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 85,553">

23. 👁 watched, 1.1 s after click at 85,553<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.1 s after click at 85,553">

24. 👁 watched, click at 159,641<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, click at 159,641">

25. 👁 watched, 1.1 s after click at 159,641<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 159,641">

26. 👁 watched, click at 258,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 258,712">

27. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.1 s after click at 258,712">

28. 👁 watched, 2.1 s after click at 258,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 2.1 s after click at 258,712">

29. 👁 watched, drag from 100,114 to 300,114<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, drag from 100,114 to 300,114">

30. 👁 watched, 1.1 s after drag from 100,114 to 300,114<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.1 s after drag from 100,114 to 300,114">

31. 👁 watched, 2.1 s after drag from 100,114 to 300,114<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 2.1 s after drag from 100,114 to 300,114">

32. 👁 watched, 3.1 s after drag from 100,114 to 300,114<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 3.1 s after drag from 100,114 to 300,114">

**The screen it ended on**, after: click at 159,641

<img src="final.png" width="512" alt="the next feed in a notification: the final screen">
