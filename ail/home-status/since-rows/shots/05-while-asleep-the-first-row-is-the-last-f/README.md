# SinceRows · while asleep the first row is the last feed

✅ **Holds.** With the sleep running, the first row read "Last fed" over "15m · 5:40 AM" right after the sleep started, and "16m · 5:40 AM" once the minute turned. Tapping it opened "Edit feed" (Today · Thu 24 Dec) with Time 5:40 AM, the feed's time.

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
- a feed with just the time, logged 15 minutes ago (Thu 24 Dec 5:40 AM, phone time 5:55 AM)
- a sleep started now (5:55 AM), still running

**Steps** (15)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 15m” at 600,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 15m” at 600,490">

3. after: click at 956,498<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,498">

4. after: type “feed 15m” at 600,490<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “feed 15m” at 600,490">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. 👁 watched, 1.1 s after click at 160,641<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 160,641">

7. 👁 watched, 2.1 s after click at 160,641<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 160,641">

8. 👁 watched, click at 159,378<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 159,378">

9. 👁 watched, 1.1 s after click at 159,378<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 159,378">

10. 👁 watched, click at 234,647<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 234,647">

11. 👁 watched, 1.1 s after click at 234,647<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 234,647">

12. 👁 watched, wait 1 s<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, wait 1 s">

13. 👁 watched, click at 159,311<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 159,311">

14. 👁 watched, 1.1 s after click at 159,311<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 159,311">

15. 👁 watched, 2.1 s after click at 159,311<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.1 s after click at 159,311">

**The screen it ended on**, after: click at 160,641

<img src="final.png" width="512" alt="while asleep the first row is the last feed: the final screen">
