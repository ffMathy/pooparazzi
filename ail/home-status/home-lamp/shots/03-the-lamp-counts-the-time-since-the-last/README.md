# HomeLamp · the Lamp counts the time since the last feed

✅ **Holds.** Right after the breast feed was logged 75 minutes ago (Sat 23:30, now Sun 00:45), the Lamp reads "Last fed" over "1h 15m", over "11:30 PM · Left → Right". The screen reader reads it as "Last feed, breast, left then right, 1 hour 15 minutes ago, at 11:30 PM".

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
- a breast feed logged Sat 20 Dec 23:30, 1h 15m before now (Sun 00:45), Left then Right, on a new US install

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “breast 1h15m” at 640,519<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “breast 1h15m” at 640,519">

**The screen it ended on**, after: click at 363,712

<img src="final.png" width="512" alt="the Lamp counts the time since the last feed: the final screen">
