# ForecastNotifications · the next feed in a notification

✅ **Holds.** With notifications allowed and a feed logged at 12:47 PM with Just the time, the shade shows "Next feed in 3h 05m" over "Around 3:45 PM" (3:47 PM rounded to 5 minutes). After dragging it sideways the notification is still there, so it cannot be swiped away.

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
- feeds at 8:00 AM and 11:00 AM four days ago (Mon 21 Dec)
- feeds at 8:00 AM, 11:00 AM and 2:00 PM three days ago (Tue 22 Dec) and two days ago (Wed 23 Dec)
- notifications turned on for Pooparazzi in the system's settings
- a feed logged at 12:45 PM before notifications were allowed, then deleted
- a feed logged now (12:47 PM) with Just the time

**Steps** (20)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 620,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 620,490">

3. after: click at 956,497<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,497">

4. after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 620,490<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 620,490">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. after: click at 85,553<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 85,553">

7. after: click at 159,641<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,641">

8. after: click at 258,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 258,712">

9. after: click at 160,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 160,712">

10. after: click at 258,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 258,712">

11. after: click at 159,143<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 159,143">

12. after: click at 281,116<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 281,116">

13. after: click at 160,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 160,712">

14. after: click at 102,390<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 102,390">

15. after: click at 159,131<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 159,131">

16. after: click at 263,59<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 263,59">

17. after: click at 234,648<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 234,648">

18. after: click at 85,553<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 85,553">

19. after: click at 159,641<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 159,641">

20. after: click at 258,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 258,712">

**The screen it ended on**, after: drag from 80,114 to 300,114

<img src="final.png" width="512" alt="the next feed in a notification: the final screen">
