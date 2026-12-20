# SinceRows · while asleep the first row is the last feed

✅ **Holds.** While the sleep ran (Asleep since 12:51 AM), the first row read "Last fed" over "16m · 12:36 AM": the minute had turned past the 15m at sleep start, and the time is the feed's. Tapping it opened "Edit feed" with Time 12:36 AM, the feed's time.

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
- a fresh US install with a feed logged 15 minutes earlier (12:36 AM), just the time
- a sleep started at 12:51 AM via Start sleep; an earlier start was cancelled by a double tap and redone

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 15m; sleep now” at 640,526<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 15m; sleep now” at 640,526">

3. after: click at 956,527<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,527">

4. after: type “feed 15m; sleep now” at 640,526<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “feed 15m; sleep now” at 640,526">

5. after: click at 363,711<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 363,711">

6. after: wait 1.5 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1.5 s">

7. after: click at 233,647<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 233,647">

8. after: click at 233,647<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 233,647">

9. after: wait 1.5 s<br>
   <img src="step-09.png" width="512" alt="step 9: after: wait 1.5 s">

10. after: click at 233,647<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 233,647">

**The screen it ended on**, after: click at 159,310

<img src="final.png" width="512" alt="while asleep the first row is the last feed: the final screen">
