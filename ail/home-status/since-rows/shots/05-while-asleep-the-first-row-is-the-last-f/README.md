# SinceRows · while asleep the first row is the last feed

✅ **Holds.** With the sleep running (Asleep since 9:12 PM), the first row read "Last fed" over "16m · 8:56 PM", the minutes since the feed after the minute had turned. Tapping that row opened "Edit feed" with Time 8:56 PM, the feed's time. Its spoken form reads "Last feed, 16 minutes ago, at 8:56 PM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: while asleep the first row is the last feed
Given a feed logged 15 minutes ago with Just the time, then a sleep started now
Then the first row reads "Last fed" over the clock minutes since the feed ("15m" right then, "16m" once the minute turns), " · " and the feed's time
And tapping it opens "Edit feed" at the feed's time
```

**Test data**

- a feed logged at 8:56 PM (15 minutes back) with Just the time
- a sleep started at 9:12 PM, still running

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 364,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 364,712">

3. after: click at 159,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 85,552<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 85,552">

6. after: click at 52,371<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 52,371">

7. after: click at 159,641<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,641">

8. after: click at 159,641<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 159,641">

9. after: click at 233,647<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 233,647">

**The screen it ended on**, after: click at 160,311

<img src="final.png" width="512" alt="while asleep the first row is the last feed: the final screen">
