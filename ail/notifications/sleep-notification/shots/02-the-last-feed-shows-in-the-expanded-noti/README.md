# SleepNotification · the last feed shows in the expanded notification

✅ **Holds.** With the shade clock at 6:28 PM, the expanded Asleep notification shows "Fed 17m ago · 6:11 PM · Food", which matches the clock minutes since the 6:11 PM feed, and "Today · 1 feed · 0 pee · 0 poop · 12m sleep" counts 1 feed. Seen on the way: while the clock read 6:27 the line still said "Fed 15m ago" for 10+ seconds, and it had caught up by 6:28.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the last feed shows in the expanded notification
Given notifications allowed, a sleep running, and Food logged 15 minutes ago, before the sleep began
Then the expanded notification adds "Fed", the clock minutes since the feed, "ago ·" the feed's time "· Food" ("Fed 15m ago · 4:27 AM · Food" right then), and Today counts 1 feed
```

**Test data**

- typed “food 15m; sleep 10m to now”
- Food logged 15 minutes ago, at 6:11 PM (set up at 6:26 PM)
- a running sleep started 10 minutes ago, at 6:16 PM
- notifications switched on for Pooparazzi in the system settings

**Steps** (32)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “food 15m; sleep 10m to now” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “food 15m; sleep 10m to now” at 630,496">

3. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 2.1 s after click at 359,712">

4. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 4.1 s after click at 359,712">

5. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 6.1 s after click at 359,712">

6. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 8.1 s after click at 359,712">

7. 👁 watched, click at 258,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 258,712">

8. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 258,712">

9. 👁 watched, 2.1 s after click at 258,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 258,712">

10. 👁 watched, click at 53,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 53,712">

11. 👁 watched, 1.1 s after click at 53,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 53,712">

12. 👁 watched, click at 289,27<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 289,27">

13. 👁 watched, 1.1 s after click at 289,27<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 289,27">

14. 👁 watched, scroll down at 159,500<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, scroll down at 159,500">

15. after: click at 359,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 359,712">

16. 👁 watched, 1.1 s after click at 159,190<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 159,190">

17. 👁 watched, 2.1 s after click at 159,190<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.1 s after click at 159,190">

18. 👁 watched, click at 281,116<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 281,116">

19. 👁 watched, 1.1 s after click at 281,116<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 281,116">

20. 👁 watched, click at 53,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 53,712">

21. 👁 watched, 1.1 s after click at 53,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.1 s after click at 53,712">

22. 👁 watched, click at 258,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 258,712">

23. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.1 s after click at 258,712">

24. 👁 watched, click at 286,114<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, click at 286,114">

25. 👁 watched, 1.1 s after click at 286,114<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 286,114">

26. 👁 watched, wait 1 s<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, wait 1 s">

27. 👁 watched, 4.1 s after wait 1 s<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 4.1 s after wait 1 s">

28. 👁 watched, wait 1 s<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, wait 1 s">

29. 👁 watched, 5.1 s after wait 1 s<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 5.1 s after wait 1 s">

30. 👁 watched, wait 1 s<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, wait 1 s">

31. 👁 watched, 5.1 s after wait 1 s<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 5.1 s after wait 1 s">

32. 👁 watched, 10.1 s after wait 1 s<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 10.1 s after wait 1 s">

**The screen it ended on**, after: click at 159,190

<img src="final.png" width="512" alt="the last feed shows in the expanded notification: the final screen">
