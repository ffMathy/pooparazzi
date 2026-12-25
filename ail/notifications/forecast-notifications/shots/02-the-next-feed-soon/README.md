# ForecastNotifications · the next feed soon

✅ **Holds.** With the feeds of four, three and two days ago and a feed 2h58m ago logged, and notifications allowed, the shade shows a notification reading "Next feed soon" over "Around 6:45 PM", a clock time, with the phone's clock at 6:43 PM.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the next feed soon
Given the same feeds four, three and two days ago, and a feed 2 hours 58 minutes ago
Then the shade shows "Next feed soon" over "Around" a clock time
```

**Test data**

- typed “feed 4d 08:00; feed 4d 11:00; feed 3d 0…”
- feeds at 8:00 AM and 11:00 AM four days ago
- feeds at 8:00 AM, 11:00 AM and 2:00 PM three days ago
- feeds at 8:00 AM, 11:00 AM and 2:00 PM two days ago
- a feed 2 hours 58 minutes ago (about 3:44 PM)
- notifications allowed for the app in the system's settings

**Steps** (15)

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

7. 👁 watched, click at 53,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 53,712">

8. after: wait 5 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 5 s">

9. after: click at 290,27<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 290,27">

10. after: scroll down at 160,450<br>
   <img src="step-10.png" width="512" alt="step 10: after: scroll down at 160,450">

11. after: click at 159,186<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 159,186">

12. after: click at 281,116<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 281,116">

13. after: click at 53,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 53,712">

14. 👁 watched, 5.1 s after click at 258,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 5.1 s after click at 258,712">

15. 👁 watched, 10.1 s after click at 258,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 10.1 s after click at 258,712">

**The screen it ended on**, after: click at 258,712

<img src="final.png" width="512" alt="the next feed soon: the final screen">
