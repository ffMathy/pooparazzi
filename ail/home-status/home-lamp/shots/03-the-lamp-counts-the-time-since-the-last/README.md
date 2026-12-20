# HomeLamp · the Lamp counts the time since the last feed

✅ **Holds.** After a breast feed logged 1h15m ago (at 4:30 AM, logged at 05:45) and a minute passing, the Lamp shows "Last fed" over "1h 16m" and the line "4:30 AM · Left → Right". The TalkBack listing reads "Last feed, breast, left then right, 1 hour 16 minutes ago, at 4:30 AM · button", the spoken form the spec gives for that duration.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the Lamp counts the time since the last feed
Given a breast feed logged 75 minutes ago, Left then Right
Then the Lamp reads the clock minutes since the feed ("1h 15m" right after it was logged, "1h 16m" once the minute turns), over the feed's time and "Left → Right"
And it is spoken "Last feed, breast, left then right," that duration "ago, at" the feed's time ("1 hour 15 minutes ago")
```

**Test data**

- typed “breast 1h15m”
- a breast feed, Left then Right, logged at 4:30 AM on a fresh US install whose clock read 5:45 AM

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “breast 1h15m” at 640,519<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “breast 1h15m” at 640,519">

3. after: click at 363,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 363,712">

**The screen it ended on**, after: wait 15 s, not the 60 s asked for: a wait is at most 15 s, so a longer one takes several

<img src="final.png" width="512" alt="the Lamp counts the time since the last feed: the final screen">
