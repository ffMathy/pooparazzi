# HomeLamp · the Lamp counts the time since the last feed

✅ **Holds.** Now is 03:04 and the breast feed was logged at 01:49, 75 minutes ago. The Lamp reads "Last fed" over "1h 15m", and under it "1:49 AM · Left → Right". The screen reader reads "Last feed, breast, left then right, 1 hour 15 minutes ago, at 1:49 AM · button". The clock is stepped and "Wait one step" can't be used, so I could not see the minute turn to "1h 16m".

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
- a breast feed, Left then Right, logged 75 minutes ago at 1:49 AM on a new US install

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “breast 1h15m” at 640,519<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “breast 1h15m” at 640,519">

**The screen it ended on**, after: click at 363,712

<img src="final.png" width="512" alt="the Lamp counts the time since the last feed: the final screen">
