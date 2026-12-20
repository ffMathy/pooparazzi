# SinceRows · while asleep the first row is the last feed

✅ **Holds.** While the sleep runs (the Lamp shows "Asleep 1 m"), the first row reads "Last fed" over "16m · 5:35 AM". That is the clock minutes since the 5:35 AM feed, now that the minute has turned; it read 15m when the sleep started. Tapping the row opened "Edit feed" at 5:35 AM, the feed's time.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: while asleep the first row is the last feed
Given a feed logged 15 minutes ago with Just the time, then a sleep started now
Then the first row reads "Last fed" over the clock minutes since the feed ("15m" right then, "16m" once the minute turns), " · " and the feed's time
And tapping it opens "Edit feed" at the feed's time
```

**Test data**

- typed “feed 15m; sleep now”
- a feed logged 15 minutes ago (5:35 AM) with just the time
- a sleep started now (5:50 AM), still running

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 15m; sleep now” at 640,519<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 15m; sleep now” at 640,519">

3. after: click at 956,527<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,527">

4. after: type “feed 15m; sleep now” at 640,527<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “feed 15m; sleep now” at 640,527">

5. after: click at 363,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 363,712">

6. after: wait 1.5 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1.5 s">

7. after: click at 233,647<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 233,647">

8. after: click at 160,310<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 160,310">

**The screen it ended on**, after: click at 60,614

<img src="final.png" width="512" alt="while asleep the first row is the last feed: the final screen">
