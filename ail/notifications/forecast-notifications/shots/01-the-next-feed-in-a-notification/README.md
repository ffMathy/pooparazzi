# ForecastNotifications · the next feed in a notification

✅ **Holds.** At 10:29 PM, right after logging a feed with Just the time, the shade shows "Next feed in 3h 05m" over "Around 1:30 AM" (3 hours from 10:29 PM, rounded to 5 minutes). After a sideways swipe and a further step to let it settle, the notification is still there with the same text.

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
- Feeds four days ago (Wed 23 Dec) at 8:00 AM and 11:00 AM
- Feeds three days ago (Thu 24 Dec) at 8:00 AM, 11:00 AM and 2:00 PM
- Feeds two days ago (Fri 25 Dec) at 8:00 AM, 11:00 AM and 2:00 PM
- Notifications allowed in the system's settings, opened from the app's Settings
- A feed logged now with Just the time at 10:29 PM, after two earlier tries at 10:27 PM and 10:28 PM that are also in the log

**Steps** (33)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 600,451<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 600,451">

3. after: click at 956,453<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,453">

4. after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 600,451<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 600,451">

5. 👁 watched, 3.2 s after click at 357,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.2 s after click at 357,712">

6. 👁 watched, 6.2 s after click at 357,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 6.2 s after click at 357,712">

7. 👁 watched, click at 85,553<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 85,553">

8. after: click at 357,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 357,712">

9. after: click at 159,641<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 159,641">

10. after: click at 258,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 258,712">

11. after: click at 53,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 53,712">

12. after: click at 289,27<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 289,27">

13. after: scroll down at 160,450<br>
   <img src="step-13.png" width="512" alt="step 13: after: scroll down at 160,450">

14. after: click at 159,205<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 159,205">

15. after: click at 281,116<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 281,116">

16. after: click at 53,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 53,712">

17. after: click at 26,27<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 26,27">

18. after: wait 1.5 s<br>
   <img src="step-18.png" width="512" alt="step 18: after: wait 1.5 s">

19. after: click at 85,553<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 85,553">

20. after: click at 159,641<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 159,641">

21. after: click at 258,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 258,712">

22. after: click at 680,712<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 680,712">

23. after: click at 785,712<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 785,712">

24. after: click at 785,712<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 785,712">

25. after: click at 785,712<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 785,712">

26. after: click at 785,712<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 785,712">

27. 👁 watched, 0.6 s after drag from 80,114 to 300,114<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.6 s after drag from 80,114 to 300,114">

28. 👁 watched, 1.1 s after drag from 80,114 to 300,114<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.1 s after drag from 80,114 to 300,114">

29. 👁 watched, 1.6 s after drag from 80,114 to 300,114<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.6 s after drag from 80,114 to 300,114">

30. 👁 watched, click at 785,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, click at 785,712">

31. 👁 watched, 0.6 s after click at 785,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 0.6 s after click at 785,712">

32. 👁 watched, 1.1 s after click at 785,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.1 s after click at 785,712">

33. 👁 watched, 1.6 s after click at 785,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.6 s after click at 785,712">

**The screen it ended on**, after: drag from 80,114 to 300,114

<img src="final.png" width="512" alt="the next feed in a notification: the final screen">
