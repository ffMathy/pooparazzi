# SinceRows · while asleep the first row is the last feed

✅ **Holds.** While the sleep ran, the first row read "Last fed" over "15m · 6:29 AM", then "16m · 6:29 AM" after the minute turned. Tapping it opened "Edit feed" with Time 6:29 AM, the feed's time.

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
- a fresh US install with a feed logged 15 minutes ago with just the time (6:29 AM)
- a sleep started with Start sleep at 6:44 AM

**Steps** (7)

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

6. after: click at 159,641<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,641">

7. after: click at 160,311<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 160,311">

**The screen it ended on**, after: click at 160,311

<img src="final.png" width="512" alt="while asleep the first row is the last feed: the final screen">
