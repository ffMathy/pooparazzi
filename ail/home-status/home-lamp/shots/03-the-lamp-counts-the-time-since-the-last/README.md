# HomeLamp · the Lamp counts the time since the last feed

❌ **Does not hold.** The app never showed anything. The screen stayed all black after about 12 s of waiting and a click in the middle; the only window (untitled, 1024 × 768 at 0,0) is black. So the Lamp, the Home status and any way to log a breast feed are never shown, and the Given can't be set up.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the Lamp counts the time since the last feed
Given a breast feed logged 75 minutes ago, Left then Right
Then the Lamp reads the clock minutes since the feed ("1h 15m" right after it was logged, "1h 16m" once the minute turns), over the feed's time and "Left → Right"
And it is spoken "Last feed, breast, left then right," that duration "ago, at" the feed's time ("1 hour 15 minutes ago")
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (1)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

**The screen it ended on**, after: wait 5 s

<img src="final.png" width="512" alt="the Lamp counts the time since the last feed: the final screen">
