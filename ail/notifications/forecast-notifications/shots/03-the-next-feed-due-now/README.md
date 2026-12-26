# ForecastNotifications · the next feed due now

✅ **Holds.** With the feeds four, three and two days ago and one 3h10m ago logged, and notifications allowed, the shade shows a notification titled "Feed due now" over "Around 8:50 AM", a clock time.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the next feed due now
Given the same feeds four, three and two days ago, and a feed 3 hours 10 minutes ago
Then the shade shows "Feed due now" over "Around" a clock time
```

**Test data**

- typed “feed 4d 08:00; feed 4d 11:00; feed 3d 0…”
- feeds at 8:00 AM and 11:00 AM four days ago
- feeds at 8:00 AM, 11:00 AM and 2:00 PM three days ago and two days ago
- a feed 3 hours 10 minutes ago
- notifications allowed for the app in the system's settings

**Steps** (21)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 630,496">

3. after: click at 957,498<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 957,498">

4. after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 630,496<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 630,496">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. after: click at 258,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 258,712">

7. after: click at 160,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 160,712">

8. after: click at 102,389<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 102,389">

9. after: wait 1.5 s<br>
   <img src="step-09.png" width="512" alt="step 9: after: wait 1.5 s">

10. after: scroll down at 160,500<br>
   <img src="step-10.png" width="512" alt="step 10: after: scroll down at 160,500">

11. after: click at 159,178<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 159,178">

12. after: click at 281,116<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 281,116">

13. after: click at 160,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 160,712">

14. after: click at 258,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 258,712">

15. 👁 watched, wait 1 s<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, wait 1 s">

16. 👁 watched, click at 160,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 160,712">

17. after: wait 1 s<br>
   <img src="step-17.png" width="512" alt="step 17: after: wait 1 s">

18. after: click at 102,389<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 102,389">

19. 👁 watched, 2.1 s after click at 258,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 2.1 s after click at 258,712">

20. 👁 watched, 4.1 s after click at 258,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 4.1 s after click at 258,712">

21. 👁 watched, 6.1 s after click at 258,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 6.1 s after click at 258,712">

**The screen it ended on**, after: click at 258,712

<img src="final.png" width="512" alt="the next feed due now: the final screen">
