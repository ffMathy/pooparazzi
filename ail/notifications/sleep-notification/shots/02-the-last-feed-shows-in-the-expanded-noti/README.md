# SleepNotification · the last feed shows in the expanded notification

✅ **Holds.** With notifications allowed and a sleep running since 8:22 AM, the expanded "Asleep" notification shows "Fed 17m ago · 8:17 AM · Food" at 8:34 AM (17 clock minutes since the 8:17 feed, which was logged as 15 minutes ago at 8:32), and "Today · 1 feed · 0 pee · 0 poop · 12m sleep" counts 1 feed.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the last feed shows in the expanded notification
Given notifications allowed, a sleep running, and Food logged 15 minutes ago, before the sleep began
Then the expanded notification adds "Fed", the clock minutes since the feed, "ago ·" the feed's time "· Food" ("Fed 15m ago · 4:27 AM · Food" right then), and Today counts 1 feed
```

**Test data**

- typed “food 15m; sleep 10m to now”
- a Food feed logged at 8:17 AM, 15 minutes before the app was set up at 8:32 AM
- a running sleep started at 8:22 AM, after the feed
- notifications allowed for Pooparazzi through Settings

**Steps** (27)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “food 15m; sleep 10m to now” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “food 15m; sleep 10m to now” at 630,496">

3. 👁 watched, 2.2 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 2.2 s after click at 359,712">

4. 👁 watched, 4.2 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 4.2 s after click at 359,712">

5. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 6.1 s after click at 359,712">

6. 👁 watched, 8.2 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 8.2 s after click at 359,712">

7. 👁 watched, 10.2 s after click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 10.2 s after click at 359,712">

8. after: click at 359,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 359,712">

9. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 258,712">

10. 👁 watched, 2.1 s after click at 258,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 258,712">

11. 👁 watched, click at 53,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 53,712">

12. 👁 watched, 1.1 s after click at 53,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 53,712">

13. 👁 watched, click at 289,27<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 289,27">

14. 👁 watched, 1.1 s after click at 289,27<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 289,27">

15. 👁 watched, scroll down at 160,500<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, scroll down at 160,500">

16. after: click at 258,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 258,712">

17. 👁 watched, 1.1 s after click at 159,207<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 159,207">

18. 👁 watched, 2.1 s after click at 159,207<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 2.1 s after click at 159,207">

19. 👁 watched, click at 281,116<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 281,116">

20. 👁 watched, 1.1 s after click at 281,116<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 281,116">

21. 👁 watched, click at 53,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 53,712">

22. 👁 watched, 1.1 s after click at 53,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 53,712">

23. 👁 watched, click at 258,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 258,712">

24. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.1 s after click at 258,712">

25. 👁 watched, click at 286,114<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, click at 286,114">

26. 👁 watched, 1.1 s after click at 286,114<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.1 s after click at 286,114">

27. 👁 watched, 2.1 s after click at 286,114<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 2.1 s after click at 286,114">

**The screen it ended on**, after: click at 159,207

<img src="final.png" width="512" alt="the last feed shows in the expanded notification: the final screen">
