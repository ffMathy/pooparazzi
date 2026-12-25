# SleepNotification · the last feed shows in the expanded notification

✅ **Holds.** With the sleep running since 12:24 PM and Food logged at 12:09 PM, the expanded "Asleep" notification shows "Fed 15m ago · 12:09 PM · Food" while the phone's clock reads 12:24 PM, and "Today · 1 feed · 0 pee · 0 poop · &lt;1m sleep", so Today counts 1 feed.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the last feed shows in the expanded notification
Given notifications allowed, a sleep running, and Food logged 15 minutes ago, before the sleep began
Then the expanded notification adds "Fed", the clock minutes since the feed, "ago ·" the feed's time "· Food" ("Fed 15m ago · 4:27 AM · Food" right then), and Today counts 1 feed
```

**Test data**

- typed “food 15m; sleep 10m to now”
- typed “food 15m”
- a Food feed logged 15 minutes ago, at 12:09 PM, on a freshly installed app (US region)
- a sleep started on Home at 12:24 PM, still running
- notifications allowed through the app's prompt

**Steps** (43)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “food 15m; sleep 10m to now” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “food 15m; sleep 10m to now” at 630,490">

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

13. after: click at 359,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 359,712">

14. after: scroll down at 160,500<br>
   <img src="step-14.png" width="512" alt="step 14: after: scroll down at 160,500">

15. 👁 watched, 1.1 s after click at 158,190<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 158,190">

16. 👁 watched, 2.1 s after click at 158,190<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.1 s after click at 158,190">

17. 👁 watched, click at 281,116<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 281,116">

18. 👁 watched, 1.1 s after click at 281,116<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 281,116">

19. 👁 watched, click at 53,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 53,712">

20. 👁 watched, 1.1 s after click at 53,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 53,712">

21. 👁 watched, click at 258,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 258,712">

22. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 258,712">

23. 👁 watched, 2.1 s after click at 258,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 2.1 s after click at 258,712">

24. 👁 watched, click at 53,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, click at 53,712">

25. 👁 watched, 1.1 s after click at 53,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 53,712">

26. 👁 watched, click at 158,190<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 158,190">

27. 👁 watched, 1.1 s after click at 158,190<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.1 s after click at 158,190">

28. 👁 watched, 2.1 s after click at 158,190<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 2.1 s after click at 158,190">

29. 👁 watched, type “food 15m” at 630,490<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, type “food 15m” at 630,490">

30. after: click at 158,190<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 158,190">

31. after: click at 957,497<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 957,497">

32. after: type “food 15m” at 630,490<br>
   <img src="step-32.png" width="512" alt="step 32: after: type “food 15m” at 630,490">

33. 👁 watched, 3.6 s after click at 359,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 3.6 s after click at 359,712">

34. 👁 watched, click at 159,641<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, click at 159,641">

35. 👁 watched, 1.1 s after click at 159,641<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.1 s after click at 159,641">

36. 👁 watched, 2.1 s after click at 159,641<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 2.1 s after click at 159,641">

37. 👁 watched, click at 159,378<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, click at 159,378">

38. 👁 watched, 1.1 s after click at 159,378<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 1.1 s after click at 159,378">

39. 👁 watched, click at 258,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, click at 258,712">

40. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 1.1 s after click at 258,712">

41. 👁 watched, click at 286,114<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, click at 286,114">

42. 👁 watched, 1.1 s after click at 286,114<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 1.1 s after click at 286,114">

43. 👁 watched, 2.1 s after click at 286,114<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 2.1 s after click at 286,114">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="the last feed shows in the expanded notification: the final screen">
