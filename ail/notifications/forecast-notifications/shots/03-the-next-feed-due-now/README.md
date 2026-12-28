# ForecastNotifications · the next feed due now

✅ **Holds.** The shade shows a notification reading "Feed due now" with "Around 10:25 PM" under it, a clock time, as the scenario states.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the next feed due now
Given the same feeds four, three and two days ago, and a feed 3 hours 10 minutes ago
Then the shade shows "Feed due now" over "Around" a clock time
```

**Test data**

- typed “feed 4d 08:00; feed 4d 11:00; feed 3d 0…”
- feeds four days ago at 8:00 AM and 11:00 AM
- feeds three days ago at 8:00 AM, 11:00 AM and 2:00 PM
- feeds two days ago at 8:00 AM, 11:00 AM and 2:00 PM
- a feed 3 hours 10 minutes before the install at 10:34 PM (7:24 PM)
- notifications allowed for the app in the system's settings

**Steps** (22)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 630,451<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 630,451">

3. after: click at 957,453<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 957,453">

4. after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 630,451<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 630,451">

5. after: click at 357,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 357,712">

6. after: click at 258,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 258,712">

7. after: click at 160,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 160,712">

8. after: let 1 min pass<br>
   <img src="step-08.png" width="512" alt="step 8: after: let 1 min pass">

9. after: click at 258,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 258,712">

10. after: click at 160,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 160,712">

11. after: click at 102,390<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 102,390">

12. after: click at 289,27<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 289,27">

13. after: scroll down at 160,500<br>
   <img src="step-13.png" width="512" alt="step 13: after: scroll down at 160,500">

14. after: click at 160,196<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 160,196">

15. after: click at 281,116<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 281,116">

16. after: click at 160,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 160,712">

17. after: let 1 min pass<br>
   <img src="step-17.png" width="512" alt="step 17: after: let 1 min pass">

18. after: click at 258,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 258,712">

19. after: click at 160,712<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 160,712">

20. after: click at 102,390<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 102,390">

21. after: click at 160,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 160,712">

22. after: let 1 min pass<br>
   <img src="step-22.png" width="512" alt="step 22: after: let 1 min pass">

**The screen it ended on**, after: click at 258,712

<img src="final.png" width="512" alt="the next feed due now: the final screen">
