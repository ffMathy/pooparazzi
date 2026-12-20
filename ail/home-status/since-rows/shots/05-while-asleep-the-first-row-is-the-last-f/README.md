# SinceRows · while asleep the first row is the last feed

✅ **Holds.** After the sleep started, row 1 read "Last fed" over "15m · 2:56 AM" (feed 15 minutes before 3:11 AM). Tapping that row opened "Edit feed" with Time 2:56 AM, the feed's time. The clock was not advanced, so the "16m" reading after the minute turns was not observed.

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
- a fresh US install with a feed logged 15 minutes ago (2:56 AM, just the time), then a sleep started at 3:11 AM

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 15m” at 640,519<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 15m” at 640,519">

3. after: click at 956,527<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,527">

4. after: type “feed 15m” at 640,527<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “feed 15m” at 640,527">

5. after: click at 363,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 363,712">

6. after: click at 159,641<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,641">

7. after: click at 160,310<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 160,310">

8. after: wait 1.5 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 1.5 s">

**The screen it ended on**, after: click at 150,311

<img src="final.png" width="512" alt="while asleep the first row is the last feed: the final screen">
