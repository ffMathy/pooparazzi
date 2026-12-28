# SinceRows · while asleep the first row is the last feed

✅ **Holds.** With the sleep started at 5:47 PM, the first row read "Last fed" over "15m · 5:32 PM", then "16m · 5:32 PM" after 1 minute passed. Tapping it opened "Edit feed" (Today · Sun 27 Dec) with Time 5:32 PM, the feed's time.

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
- a feed with just the time, logged 15 minutes ago (Sun 27 Dec 5:32 PM, now 5:47 PM), through the Logs box at a new install
- a sleep started now (5:47 PM) with Start sleep on Home, still running

**Steps** (17)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 15m” at 630,451<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 15m” at 630,451">

3. after: click at 956,453<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,453">

4. after: type “feed 15m” at 630,451<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “feed 15m” at 630,451">

5. after: click at 357,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 357,712">

6. after: click at 160,641<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 160,641">

7. after: click at 159,378<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,378">

8. after: click at 234,647<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 234,647">

9. after: let 1 min pass<br>
   <img src="step-09.png" width="512" alt="step 9: after: let 1 min pass">

10. after: click at 680,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 680,712">

11. after: click at 357,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 357,712">

12. after: click at 680,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 680,712">

13. after: click at 784,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 784,712">

14. after: click at 784,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 784,712">

15. after: click at 784,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 784,712">

16. after: click at 784,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 784,712">

17. after: let 1 min pass<br>
   <img src="step-17.png" width="512" alt="step 17: after: let 1 min pass">

**The screen it ended on**, after: click at 784,712

<img src="final.png" width="512" alt="while asleep the first row is the last feed: the final screen">
