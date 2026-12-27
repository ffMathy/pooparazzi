# SleepNotification · the last feed shows in the expanded notification

✅ **Holds.** With notifications allowed and a sleep running since 2:12 AM, the expanded "Asleep" notification shows "Fed 17m ago · 2:07 AM · Food". That matches the clock (2:24 AM, 17 minutes after the 2:07 feed), and the Today line reads "Today · 1 feed · 0 pee · 0 poop · 12m sleep", counting 1 feed.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the last feed shows in the expanded notification
Given notifications allowed, a sleep running, and Food logged 15 minutes ago, before the sleep began
Then the expanded notification adds "Fed", the clock minutes since the feed, "ago ·" the feed's time "· Food" ("Fed 15m ago · 4:27 AM · Food" right then), and Today counts 1 feed
```

**Test data**

- typed “food 15m; sleep 10m to now”
- Food logged 15 minutes before setup, at 2:07 AM
- a sleep started at 2:12 AM, after the feed, still running
- notifications allowed for Pooparazzi through Settings

**Steps** (25)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “food 15m; sleep 10m to now” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “food 15m; sleep 10m to now” at 630,490">

3. 👁 watched, 2.2 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 2.2 s after click at 359,712">

4. 👁 watched, 4.2 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 4.2 s after click at 359,712">

5. 👁 watched, 6.2 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 6.2 s after click at 359,712">

6. 👁 watched, 8.2 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 8.2 s after click at 359,712">

7. 👁 watched, click at 258,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 258,712">

8. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 258,712">

9. 👁 watched, 2.1 s after click at 258,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 258,712">

10. 👁 watched, click at 54,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 54,712">

11. 👁 watched, 1.2 s after click at 54,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.2 s after click at 54,712">

12. 👁 watched, click at 289,27<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 289,27">

13. after: click at 359,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 359,712">

14. after: scroll down at 160,500<br>
   <img src="step-14.png" width="512" alt="step 14: after: scroll down at 160,500">

15. 👁 watched, 1.1 s after click at 160,230<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 160,230">

16. 👁 watched, 2.1 s after click at 160,230<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.1 s after click at 160,230">

17. 👁 watched, click at 281,116<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 281,116">

18. 👁 watched, 1.1 s after click at 281,116<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 281,116">

19. 👁 watched, click at 54,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 54,712">

20. 👁 watched, 1.1 s after click at 54,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 54,712">

21. 👁 watched, click at 258,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 258,712">

22. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 258,712">

23. 👁 watched, click at 286,114<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 286,114">

24. 👁 watched, 1.1 s after click at 286,114<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.1 s after click at 286,114">

25. 👁 watched, 2.1 s after click at 286,114<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 2.1 s after click at 286,114">

**The screen it ended on**, after: click at 160,230

<img src="final.png" width="512" alt="the last feed shows in the expanded notification: the final screen">
