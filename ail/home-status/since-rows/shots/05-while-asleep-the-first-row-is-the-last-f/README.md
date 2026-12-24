# SinceRows · while asleep the first row is the last feed

✅ **Holds.** With a feed logged 15 minutes earlier and a sleep just started, the first row read "Last fed" over "15m · 10:31 AM". In the first run (feed at 10:30 AM) it read "16m · 10:30 AM" once the minute turned. Tapping the row opened "Edit feed", which shows Today · Thu 24 Dec and 10:31 AM, the feed's time.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: while asleep the first row is the last feed
Given a feed logged 15 minutes ago with Just the time, then a sleep started now
Then the first row reads "Last fed" over the clock minutes since the feed ("15m" right then, "16m" once the minute turns), " · " and the feed's time
And tapping it opens "Edit feed" at the feed's time
```

**Test data**

- typed “feed 15m”
- a feed with just the time, logged 15 minutes ago (10:31 AM, now 10:46), through the Logs box and New: US
- a sleep started now (10:46 AM) with the sleep button on Home
- in an earlier run, a feed at 10:30 AM and a sleep started at 10:45 AM, used to see the row turn to 16m

**Steps** (31)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 15m” at 600,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 15m” at 600,490">

3. after: click at 956,498<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,498">

4. after: type “feed 15m” at 600,490<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “feed 15m” at 600,490">

5. 👁 watched, 3.2 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.2 s after click at 359,712">

6. 👁 watched, 6.2 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 6.2 s after click at 359,712">

7. 👁 watched, click at 160,641<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 160,641">

8. 👁 watched, 1.1 s after click at 160,641<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 160,641">

9. 👁 watched, 2.1 s after click at 160,641<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 160,641">

10. 👁 watched, click at 159,378<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 159,378">

11. 👁 watched, 1.1 s after click at 159,378<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 159,378">

12. 👁 watched, click at 234,647<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 234,647">

13. 👁 watched, 1.1 s after click at 234,647<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 234,647">

14. 👁 watched, click at 159,311<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 159,311">

15. 👁 watched, 1.1 s after click at 159,311<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 159,311">

16. 👁 watched, click at 359,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 359,712">

17. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 4.1 s after click at 359,712">

18. 👁 watched, click at 711,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 711,712">

19. after: click at 359,712<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 359,712">

20. 👁 watched, 1.2 s after click at 160,641<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.2 s after click at 160,641">

21. 👁 watched, click at 159,378<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 159,378">

22. 👁 watched, 1.1 s after click at 159,378<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 159,378">

23. 👁 watched, click at 830,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 830,712">

24. 👁 watched, 1.1 s after click at 830,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.1 s after click at 830,712">

25. 👁 watched, click at 159,378<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, click at 159,378">

26. 👁 watched, 1.1 s after click at 159,378<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.1 s after click at 159,378">

27. 👁 watched, click at 234,647<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, click at 234,647">

28. 👁 watched, 1.1 s after click at 234,647<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.1 s after click at 234,647">

29. 👁 watched, click at 159,311<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, click at 159,311">

30. 👁 watched, 1.1 s after click at 159,311<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.1 s after click at 159,311">

31. 👁 watched, 2.1 s after click at 159,311<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 2.1 s after click at 159,311">

**The screen it ended on**, after: click at 160,641

<img src="final.png" width="512" alt="while asleep the first row is the last feed: the final screen">
